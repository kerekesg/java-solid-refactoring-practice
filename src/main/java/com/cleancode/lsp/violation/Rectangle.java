package com.cleancode.lsp.violation;

/**
 * VIOLATION: This violates Liskov Substitution Principle
 * Square cannot properly substitute Rectangle without breaking expectations
 * 
 * EXERCISE: Test with the main method and see why it breaks LSP
 */
public class Rectangle {
    protected int width;
    protected int height;

    public void setWidth(int width) { 
        this.width = width; 
    }

    public void setHeight(int height) { 
        this.height = height; 
    }

    public int getWidth() { 
        return width; 
    }

    public int getHeight() { 
        return height; 
    }

    public int getArea() { 
        return width * height; 
    }
}
