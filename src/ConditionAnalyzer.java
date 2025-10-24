import java.util.*;
import java.util.stream.Collectors;

public class ConditionAnalyzer {

    /**
     * Sprawdza, czy przynajmniej jeden pracownik jest w delegacji
     */
    public static boolean hasDelegation(List<Employee> employees) {
        return employees.stream()
                .anyMatch(e -> e.getEmployeeCondition() == EmployeeCondition.DELEGATION);
    }

    /**
     * Sprawdza, czy wszyscy pracownicy są obecni
     */
    public static boolean allPresent(List<Employee> employees) {
        return employees.stream()
                .allMatch(e -> e.getEmployeeCondition() == EmployeeCondition.PRESENT);
    }

    /**
     * Sprawdza, czy nikt nie jest chory
     */
    public static boolean noneSick(List<Employee> employees) {
        return employees.stream()
                .noneMatch(e -> e.getEmployeeCondition() == EmployeeCondition.SICK);
    }

    /**
     * Podsumowanie liczby pracowników w każdym stanie
     */
    public static Map<EmployeeCondition, Long> conditionSummary(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getEmployeeCondition, Collectors.counting()));
    }
}
