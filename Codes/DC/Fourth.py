# Ant Colony Optimization for Traveling Salesman Problem

import numpy as np
import random

# Distance matrix for 5 cities
distances = np.array([
    [0, 2, 3, 10, 1],
    [2, 0, 6, 4, 3],
    [3, 6, 0, 8, 5],
    [10, 4, 8, 0, 6],
    [1, 3, 5, 6, 0]
])

num_cities = len(distances)

num_ants = 5
num_iterations = 10

alpha = 1      # pheromone importance
beta = 2       # distance importance

evaporation = 0.5

# Initial pheromone matrix
pheromone = np.ones((num_cities, num_cities))

best_tour = None
best_distance = float('inf')


# Function to calculate total tour distance
def calculate_distance(tour):

    total = 0

    for i in range(len(tour) - 1):
        total += distances[tour[i]][tour[i + 1]]

    # Return to starting city
    total += distances[tour[-1]][tour[0]]

    return total


# Main ACO loop
for iteration in range(num_iterations):

    all_tours = []
    all_distances = []

    for ant in range(num_ants):

        # Random starting city
        start = random.randint(0, num_cities - 1)

        tour = [start]

        # Create tour
        while len(tour) < num_cities:

            current_city = tour[-1]

            probabilities = []

            for city in range(num_cities):

                if city not in tour:

                    pher = pheromone[current_city][city] ** alpha

                    visibility = (1 / distances[current_city][city]) ** beta

                    probabilities.append(pher * visibility)

                else:
                    probabilities.append(0)

            # Normalize probabilities
            total = sum(probabilities)

            probabilities = [p / total for p in probabilities]

            # Choose next city
            next_city = np.random.choice(
                range(num_cities),
                p=probabilities
            )

            tour.append(next_city)

        # Calculate tour distance
        dist = calculate_distance(tour)

        all_tours.append(tour)
        all_distances.append(dist)

        # Update best solution
        if dist < best_distance:
            best_distance = dist
            best_tour = tour

    # Pheromone evaporation
    pheromone *= (1 - evaporation)

    # Pheromone update
    for i in range(num_ants):

        tour = all_tours[i]
        dist = all_distances[i]

        for j in range(len(tour) - 1):

            a = tour[j]
            b = tour[j + 1]

            pheromone[a][b] += 1 / dist
            pheromone[b][a] += 1 / dist

# Print final result
print("Best Tour:", best_tour)

print("Minimum Distance:", best_distance)