package com.wildfire.model;

/**
 * Représente l'état d'une cellule de la forêt
 */
public enum CellState {
    /** Cellule saine (pas de feu) */
    HEALTHY,
    
    /** Cellule en feu */
    BURNING,
    
    /** Cellule brûlée (cendres) */
    BURNED
} 