// Interface definition
interface Drawable {
    void draw();
    double getArea();
}

// Implementation
class Rectangle implements Drawable {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing rectangle with width: " + width + " and height: " + height);
    }
    
    @Override
    public double getArea() {
        return width * height;
    }
}

// Test
 class Test {
    public static void main(String[] args) {
        Drawable rect = new Rectangle(5.0, 3.0);
        rect.draw();
        System.out.println("Area: " + rect.getArea());
    }
}