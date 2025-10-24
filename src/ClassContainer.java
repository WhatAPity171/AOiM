import java.util.*;
import java.util.stream.Collectors;

public class ClassContainer {

    public enum StorageMode {
        HASH_MAP,
        LINKED_HASH_MAP,
        TREE_MAP
    }

    private Map<String, EmployeeGroup> groups;
    private StorageMode currentMode;

    // 🔹 Konstruktor domyślny – HashMap
    public ClassContainer() {
        this(StorageMode.HASH_MAP);
    }

    // 🔹 Konstruktor z wyborem trybu przechowywania
    public ClassContainer(StorageMode mode) {
        this.currentMode = mode;
        this.groups = createMapByMode(mode);
    }

    // 🏗️ Fabryczna metoda tworzenia odpowiedniej mapy
    private Map<String, EmployeeGroup> createMapByMode(StorageMode mode) {
        switch (mode) {
            case LINKED_HASH_MAP:
                return new LinkedHashMap<>();
            case TREE_MAP:
                return new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
            default:
                return new HashMap<>();
        }
    }

    // a) Dodaje nową grupę pracowniczą
    public void addClass(String groupName, double upperLimit) {
        if (groups.containsKey(groupName)) {
            System.out.println("Group with this name already exists!");
            return;
        }
        groups.put(groupName, new EmployeeGroup(groupName, (int) upperLimit));
    }

    // b) Usuwa grupę o podanej nazwie
    public void removeClass(String groupName) {
        if (!groups.containsKey(groupName)) {
            System.out.println("No group found with this name!");
            return;
        }
        groups.remove(groupName);
    }

    // c) Zwraca listę pustych grup
    public List<EmployeeGroup> findEmpty() {
        return groups.values().stream()
                .filter(g -> g.employees.isEmpty())
                .collect(Collectors.toList());
    }

    // d) Wypisuje nazwę grupy i jej procentowe zapełnienie
    public void summary() {
        System.out.println("ClassContainer summary:");
        for (EmployeeGroup group : groups.values()) {
            int currentSize = group.employees.size();
            double capacity = group.upperLimit;
            double fillPercent = (capacity == 0) ? 0.0 : (currentSize / capacity) * 100.0;
            System.out.printf("Group: %-15s | Fill: %.2f%% (%d/%d)\n",
                    group.groupName, fillPercent, currentSize, (int) capacity);
        }
    }

    // e) Zwraca konkretną grupę po nazwie
    public EmployeeGroup getGroup(String groupName) {
        return groups.get(groupName);
    }

    public Map<String, Integer> countEmployeesInGroups() {
        return groups.entrySet().stream()
                // filtrujemy tylko grupy z co najmniej jednym pracownikiem
                .filter(entry -> !entry.getValue().employees.isEmpty())
                // tworzymy Map<String, Integer> nazwa -> liczba pracowników
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().employees.size()
                ))
                // sortujemy malejąco po liczbie pracowników
                .entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder()))
                // zbieramy do LinkedHashMap, aby zachować kolejność sortowania
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }
    // 🔹 Zmiana trybu przechowywania (konwersja mapy)
    public void changeStorageMode(StorageMode newMode) {
        if (newMode == currentMode) {
            System.out.println("Already using mode: " + newMode);
            return;
        }

        System.out.println("Changing storage mode from " + currentMode + " to " + newMode + "...");

        Map<String, EmployeeGroup> newMap = createMapByMode(newMode);
        newMap.putAll(groups);

        this.groups = newMap;
        this.currentMode = newMode;
    }

    // 🔹 Zwraca bieżący tryb przechowywania
    public StorageMode getCurrentMode() {
        return currentMode;
    }

    // 🔹 Demonstracja różnic w kolejności przechowywania
    public void demonstrateOrderDifferences() {
        System.out.println("\n--- Demonstrating order differences ---");

        // Przygotowanie testowych grup
        ClassContainer hash = new ClassContainer(StorageMode.HASH_MAP);
        ClassContainer linked = new ClassContainer(StorageMode.LINKED_HASH_MAP);
        ClassContainer tree = new ClassContainer(StorageMode.TREE_MAP);

        List<String> sampleGroups = Arrays.asList("Zebra", "alpha", "Beta", "delta");
        for (String name : sampleGroups) {
            hash.addClass(name, 5);
            linked.addClass(name, 5);
            tree.addClass(name, 5);
        }

        System.out.println("HashMap order:");
        hash.groups.keySet().forEach(System.out::println);

        System.out.println("\nLinkedHashMap order:");
        linked.groups.keySet().forEach(System.out::println);

        System.out.println("\nTreeMap order:");
        tree.groups.keySet().forEach(System.out::println);
    }
}
