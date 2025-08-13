package com.wildfire.simulation;

import com.wildfire.model.Cell;
import com.wildfire.model.CellState;
import com.wildfire.model.Forest;
import com.wildfire.config.SimulationConfig;

import java.util.List;
import java.util.Random;

/**
 * Moteur de simulation de propagation de feu de forêt
 */
public class FireSimulation {
    private Forest forest;
    private final SimulationConfig config;
    private final double propagationProbability;
    private final Random random;
    private int currentStep;
    private boolean isFinished;
    
    public FireSimulation(SimulationConfig config) {
        this.config = config;
        this.forest = new Forest(config.getForestHeight(), config.getForestWidth());
        this.propagationProbability = config.getPropagationProbability();
        this.random = new Random();
        this.currentStep = 0;
        this.isFinished = false;
        
        // Initialiser les points de départ du feu
        initializeFire(config.getFireStartPoints());
    }
    
    /**
     * Initialise les points de départ du feu
     */
    private void initializeFire(List<SimulationConfig.FireStartPoint> fireStartPoints) {
        for (SimulationConfig.FireStartPoint point : fireStartPoints) {
            if (point.getRow() >= 0 && point.getRow() < forest.getHeight() &&
                point.getCol() >= 0 && point.getCol() < forest.getWidth()) {
                forest.setCellState(point.getRow(), point.getCol(), CellState.BURNING);
            }
        }
    }
    
    /**
     * Exécute une étape de la simulation
     */
    public void step() {
        if (isFinished) {
            return;
        }
        
        currentStep++;
        
        // Récupérer toutes les cellules en feu
        List<Cell> burningCells = forest.getBurningCells();
        
        if (burningCells.isEmpty()) {
            isFinished = true;
            return;
        }
        
        // Pour chaque cellule en feu, éteindre le feu et propager
        for (Cell burningCell : burningCells) {
            // Éteindre le feu (devient cendres)
            burningCell.setState(CellState.BURNED);
            
            // Propager aux cellules adjacentes
            propagateFire(burningCell.getRow(), burningCell.getCol());
        }
    }
    
    /**
     * Propage le feu aux cellules adjacentes selon la probabilité
     */
    private void propagateFire(int row, int col) {
        List<Cell> adjacentCells = forest.getAdjacentCells(row, col);
        
        for (Cell adjacentCell : adjacentCells) {
            // Ne propager que vers les cellules saines
            if (adjacentCell.isHealthy()) {
                if (random.nextDouble() < propagationProbability) {
                    adjacentCell.setState(CellState.BURNING);
                }
            }
        }
    }
    
    /**
     * Exécute la simulation complète jusqu'à la fin
     */
    public void runToCompletion() {
        while (!isFinished) {
            step();
        }
    }
    
    /**
     * Exécute la simulation pour un nombre d'étapes donné
     */
    public void runForSteps(int maxSteps) {
        int steps = 0;
        while (!isFinished && steps < maxSteps) {
            step();
            steps++;
        }
    }
    
    /**
     * Réinitialise la simulation
     */
    public void reset() {
        // Recréer la forêt
        this.forest = new Forest(config.getForestHeight(), config.getForestWidth());
        
        // Réinitialiser les variables
        this.currentStep = 0;
        this.isFinished = false;
        
        // Réinitialiser les points de départ du feu
        initializeFire(config.getFireStartPoints());
    }
    
    // Getters
    public Forest getForest() {
        return forest;
    }
    
    public int getCurrentStep() {
        return currentStep;
    }
    
    public boolean isFinished() {
        return isFinished;
    }
    
    public double getPropagationProbability() {
        return propagationProbability;
    }
    
    public SimulationConfig getConfig() {
        return config;
    }
    
    /**
     * Obtient les statistiques de la simulation
     */
    public SimulationStats getStats() {
        return new SimulationStats(
            currentStep,
            forest.getHeight() * forest.getWidth(),
            forest.getHealthyCellCount(),
            forest.getBurningCellCount(),
            forest.getBurnedCellCount(),
            isFinished
        );
    }
    
    /**
     * Statistiques de la simulation
     */
    public static class SimulationStats {
        private final int step;
        private final int totalCells;
        private final int healthyCells;
        private final int burningCells;
        private final int burnedCells;
        private final boolean finished;
        
        public SimulationStats(int step, int totalCells, int healthyCells, 
                             int burningCells, int burnedCells, boolean finished) {
            this.step = step;
            this.totalCells = totalCells;
            this.healthyCells = healthyCells;
            this.burningCells = burningCells;
            this.burnedCells = burnedCells;
            this.finished = finished;
        }
        
        // Getters
        public int getStep() { return step; }
        public int getTotalCells() { return totalCells; }
        public int getHealthyCells() { return healthyCells; }
        public int getBurningCells() { return burningCells; }
        public int getBurnedCells() { return burnedCells; }
        public boolean isFinished() { return finished; }
        
        @Override
        public String toString() {
            return String.format(
                "Étape %d - Total: %d, Saines: %d, En feu: %d, Brûlées: %d%s",
                step, totalCells, healthyCells, burningCells, burnedCells,
                finished ? " (Terminé)" : ""
            );
        }
    }
} 