public class FullTimeEmployee extends Employee implements BonusEligible {
    private final int salary;
    private int bonus = 0;

    public FullTimeEmployee(String id, String name, int salary) {
        super(id, name);
        this.salary = salary;
    }

    public int getBonus() {
        return bonus;
    }

    @Override
    public boolean addBonus(int amount) {
        if (getStatus() != EmployeeStatus.ACTIVE) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        int maxBonus = salary * 20 / 100;
        if (bonus + amount > maxBonus) {
            return false;
        }

        bonus += amount;
        return true;
    }

    @Override
    public int calculateSalary() {
        if (getStatus() != EmployeeStatus.ACTIVE) {
            return 0;
        }

        return salary + bonus;
    }

    @Override
    public String toString() {
        return String.format(
            "%s,%n%s,%n%s,%n%s",
            super.toString(),
            Color.field("Оклад", salary),
            Color.field("Премия", getBonus()),
            Color.field("Выплата", calculateSalary())
        );
    }
}