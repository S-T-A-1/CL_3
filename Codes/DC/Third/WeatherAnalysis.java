import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class WeatherAnalysis {

    public static class MyMapper extends Mapper<LongWritable, Text, Text, DoubleWritable> {
        public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
            String line = value.toString();
            if (line.startsWith("dt") || line.trim().isEmpty()) return; // Skip Header

            String[] col = line.split(",");
            // Cleaning: Skip if temp is missing
            if (col.length > 1 && !col[1].trim().isEmpty()) {
                try {
                    String year = col[0].substring(0, 4);
                    double temp = Double.parseDouble(col[1]);
                    context.write(new Text(year), new DoubleWritable(temp));
                } catch (Exception e) {}
            }
        }
    }

    public static class MyReducer extends Reducer<Text, DoubleWritable, Text, Text> {
        public void reduce(Text year, Iterable<DoubleWritable> values, Context context) throws IOException, InterruptedException {
            double max = -999, min = 999;
            for (DoubleWritable val : values) {
                if (val.get() > max) max = val.get();
                if (val.get() < min) min = val.get();
            }
            context.write(year, new Text("Max: " + max + " Min: " + min));
        }
    }

    public static void main(String[] args) throws Exception {
        Job job = Job.getInstance(new Configuration(), "Weather");
        job.setJarByClass(WeatherAnalysis.class);
        job.setMapperClass(MyMapper.class);
        job.setReducerClass(MyReducer.class);
        job.setMapOutputValueClass(DoubleWritable.class);
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}