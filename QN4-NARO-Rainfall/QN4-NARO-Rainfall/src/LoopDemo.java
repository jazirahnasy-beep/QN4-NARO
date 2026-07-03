/**
 * Part (a): for loop vs while loop, both recording 30 days of rainfall (mm).
 */
public class LoopDemo {
    public static void main(String[] args) {
        int[] rainfallFor = new int[30];
        java.util.Random rand = new java.util.Random();

        // --- for loop version ---
        // Best when the number of iterations (30 days) is known up front;
        // the counter, condition and increment all live in one line.
        for (int day = 0; day < 30; day++) {
            rainfallFor[day] = rand.nextInt(61); // 0 - 60 mm
        }

        // --- while loop version ---
        // Best when the loop should keep going until some condition is met
        // that isn't a simple fixed count (e.g. "until the sensor stops
        // sending data"). Here it's forced to imitate a 30-day count, which
        // needs an extra counter variable declared and updated separately.
        int[] rainfallWhile = new int[30];
        int day = 0;
        while (day < 30) {
            rainfallWhile[day] = rand.nextInt(61);
            day++;
        }

        System.out.println("30 daily readings recorded with both loop styles.");
    }
}
