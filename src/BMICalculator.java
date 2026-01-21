public class BMICalculator {
    private double weightInPounds;
    private double heightInInches;
    private double weightInKilos;
    private double heightInMeters;

    public BMICalculator() {
        this.weightInPounds = 154;
        this.heightInInches = 69;
        this.weightInKilos = 70;
        this.heightInMeters = 1.75;
    }

    public double calculateBmiImperial(double weightInPounds, double heightInInches) {
        this.weightInPounds = weightInPounds;
        this.heightInInches = heightInInches;
        return (this.weightInPounds * 703) / (this.heightInInches * this.heightInInches);
    }

    public double calculateBmiMetric(double weightInKilos, double heightInMeters) {
        this.weightInKilos = weightInKilos;
        this.heightInMeters = heightInMeters;
        return this.weightInKilos / (this.heightInMeters * this.heightInMeters);
    }

    public String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "UnderWeight";
        } else if (bmi < 25) {
            return "NormalWeight";
        } else if (bmi < 30) {
            return "OverWeight";
        } else {
            return "Obese";
        }
    }
}
