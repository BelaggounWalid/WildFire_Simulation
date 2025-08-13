package com.wildfire.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * Configuration de la simulation de feu de forêt
 */
public class SimulationConfig {
    private int forestHeight;
    private int forestWidth;
    private double propagationProbability;
    private List<FireStartPoint> fireStartPoints;
    
    public SimulationConfig() {
        this.fireStartPoints = new ArrayList<>();
    }
    
    /**
     * Charge la configuration depuis un fichier de propriétés
     */
    public void loadFromFile(String filename) throws IOException {
        Properties props = new Properties();
        try (InputStream input = new FileInputStream(filename)) {
            props.load(input);
        }
        
        // Dimensions de la forêt
        this.forestHeight = Integer.parseInt(props.getProperty("forest.height", "10"));
        this.forestWidth = Integer.parseInt(props.getProperty("forest.width", "10"));
        
        // Probabilité de propagation
        this.propagationProbability = Double.parseDouble(
            props.getProperty("fire.propagation.probability", "1")
        );
        
        // Points de départ du feu
        this.fireStartPoints.clear();
        String firePoints = props.getProperty("fire.start.points", "0,0");
        String[] points = firePoints.split(";");
        
        for (String point : points) {
            String[] coords = point.trim().split(",");
            if (coords.length == 2) {
                int row = Integer.parseInt(coords[0]);
                int col = Integer.parseInt(coords[1]);
                this.fireStartPoints.add(new FireStartPoint(row, col));
            }
        }
    }
    
    
    
  
    public int getForestHeight() {
        return forestHeight;
    }
    
    public int getForestWidth() {
        return forestWidth;
    }
    
    public double getPropagationProbability() {
        return propagationProbability;
    }
    
    public List<FireStartPoint> getFireStartPoints() {
        return new ArrayList<>(fireStartPoints);
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Configuration de la simulation:\n");
        sb.append("  Dimensions: ").append(forestHeight).append("x").append(forestWidth).append("\n");
        sb.append("  Probabilité de propagation: ").append(propagationProbability).append("\n");
        sb.append("  Points de départ du feu: ");
        for (FireStartPoint point : fireStartPoints) {
            sb.append("(").append(point.getRow()).append(",").append(point.getCol()).append(") ");
        }
        return sb.toString();
    }
    
    /**
     * Point de départ du feu
     */
    public static class FireStartPoint {
        private final int row;
        private final int col;
        
        public FireStartPoint(int row, int col) {
            this.row = row;
            this.col = col;
        }
        
        public int getRow() {
            return row;
        }
        
        public int getCol() {
            return col;
        }
    }
} 