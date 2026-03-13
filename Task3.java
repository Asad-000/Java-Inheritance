class Rectangle {
    int length;
    int breadth;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public void Area() {
        int area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
    public void Parameter() {
        int parameter = 2 * (length + breadth);
        System.out.println("Parameter of Rectangle: " + parameter);
    }
}
class Square extends Rectangle {
    Square(int side) {
        super(side, side);
    }
    public void area() {
        int area = length * breadth;
        System.out.println("Area of Square: " + area);
    }
    public void parameter() {
        int parameter = 4 * length;
        System.out.println("Parameter of Square:" + parameter);
    }
}

class Task3 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(7,8);
        Square s = new Square(5);

        r.Area();
        r.Parameter();

        s.area();
        s.parameter();
    }
}