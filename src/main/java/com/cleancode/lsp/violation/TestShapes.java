package com.cleancode.lsp.violation;

public class TestShapes {

    public static void testRectangle(Rectangle rectangle) {
        rectangle.setWidth(5);
        rectangle.setHeight(4);

        // Expected: 20 for Rectangle
        // Actual: 16 for Square (breaks LSP)
        System.out.println("Expected area: 20, Actual area: " + rectangle.getArea());
    }

    public static void main(String[] args) {
        System.out.println("Testing Rectangle:");
        testRectangle(new Rectangle());

        System.out.println("\nTesting Square (should work if LSP is followed):");
        testRectangle(new Square());  // Breaks expectation!
    }
}
