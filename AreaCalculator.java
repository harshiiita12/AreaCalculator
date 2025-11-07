public class AreaCalculator {
        public double calculateArea(double radius) {
            return 3.14159 * radius * radius;
        }

        public int calculateArea(int side) {
            return side * side;
        }

        public int calculateArea(int length, int breadth) {
            return length * breadth;
        }
        public static void main(String[] args) {
            AreaCalculator area = new AreaCalculator();

            double circleArea = area.calculateArea(5.8);
            int squareArea = area.calculateArea(4);
            int rectangleArea = area.calculateArea(5, 20);
            System.out.println("Area of Circle: " + circleArea);
            System.out.println("Area of Square: " + squareArea);
            System.out.println("Area of Rectangle: " + rectangleArea);
        }
    }


