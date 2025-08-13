package com.wildfire.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente la forêt comme une grille de cellules
 */
public class Forest {
    private final int height;
    private final int width;
    private final Cell[][] grid;
    
    public Forest(int height, int width) {
        this.height = height;
        this.width = width;
        this.grid = new Cell[height][width];
        
        // Initialiser toutes les cellules comme saines
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[row][col] = new Cell(row, col);
            }
        }
    }
    
    public int getHeight() {
        return height;
    }
    
    public int getWidth() {
        return width;
    }
    
    public Cell getCell(int row, int col) {
        if (row < 0 || row >= height || col < 0 || col >= width) {
            return null;
        }
        return grid[row][col];
    }
    
    public void setCellState(int row, int col, CellState state) {
        if (row >= 0 && row < height && col >= 0 && col < width) {
            grid[row][col].setState(state);
        }
    }
    
    public List<Cell> getAdjacentCells(int row, int col) {
        List<Cell> adjacent = new ArrayList<>();
        
        // Vérifier les 4 directions : haut, droite, bas, gauche
        int[][] directions = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        
        for (int[] dir : directions) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];
            
            if (newRow >= 0 && newRow < height && newCol >= 0 && newCol < width) {
                adjacent.add(grid[newRow][newCol]);
            }
        }
        
        return adjacent;
    }
    
    public List<Cell> getBurningCells() {
        List<Cell> burning = new ArrayList<>();
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (grid[row][col].isBurning()) {
                    burning.add(grid[row][col]);
                }
            }
        }
        return burning;
    }
    
    public boolean hasBurningCells() {
        return !getBurningCells().isEmpty();
    }
    
    public int getBurningCellCount() {
        return getBurningCells().size();
    }
    
    public int getBurnedCellCount() {
        int count = 0;
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (grid[row][col].isBurned()) {
                    count++;
                }
            }
        }
        return count;
    }
    
    public int getHealthyCellCount() {
        int count = 0;
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (grid[row][col].isHealthy()) {
                    count++;
                }
            }
        }
        return count;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                sb.append(grid[row][col].toString()).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
} 