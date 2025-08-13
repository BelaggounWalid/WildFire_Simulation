package com.wildfire;

import com.wildfire.config.SimulationConfig;
import com.wildfire.simulation.FireSimulation;

import java.io.IOException;

/**
 * Classe principale pour la simulation de feu de forêt
 */
public class WildfireSimulation {
    
    public static void main(String[] args) {
        System.out.println("=== Simulation de Propagation de Feu de Forêt ===");
        
        try {
            // Charger la configuration
            SimulationConfig config = new SimulationConfig();
            
            if (args.length > 0) {
                // Utiliser le fichier de configuration fourni en argument
                config.loadFromFile(args[0]);
                System.out.println("Configuration chargée depuis: " + args[0]);
            }
            
            // Afficher la configuration
            System.out.println("\nConfiguration:");
            System.out.println("  Dimensions: " + config.getForestHeight() + "x" + config.getForestWidth());
            System.out.println("  Probabilité de propagation: " + config.getPropagationProbability());
            System.out.print("  Points de départ du feu: ");
            for (SimulationConfig.FireStartPoint point : config.getFireStartPoints()) {
                System.out.print("(" + point.getRow() + "," + point.getCol() + ") ");
            }
            System.out.println();
            
            // Créer et démarrer la simulation
            FireSimulation simulation = new FireSimulation(config);
            
            // Afficher l'état initial
            System.out.println("\n=== ÉTAT INITIAL ===");
            afficherForet(simulation.getForest());
            
            // Exécuter la simulation étape par étape
            System.out.println("\n=== DÉROULEMENT DE LA SIMULATION ===");
            int etape = 0;
            
            while (!simulation.isFinished()) {
                etape++;
                System.out.println("\n--- Étape " + etape + " ---");
                
                // Afficher l'état actuel
                afficherForet(simulation.getForest());
                afficherStats(simulation);
                
                // Exécuter l'étape suivante
                simulation.step();
                
                // Pause pour voir l'évolution
                try {
                    Thread.sleep(1000); // 1 seconde de pause
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            
            // Afficher le résumé final
            System.out.println("\n=== SIMULATION TERMINÉE ===");
            System.out.println("Nombre total d'étapes: " + etape);
            afficherStats(simulation);
            afficherForet(simulation.getForest());
            
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement de la configuration: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erreur inattendue: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Affiche la forêt de manière simple
     */
    private static void afficherForet(com.wildfire.model.Forest forest) {
        System.out.println("État de la forêt:");
        
        // Afficher les coordonnées des colonnes
        System.out.print("   ");
        for (int col = 0; col < forest.getWidth(); col++) {
            System.out.printf("%2d ", col);
        }
        System.out.println();
        
        // Afficher la grille
        for (int row = 0; row < forest.getHeight(); row++) {
            System.out.printf("%2d ", row);
            for (int col = 0; col < forest.getWidth(); col++) {
                com.wildfire.model.Cell cell = forest.getCell(row, col);
                System.out.print(" " + cell.toString() + " ");
            }
            System.out.println();
        }
        
        System.out.println("Légende: . = saine, F = en feu, X = brûlée");
    }
    
    /**
     * Affiche les statistiques de la simulation
     */
    private static void afficherStats(FireSimulation simulation) {
        FireSimulation.SimulationStats stats = simulation.getStats();
        System.out.println("Statistiques:");
        System.out.println("  Cellules saines: " + stats.getHealthyCells());
        System.out.println("  Cellules en feu: " + stats.getBurningCells());
        System.out.println("  Cellules brûlées: " + stats.getBurnedCells());
        
        if (stats.getTotalCells() > 0) {
            double pourcentage = (double) stats.getBurnedCells() / stats.getTotalCells() * 100;
            System.out.printf("  Pourcentage de forêt brûlée: %.1f%%\n", pourcentage);
        }
    }
} 