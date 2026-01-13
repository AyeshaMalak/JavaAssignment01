import java.util.Scanner;

public class JavaClass {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Question:1 Program for calculating percentage
        System.out.println("Percentage Calculation Program");
        System.out.println("Enter Obtained Marks:");
        float obtainedMarks = input.nextFloat();

        System.out.println("Enter Total Marks to calculate Percentage:");
        float totalMarks = input.nextFloat();

        float percentage = (obtainedMarks / totalMarks) * 100;
        System.out.println("Calculated Percentage is:" + percentage);


        // Question:2 Program for calculating circumference and area of circle

        System.out.println("Circumference and Area of Circle calculation program");
        System.out.println("Enter radius of circle:");
        float radius = input.nextFloat();

        float pie = 3.14f;
        float circumference = 2 * pie * radius;
        float area = pie * radius * radius;

        System.out.println("Circumference of Circle is:" + circumference);
        System.out.println("Area of circle is:" + area);


        // Question:3 Program for calculating Discounted Price with given input

        System.out.println("Discounted Price Calculation program with fixed input");
        int originalPriceFixed = 3000;
        int discountPercentageFixed = 20;
        int discountAmountFixed = (originalPriceFixed * discountPercentageFixed) / 100;
        int discountedPriceFixed = originalPriceFixed - discountAmountFixed;

        System.out.println("The discounted Price is:" + discountedPriceFixed);


        // Question :4 Program for calculating discounted price by taking input

        System.out.println("Discounted Price Calculation program with user input");
        System.out.println("Enter original price:");
        int originalPrice = input.nextInt();

        System.out.println("Enter Discount percentage:");
        int discountPercentage = input.nextInt();

        int discountAmount = (originalPrice * discountPercentage) / 100;
        int discountedPrice = originalPrice - discountAmount;

        System.out.println("The discounted Price is:" + discountedPrice);


        // Question:5 Program for calculating Power

        System.out.println("Power Calculation Program");
        System.out.println("Enter Voltage:");
        double voltage = input.nextDouble();

        System.out.println("Enter current:");
        double current = input.nextDouble();

        double power = voltage * current;
        System.out.println("The power is: " + power + " watts");


        // Question:6 Program for calculating area of trapezoid

        System.out.println("Area of Trapezoid Calculation Program");
        System.out.println("Enter length of parallel sides a and b:");
        double x = input.nextDouble();
        double y = input.nextDouble();

        System.out.println("Enter the height or perpendicular distance h:");
        double h = input.nextDouble();

        double areaTrapezoid = (h * (x + y)) / 2;
        System.out.println("The area of trapezoid is:" + areaTrapezoid);



        // Question:7 program for determining whether the number is even or odd

        System.out.println("Even or odd number Program");
        System.out.println("Enter a number to check even or odd:");
        int num = input.nextInt();
        if (num % 2 == 0) {
            System.out.println("The number is even\n");
        } else {
            System.out.println("The number is odd\n");
        }


        // Question:8 Program for Area of triangle
    
        System.out.println("Area of triangle Calculation Program");
        System.out.println("Enter length of first side:");
        int a = input.nextInt();
        System.out.println("Enter length of second side:");
        int b = input.nextInt();
        System.out.println("Enter length of third side:");
        int c = input.nextInt();

        double s = (a + b + c) / 2.0;
        double areaTriangle = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        System.out.println("The Area of triangle is:" + areaTriangle);

        input.close();
    }
}
