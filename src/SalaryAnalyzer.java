import java.util.*;
import java.util.stream.*;

public class SalaryAnalyzer {

    /**
     * Analiza rozkładu wynagrodzeń
     */
    public static void analyzeDistribution(List<Employee> employees, double rangeSize) {
        Map<String, Long> distribution = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> {
                            double lower = Math.floor(e.getSalary() / rangeSize) * rangeSize;
                            double upper = lower + rangeSize - 1;
                            return String.format("%.2f-%.2f", lower, upper);
                        },
                        TreeMap::new,
                        Collectors.counting()
                ));

        distribution.forEach((range, count) ->
                System.out.printf("Range %s -> %d employees\n", range, count)
        );
    }

    /**
     * Znajdowanie wartości odstających (outliers) wg reguły 1.5 IQR
     */
    public static List<Employee> findOutliers(List<Employee> employees) {
        List<Double> salaries = employees.stream()
                .map(Employee::getSalary)
                .sorted()
                .collect(Collectors.toList());

        int n = salaries.size();
        if (n < 4) return Collections.emptyList();

        double q1 = salaries.get(n / 4);
        double q3 = salaries.get(3 * n / 4);
        double iqr = q3 - q1;

        double lowerBound = q1 - 1.5 * iqr;
        double upperBound = q3 + 1.5 * iqr;

        return employees.stream()
                .filter(e -> e.getSalary() < lowerBound || e.getSalary() > upperBound)
                .collect(Collectors.toList());
    }

    /**
     * Oblicza współczynnik Giniego (nierówności wynagrodzeń)
     */
    public static double calculateGiniCoefficient(List<Employee> employees) {
        int n = employees.size();
        if (n == 0) return 0.0;

        List<Double> salaries = employees.stream()
                .map(Employee::getSalary)
                .sorted()
                .collect(Collectors.toList());

        double cumulativeDiff = 0;
        double sum = salaries.stream().mapToDouble(Double::doubleValue).sum();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cumulativeDiff += Math.abs(salaries.get(i) - salaries.get(j));
            }
        }

        return cumulativeDiff / (2 * n * sum);
    }
}
