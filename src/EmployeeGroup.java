import java.util.*;
import java.util.stream.Collectors;

public class EmployeeGroup {
    String groupName;
    int upperLimit;
    List<Employee> employees = new ArrayList<>();

    public EmployeeGroup(String groupName, int upperLimit) {
        this.groupName = groupName;
        this.upperLimit = upperLimit;
    }

    void addEmployee(Employee e) {
        if (employees.size() >= upperLimit) {
            System.out.println("This group reached its upper limit!");
            return;
        } else if (employees.contains(e)) {
            System.out.println("This employee is already in the group!");
            return;
        }
        employees.add(e);
    }

    void removeEmployee(Employee e) {
        employees.remove(e);
    }

    void addSalary(Employee e, double amount) {
        for (Employee e1 : employees) {
            if (e1.equals(e)) {
                e1.setSalary(e1.getSalary() + amount);
            }
        }
    }

    public Employee search(String name, String surname) {
        Comparator<Employee> byNameSurname = Comparator
                .comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Employee::getSurname, String.CASE_INSENSITIVE_ORDER);

        Employee pattern = new Employee(name, surname, 0, 0, null);

        return employees.stream()
                .filter(e -> byNameSurname.compare(e, pattern) == 0)
                .findFirst()
                .orElse(null);
    }

    // 🔍 Szukanie po fragmencie imienia lub nazwiska
    public List<Employee> searchPartial(String fragment) {
        List<Employee> result = new ArrayList<>();
        String lowerFragment = fragment.toLowerCase();

        for (Employee e : employees) {
            if (e.getName().toLowerCase().contains(lowerFragment) ||
                    e.getSurname().toLowerCase().contains(lowerFragment)) {
                result.add(e);
            }
        }
        return result;
    }

    // g) Liczy pracowników o danym stanie (EmployeeCondition)
    public long countByCondition(EmployeeCondition condition) {
        return employees.stream()
                .filter(e -> e.getEmployeeCondition() == condition)
                .count();
    }

    // h) Wypisuje informacje o wszystkich pracownikach
    public void summary() {
        System.out.println("Summary of group: " + groupName);
        for (Employee e : employees) {
            e.print();
            System.out.println("----------------------");
        }
    }

    // i) Zwraca posortowaną listę po imieniu i nazwisku (alfabetycznie)
    public List<Employee> sortByName() {
        List<Employee> sorted = new ArrayList<>(employees);
        sorted.sort(Comparator
                .comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Employee::getSurname, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }

    // j) Zwraca posortowaną listę po wynagrodzeniu malejąco
    public List<Employee> sortBySalary() {
        List<Employee> sorted = new ArrayList<>(employees);
        sorted.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e2.getSalary(), e1.getSalary()); // malejąco
            }
        });
        return sorted;
    }

    // k) Zwraca pracownika o najwyższym wynagrodzeniu (Collections.max)
    public Employee max() {
        return Collections.max(employees);
    }


    public int removeDuplicates() {
        Set<Employee> uniqueEmployees = new LinkedHashSet<>(employees);

        List<Employee> newList = new ArrayList<>(uniqueEmployees);

        int removedCount = employees.size() - newList.size();
        return removedCount;
    }

    public Map<EmployeeCondition, List<Employee>> groupByCondition() {
        // Grupowanie pracowników po stanie
        Map<EmployeeCondition, List<Employee>> grouped = employees.stream()
                .collect(Collectors.groupingBy(Employee::getEmployeeCondition));

        // Sortowanie każdej listy alfabetycznie po nazwisku (i imieniu)
        for (List<Employee> list : grouped.values()) {
            list.sort(Comparator
                    .comparing(Employee::getSurname, String.CASE_INSENSITIVE_ORDER)
                    .thenComparing(Employee::getName, String.CASE_INSENSITIVE_ORDER));
        }

        // Obsługa brakujących stanów (puste listy)
        for (EmployeeCondition condition : EmployeeCondition.values()) {
            grouped.putIfAbsent(condition, new ArrayList<>());
        }

        return grouped;
    }

    public double medianSalary() {
        if (employees.isEmpty()) {
            return 0.0;
        }

        // Tworzymy kopię listy, żeby nie modyfikować oryginalnej
        List<Double> salaries = employees.stream()
                .map(Employee::getSalary)
                .sorted()
                .collect(Collectors.toList());

        int size = salaries.size();
        int middle = size / 2;

        if (size % 2 == 1) {
            // Nieparzysta liczba pracowników – zwracamy środkową wartość
            return salaries.get(middle);
        } else {
            // Parzysta liczba – średnia z dwóch środkowych
            return (salaries.get(middle - 1) + salaries.get(middle)) / 2.0;
        }
    }

    public Optional<Employee> oldestEmployee() {
        return employees.stream()
                .min(Comparator.comparingInt(Employee::getBirthYear));
    }

    /**
     * Zwraca najmłodszego pracownika (największy rok urodzenia)
     */
    public Optional<Employee> youngestEmployee() {
        return employees.stream()
                .max(Comparator.comparingInt(Employee::getBirthYear));
    }

    /**
     * Zwraca średni wiek pracowników
     */
    public double getAverageAge() {
        if (employees.isEmpty()) {
            return 0.0;
        }

        return employees.stream()
                .mapToInt(Employee::getAge)
                .average()
                .orElse(0.0);
    }

    /**
     * Zwraca obiekt AgeStatistics zawierający dane o wieku pracowników
     */
    public AgeStatistics getAgeStatistics() {
        if (employees.isEmpty()) {
            return new AgeStatistics(0, 0, 0.0, new HashMap<>());
        }

        IntSummaryStatistics stats = employees.stream()
                .mapToInt(Employee::getAge)
                .summaryStatistics();

        // Grupowanie według przedziałów wiekowych
        Map<String, Long> ageRanges = employees.stream()
                .collect(Collectors.groupingBy(e -> {
                    int age = e.getAge();
                    if (age < 25) return "<25";
                    else if (age < 35) return "25-34";
                    else if (age < 45) return "35-44";
                    else if (age < 55) return "45-54";
                    else return "55+";
                }, Collectors.counting()));

        // Konwersja na Map<String, Integer>
        Map<String, Integer> rangesInt = ageRanges.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().intValue()));

        return new AgeStatistics(
                stats.getMin(),
                stats.getMax(),
                stats.getAverage(),
                rangesInt
        );
    }
    public List<Employee> filterByMinSalary(double minSalary) {
        return employees.stream()
                .filter(e -> e.getSalary() >= minSalary)
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Zwraca listę pracowników zarabiających w zakresie [min, max], posortowanych malejąco
     */
    public List<Employee> filterBySalaryRange(double min, double max) {
        return employees.stream()
                .filter(e -> e.getSalary() >= min && e.getSalary() <= max)
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Zwraca N najlepiej zarabiających pracowników
     */
    public List<Employee> getTopEarners(int count) {
        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .limit(count)
                .collect(Collectors.toList());
    }

    /**
     * Zwraca N najgorzej zarabiających pracowników
     */
    public List<Employee> getBottomEarners(int count) {
        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .limit(count)
                .collect(Collectors.toList());
    }

    /**
     * Zwraca pracowników powyżej podanego percentyla wynagrodzeń
     * percentile: 0.0 - 100.0
     */
    public List<Employee> filterByPercentile(double percentile) {
        if (employees.isEmpty()) return Collections.emptyList();

        List<Double> salaries = employees.stream()
                .map(Employee::getSalary)
                .sorted()
                .collect(Collectors.toList());

        int index = (int) Math.ceil(percentile / 100.0 * salaries.size()) - 1;
        double threshold = salaries.get(Math.max(0, index));

        return employees.stream()
                .filter(e -> e.getSalary() >= threshold)
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }

    public boolean hasEmployeesOnDelegation() {
        return employees.stream()
                .anyMatch(e -> e.getEmployeeCondition() == EmployeeCondition.DELEGATION);
    }

    /**
     * Zwraca true jeśli wszyscy pracownicy są obecni
     */
    public boolean allEmployeesPresent() {
        return employees.stream()
                .allMatch(e -> e.getEmployeeCondition() == EmployeeCondition.PRESENT);
    }

    /**
     * Zwraca true jeśli nikt nie jest chory
     */
    public boolean noEmployeesSick() {
        return employees.stream()
                .noneMatch(e -> e.getEmployeeCondition() == EmployeeCondition.SICK);
    }

    /**
     * Zwraca Map<EmployeeCondition, Long> z liczbą pracowników w każdym stanie
     */
    public Map<EmployeeCondition, Long> getConditionSummary() {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getEmployeeCondition, Collectors.counting()));
    }

    public Map<String, List<Employee>> groupBySalaryRange(double rangeSize) {
        return employees.stream()
                .collect(Collectors.groupingBy(e -> {
                    double lowerBound = Math.floor(e.getSalary() / rangeSize) * rangeSize;
                    double upperBound = lowerBound + rangeSize - 1;
                    return String.format("%.2f-%.2f", lowerBound, upperBound);
                }));
    }


    public Map<String, Double> getSalaryDistribution(double rangeSize) {
        Map<String, List<Employee>> ranges = groupBySalaryRange(rangeSize);
        int total = employees.size();
        Map<String, Double> distribution = new TreeMap<>();
        for (Map.Entry<String, List<Employee>> entry : ranges.entrySet()) {
            distribution.put(entry.getKey(), entry.getValue().size() * 100.0 / total);
        }
        return distribution;
    }

    public Map<Double, List<Employee>> groupBySalary() {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getSalary, TreeMap::new, Collectors.toList()));
    }



    void print() {
        System.out.println("Group Name: " + groupName);
        for (Employee e : employees) {
            e.print();
        }
    }
}
