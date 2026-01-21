import java.util.Scanner;

public class UserInput {
    public String obtainBMISystem() {
        System.out.println("Welcome to the BMI calculator app!");
        System.out.println("Please select the preferred BMI calculation system (Imperial/Metric):");
        Scanner sc = new Scanner(System.in);
        String bmiSystem = sc.next();

        if (!(bmiSystem.equalsIgnoreCase("Imperial") ||
                bmiSystem.equalsIgnoreCase("Metric"))) {
            return "";
        }
        return bmiSystem;
    }

    public double obtainWeight(String bmiSystem) {
        double weight = 0;
        boolean isInvalidInput = true;
        while (isInvalidInput) {
            Scanner sc = new Scanner(System.in);
            switch (bmiSystem.toUpperCase()) {
                case "IMPERIAL":
                    System.out.println("Enter weight in Pounds:");
                    break;
                case "METRIC":
                    System.out.println("Enter weight in Kilos:");
                    break;
                case "":
                    System.out.println("Please Enter a valid BMI System as input");
                    break;
            }
            if (sc.hasNextDouble()) {
                weight = sc.nextDouble();
                if (weight > 0) {
                    return weight;
                } else {
                    System.out.println("Weight must be greater than 0.");
                }
            } else {
                System.out.println("Please enter a valid weight");
                weight = 0;
            }
        }
        return weight;
    }

    public double obtainHeight(String bmiSystem) {
        double height = 0;
        boolean isInvalidInput = true;
        while (isInvalidInput) {
            Scanner sc = new Scanner(System.in);
            switch (bmiSystem.toUpperCase()) {
                case "IMPERIAL":
                    System.out.print("Enter height in Inches:");
                    break;
                case "METRIC":
                    System.out.print("Enter weight in Meters:");
                    break;
                case "":
                    System.out.println("Please Enter a valid BMI System as input");
                    break;
            }
            if (sc.hasNextDouble()) {
                height = sc.nextDouble();
                isInvalidInput = false;
            } else {
                System.out.println("Height must be greater than 0.");
                height = 0;
            }
        }
        return height;

    }
}
