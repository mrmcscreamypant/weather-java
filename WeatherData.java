import java.util.ArrayList;

public class WeatherData {
    private final ArrayList<Double> tempratures;

    public WeatherData(ArrayList<Double> temps) {
        this.tempratures = new ArrayList<>(temps.size());
        for (final Double temp: temps) {
            this.tempratures.add(temp); // I have had too many issues from *not* doing this
        }
    }

    public void cleanData(double lower, double upper) {
        this.tempratures.removeIf(temp->(temp < lower || temp > upper));
    }

    // I don't trust the user and will return 0 if there is no heatwave found. ALWAYS FAIL GRACEFULLY.
    public int longestHeatWave(double threshold) {
        int longest = 0;
        int current = 0;
        for (final Double temp: this.tempratures) {
            if (temp > threshold) { // You said "greater"
                current += 1;
                if (current > longest) longest = current;
            } else {
                current = 0;
            }
        }
        return longest==1?0:longest;
    }

    public String toString() {
        String result = "";
        int i = 0;
        for (final Double temp: this.tempratures) {
            result += temp + (i<(this.tempratures.size()-1)?" | ":"");
            i++;
        }
        return result;
    }
}
