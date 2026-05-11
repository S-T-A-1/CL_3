import random
from deap import base, creator, tools, algorithms
#print(random.randint(1,6))
# 1. SETUP - Defining the "DNA" of the problem
# We want to MAXIMIZE the fitness (hence weights=1.0)
creator.create("FitnessMax", base.Fitness, weights=(1.0,))
creator.create("Individual", list, fitness=creator.FitnessMax)

toolbox = base.Toolbox()
# We are creating a bit-string (0s and 1s)
toolbox.register("attr_bool", random.randint, 0, 1)
toolbox.register("individual", tools.initRepeat, creator.Individual, toolbox.attr_bool, 10)
toolbox.register("population", tools.initRepeat, list, toolbox.individual)

# 2. THE PROBLEM - "OneMax" (Sum of all bits)
def evalOneMax(individual):
    return (sum(individual),) # Must return a tuple

toolbox.register("evaluate", evalOneMax)
toolbox.register("mate", tools.cxTwoPoint)
toolbox.register("mutate", tools.mutFlipBit, indpb=0.05)
toolbox.register("select", tools.selTournament, tournsize=3)

def main():
    # 3. THE "DISTRIBUTED" LOGIC - Island Model
    # We create two independent populations (Islands)
    pop1 = toolbox.population(n=50)
    pop2 = toolbox.population(n=50)

    print("--- Evolving Island 1 ---")
    algorithms.eaSimple(pop1, toolbox, cxpb=0.5, mutpb=0.2, ngen=10, verbose=False)

    print("--- Evolving Island 2 ---")
    algorithms.eaSimple(pop2, toolbox, cxpb=0.5, mutpb=0.2, ngen=10, verbose=False)

    # 4. MIGRATION - This is why it's "Distributed"
    # We take the best guy from Island 1 and send him to Island 2
    best_from_1 = tools.selBest(pop1, 1)[0]
    pop2[0] = toolbox.clone(best_from_1) 
    print("\nMigration: Best individual from Island 1 moved to Island 2.")

    # 5. FINAL RESULT
    best = tools.selBest(pop2, 1)[0]
    print(f"\nFinal Best Individual: {best}")
    print(f"Final Fitness Score: {best.fitness.values[0]}")

if __name__ == "__main__":
    main()