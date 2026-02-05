package com.cleancode.lsp.refactored;

public class TestShapes {

    public static void main(String[] args) {
        Shape rectangle = new Rectangle(5, 4);
        Shape square = new Square(5);

        System.out.println(rectangle.getName() + " area: " + rectangle.getArea());
        System.out.println(square.getName() + " area: " + square.getArea());

        // Both can be used polymorphically through Shape interface
        printArea(rectangle);
        printArea(square);
    }

    private static void printArea(Shape shape) {
        System.out.println(shape.getName() + " has area: " + shape.getArea());
    }
}
