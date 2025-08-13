package com.wildfire.model;

/**
 * Représente une cellule de la forêt
 */
public class Cell {
    private final int row;
    private final int col;
    private CellState state;
    
    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.state = CellState.HEALTHY;
    }
    
    public Cell(int row, int col, CellState initialState) {
        this.row = row;
        this.col = col;
        this.state = initialState;
    }
    
    public int getRow() {
        return row;
    }
    
    public int getCol() {
        return col;
    }
    
    public CellState getState() {
        return state;
    }
    
    public void setState(CellState state) {
        this.state = state;
    }
    
    public boolean isBurning() {
        return state == CellState.BURNING;
    }
    
    public boolean isHealthy() {
        return state == CellState.HEALTHY;
    }
    
    public boolean isBurned() {
        return state == CellState.BURNED;
    }
    
    @Override
    public String toString() {
        switch (state) {
            case HEALTHY: return ".";
            case BURNING: return "F";
            case BURNED: return "X";
            default: return "?";
        }
    }
} 