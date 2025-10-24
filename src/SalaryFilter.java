import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class SalaryFilter {

    /** Pracownicy zarabiający co najmniej minSalary */
    public static Predicate<Employee> minSalary(double minSalary) {
        return e -> e.getSalary() >= minSalary;
    }

    /** Pracownicy w zakresie [min, max] */
    public static Predicate<Employee> salaryRange(double min, double max) {
        return e -> e.getSalary() >= min && e.getSalary() <= max;
    }

    /** Pracownicy powyżej określonego percentyla */
    public static Predicate<Employee> abovePercentile(List<Employee> employees, double percentile) {
        if (employees.isEmpty()) return e -> false;

        List<Double> salaries = employees.stream()
                .map(Employee::getSalary)
                .sorted()
                .collect(Collectors.toList());

        int index = (int) Math.ceil(percentile / 100.0 * salaries.size()) - 1;
        double threshold = salaries.get(Math.max(0, index));

        return e -> e.getSalary() >= threshold;
    }
}
