class Emp {
    int empID;
    String name;
    double salary;

    public Emp(int empID, String name, double salary) {
        this.empID = empID;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return empID + " - " + name + " - " + salary;
    }

    @Override
    public int hashCode() {
        return Objects.hash(empID, name, salary);
    }
}
