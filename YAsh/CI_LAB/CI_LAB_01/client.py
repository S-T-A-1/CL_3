import xmlrpc.client

proxy = xmlrpc.client.ServerProxy("http://localhost:8000/")

num = 5
result = proxy.factorial(num)

print(f"Factorial of {num} is: {result}")