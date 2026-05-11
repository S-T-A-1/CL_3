import random

class LoadBalancer:
    def __init__(self, servers):
        self.servers = servers
        self.index = 0

    # Round Robin Algorithm: Ek-ek karke server select karta hai
    def get_server(self):
        server = self.servers[self.index]
        # Index ko agle server pe le jao, 2 ke baad wapas 0
        self.index = (self.index + 1) % len(self.servers)
        return server

# 1. Servers aur Clients ki list
servers = ["Server 1", "Server 2", "Server 3"]
clients = ["Client A", "Client B", "Client C", "Client D"]

lb = LoadBalancer(servers)

print("--- Load Balancer Simulation (Round Robin) ---")
print("-" * 45)

# 2. 10 Requests simulate karo
for i in range(1, 11):
    client = random.choice(clients)  # Random client choose karo
    server = lb.get_server()        # Round Robin se server lo
    
    print(f"Request {i}: {client} sends request -> Handled by {server}")

print("-" * 45)
print("Simulation Complete.")