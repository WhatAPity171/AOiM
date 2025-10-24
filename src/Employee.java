import java.util.Objects;

public class Employee implements  Comparable<Employee>{
    EmployeeCondition employeeCondition;
    String name;
    String surname;
    int birthYear;
    double salary;
    Employee(String name, String surname, int birthYear, double salary, EmployeeCondition employeeCondition) {
        this.name = name;
        this.surname = surname;
        this.birthYear = birthYear;
        this.salary = salary;
        this.employeeCondition = employeeCondition;
    }
    void print() {
        System.out.println("Name: " + this.name);
        System.out.println("Surname: " + this.surname);
        System.out.println("Birth Year: " + this.birthYear);
        System.out.println("Salary: " + this.salary);
        System.out.println("Condition: " + this.employeeCondition);
    }

    public String getName() {
        return name;
    }
    public int getAge() {
        return 2025 - birthYear;
    }
    public void setName(String name) {
        this.name = name;
    }

    String getSurname() {
        return surname;
    }
    void setSurname(String surname) {
        this.surname = surname;
    }
    int getBirthYear() {
        return birthYear;
    }
    void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }
    double getSalary() {
        return salary;
    }
    void setSalary(double salary) {
        this.salary = salary;
    }
    EmployeeCondition getEmployeeCondition() {
        return employeeCondition;
    }
    void setEmployeeCondition(EmployeeCondition employeeCondition) {
        this.employeeCondition = employeeCondition;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee e = (Employee) o;
        return Objects.equals(name, e.name) &&
                Objects.equals(surname, e.surname) &&
                Objects.equals(birthYear, e.birthYear) &&
                Objects.equals(salary, e.salary);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, surname, birthYear, salary);
    }
    @Override
    public int compareTo(Employee o) {
        if(this.salary < o.salary) {
            return -1;
        }
        else if(this.salary > o.salary) {
            return 1;
        }
        return 0;
    }
}
