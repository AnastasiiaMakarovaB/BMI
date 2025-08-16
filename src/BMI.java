public class BMI {
    public static void main(String[] args) {
        BMIService bmiService = new BMIService();

        double weight = 98; // вес в кг
        double height = 1.87; // рост в метрах

        int bmi = bmiService.calculate(weight, height);
        System.out.println("BMI: " + bmi); // должно вывести 28
    }
}
