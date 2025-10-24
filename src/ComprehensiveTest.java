import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class ComprehensiveTest {

    @Test
    public void testCompleteWorkflow() {
        // 1. Stwórz system z grupami
        ClassContainer container = new ClassContainer();
        container.addClass("IT", 10);
        container.addClass("HR", 5);

        EmployeeGroup itGroup = container.getGroup("IT");
        EmployeeGroup hrGroup = container.getGroup("HR");

        // 2. Dodaj pracowników
        itGroup.addEmployee(new Employee("Jan", "Kowalski", 1990, 8000, EmployeeCondition.PRESENT));
        itGroup.addEmployee(new Employee("Anna", "Nowak", 1985, 9000, EmployeeCondition.DELEGATION));
        itGroup.addEmployee(new Employee("Piotr", "Kowalski", 1988, 7500, EmployeeCondition.PRESENT));

        hrGroup.addEmployee(new Employee("Maria", "Zielińska", 1992, 5500, EmployeeCondition.PRESENT));
        hrGroup.addEmployee(new Employee("Tomasz", "Wiśniewski", 1980, 6000, EmployeeCondition.SICK));

        // 3. Testuj wszystkie funkcjonalności

        // 🔹 Grupowanie według stanu
        Map<EmployeeCondition, List<Employee>> byCondition = itGroup.groupByCondition();
        assertTrue(byCondition.containsKey(EmployeeCondition.PRESENT));
        assertEquals(2, byCondition.get(EmployeeCondition.PRESENT).size());

        // 🔹 Najstarszy i najmłodszy
        assertEquals("Anna", itGroup.oldestEmployee().get().getName());
        assertEquals("Jan", itGroup.youngestEmployee().get().getName());

        // 🔹 Średni wiek
        double avgAge = itGroup.getAverageAge();
        assertTrue(avgAge > 30 && avgAge < 40);

        // 🔹 Duplikaty
        int removed = itGroup.removeDuplicates();
        assertEquals(0, removed); // żadne duplikaty na podstawie imienia + nazwiska

        // 🔹 Filtr wynagrodzeń
        List<Employee> topEarners = itGroup.getTopEarners(2);
        assertEquals(2, topEarners.size());
        assertTrue(topEarners.get(0).getSalary() >= topEarners.get(1).getSalary());

        // 🔹 Sprawdzenie delegacji i stanów
        assertTrue(itGroup.hasEmployeesOnDelegation());
        assertFalse(itGroup.allEmployeesPresent());
        assertTrue(itGroup.noEmployeesSick());

        Map<EmployeeCondition, Long> conditionSummary = itGroup.getConditionSummary();
        assertEquals(2, conditionSummary.get(EmployeeCondition.PRESENT).longValue());
        assertEquals(1, conditionSummary.get(EmployeeCondition.DELEGATION).longValue());

        // 🔹 Grupowanie wynagrodzeń
        Map<Double, List<Employee>> salaryGroups = itGroup.groupBySalary();
        assertTrue(salaryGroups.containsKey(8000.0));

        Map<String, List<Employee>> salaryRanges = itGroup.groupBySalaryRange(2000);
        assertTrue(!salaryRanges.isEmpty());

        // 🔹 Percentyl
        List<Employee> above75 = itGroup.filterByPercentile(75);
        assertEquals(1, above75.size());
        assertEquals("Anna", above75.get(0).getName());

        // 🔹 Gini i analiza
        double gini = SalaryAnalyzer.calculateGiniCoefficient(itGroup.employees);
        assertTrue(gini >= 0 && gini <= 1);

        double median = itGroup.medianSalary();
        assertEquals(8000.0, median, 0.01); // środkowa z [7500, 8000, 9000]

        // Filtrowanie po wynagrodzeniu
        List<Employee> highEarners = itGroup.filterByMinSalary(8000);
        assertEquals(2, highEarners.size());

        // Najstarszy/najmłodszy
        Optional<Employee> oldest = itGroup.oldestEmployee();
        assertTrue(oldest.isPresent());
        assertEquals("Nowak", oldest.get().getSurname());

        // Sprawdzenie delegacji
        assertTrue(itGroup.hasEmployeesOnDelegation());
        assertFalse(hrGroup.hasEmployeesOnDelegation());

        // Statystyki kontenerów
        Map<String, Integer> stats = container.countEmployeesInGroups();
        assertEquals(Integer.valueOf(3), stats.get("IT"));
        assertEquals(Integer.valueOf(2), stats.get("HR"));
    }
}
