package com.cleancode.lsp.refactored;

public class Square implements Shape {
    private final int side;

    public Square(int side) {
        this.side = side;
    }

    public int getSide() { 
        return side; 
    }

    @Override
    public int getArea() {
        return side * side;
    }

    @Override
    public String getName() {
        return "Square";
    }
}
