public class Square {

    private int sideLength;

    // Constructor
    public Square(int initialLength) {
        sideLength = initialLength;
    }

    // Method to calculate area
    public int getArea() {
        return sideLength * sideLength;
    }

    // Method to grow the square
    public void grow() {
        sideLength = 2 * sideLength;
    }
}