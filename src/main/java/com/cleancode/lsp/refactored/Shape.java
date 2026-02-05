package com.cleancode.lsp.refactored;

/**
 * REFACTORED: Using composition over inheritance
 * Rectangle and Square are now independent implementations
 */
public interface Shape {
    int getArea();
    String getName();
}
