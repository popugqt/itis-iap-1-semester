public class HourlyEmployee extends Employee {
    private final int rate;
    private int hours = 0;
    private final static int MAX_HOURS = 160;

    public HourlyEmployee(String id, String name, int rate) {
        super(id, name);
        this.rate = rate;
    }

    public int getHours() {
        return hours;
    }

    public boolean addHours(int amount) {
        if (getStatus() != EmployeeStatus.ACTIVE) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (hours + amount > MAX_HOURS) {
            return false;
        }

        hours += amount;
        return true;
    }

    @Override
    public int calculateSalary() {
        if (getStatus() != EmployeeStatus.ACTIVE) {
            return 0;
        }

        return rate * hours;
    }

    @Override
    public String toString() {
        return String.format(
            "%s,%n%s,%n%s,%n%s",
            super.toString(),
            Color.field("Ставка", rate),
            Color.field("Часы", getHours()),
            Color.field("Выплата", calculateSalary())
        );
    }
}