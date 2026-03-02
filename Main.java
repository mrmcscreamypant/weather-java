import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        final ArrayList<Double> data = new ArrayList<>();
        for (final Double temp : new Double[]{100.5, 98.5, 102.0, 103.9, 87.5, 105.2, 90.3, 94.8, 109.1, 102.1, 107.4, 93.2}) {
            data.add(temp); 
        }
        final WeatherData test = new WeatherData(data);
        System.out.println(test);
        System.out.println(test.longestHeatWave(100.5));
        test.cleanData(100.0, 105.0);
        System.out.println(test);
    }
}
