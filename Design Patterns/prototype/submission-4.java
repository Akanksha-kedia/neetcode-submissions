

interface Shape {
    Shape clone();
}

class Rectangle implements Shape {
    private final int width;
    private final int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth()  { return width; }
    public int getHeight() { return height; }

    @Override
    public Rectangle clone() {
        return new Rectangle(width, height);
    }
}

class Square implements Shape {
    private final int length;

    public Square(int length) {
        this.length = length;
    }

    public int getLength() { return length; }

    @Override
    public Square clone() {
        return new Square(length);
    }
}

class Test {
    public List<Shape> cloneShapes(List<Shape> shapes) {
        List<Shape> copies = new ArrayList<>();
        for (Shape s : shapes) {
            copies.add(s.clone());
        }
        return copies;
    }
}