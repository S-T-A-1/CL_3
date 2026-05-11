import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class Mapper_A extends Mapper<Object, Text, Text, IntWritable> {

    public void map(Object key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString();

        for (char ch : line.toCharArray()) {
            context.write(new Text(String.valueOf(ch)), new IntWritable(1));
        }
    }
}
