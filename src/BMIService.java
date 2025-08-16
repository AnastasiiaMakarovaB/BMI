public class BMIService {

    public int calculate(double weightKg, double heightMeters) {
        if (heightMeters <= 0) {
            throw new IllegalArgumentException("Рост должен быть больше 0");
        }
        double index = weightKg / (heightMeters * heightMeters);
        return (int) index;
    }
}
