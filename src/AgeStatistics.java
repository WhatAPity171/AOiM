import java.util.Map;

public class AgeStatistics {
    private int youngestAge;
    private int oldestAge;
    private double averageAge;
    private Map<String, Integer> ageGroups;

    public AgeStatistics(int youngestAge, int oldestAge, double averageAge, Map<String, Integer> ageGroups) {
        this.youngestAge = youngestAge;
        this.oldestAge = oldestAge;
        this.averageAge = averageAge;
        this.ageGroups = ageGroups;
    }

    public int getYoungestAge() {
        return youngestAge;
    }

    public int getOldestAge() {
        return oldestAge;
    }

    public double getAverageAge() {
        return averageAge;
    }

    public Map<String, Integer> getAgeGroups() {
        return ageGroups;
    }

    public void print() {
        System.out.printf("Najmłodszy: %d lat, Najstarszy: %d lat, Średnia: %.2f lat\n",
                youngestAge, oldestAge, averageAge);
        System.out.println("Rozkład wiekowy:");
        ageGroups.forEach((range, count) ->
                System.out.printf("  %s -> %d pracowników\n", range, count));
    }
}

