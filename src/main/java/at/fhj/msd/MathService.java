package at.fhj.msd;

import java.util.List;

public class MathService {

    public static double average(List<Integer> numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.size(); i++) {
            sum += numbers.get(i);
        }
        return (double) sum / numbers.size();
    }
}
