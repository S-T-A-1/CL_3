from xmlrpc.server import SimpleXMLRPCServer

def factorial(n):
    fact = 1
    for i in range(1, n + 1):
        fact *= i
    return fact

server = SimpleXMLRPCServer(("localhost", 8000))
print("Server is running...")

server.register_function(factorial, "factorial")

server.serve_forever()