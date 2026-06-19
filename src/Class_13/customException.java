package Class_13;

public class customException extends Exception {
    private double degree;

    customException(double degree) {
        this.degree = degree;
    }

    public void printDegree() {
        System.out.println("The temperature is: " + degree);
    }

    public String getDegree() {
        return ("Temperature has exceeded the limit.");
    }

    public static void main(String[] args) {
        double temperature = 48;

        System.out.println("Checking temperature value: " + temperature + "°C");

        try {
            if (temperature > 45) {
                throw new customException(temperature);
            }
            System.out.println("Temperature is within the safe range.");

        } catch (customException e) {
            System.err.println("\nAn error occurred!");

            String errorMessage = e.getDegree();
            System.err.println("Message: " + errorMessage);

            e.printDegree();
        }
    }
}