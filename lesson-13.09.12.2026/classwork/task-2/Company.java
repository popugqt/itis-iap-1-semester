public class Company {
    private Employee[] employees = new Employee[20];
    private int count = 0;

    public Company() {
    }

    public boolean hire(String id, String name, int pay, boolean fullTime) {
        if (name == null || !Employee.isValidId(id)) return false;

        name = name.trim();
        if (name.isEmpty()) return false;

        if (count >= employees.length) {
            return false;
        }

        if (findById(id) != null) {
            return false;
        }

        if (fullTime) {
            if (pay < 1 || pay > 1000000) return false;
            employees[count++] = new FullTimeEmployee(id, name, pay);
        } else {
            if (pay < 1 || pay > 10000) return false;
            employees[count++] = new HourlyEmployee(id, name, pay);
        }

        return true;
    }

    public Employee findById(String id) {
        if (id == null) return null;

        for (int i=0; i<count; i++) {
            if (employees[i].getId().equals(id)) {
                return employees[i];
            }
        }

        return null;
    }

    public int calculatePayroll() {
        int sum = 0;

        for (int i=0; i<count; i++) {
            sum += employees[i].calculateSalary();
        }

        return sum;
    }

    public Employee findHighestPaid() {
        Employee best = null;

        for (int i=0; i<count; i++) {
            if (employees[i].getStatus() != EmployeeStatus.ACTIVE) {
                continue;
            }

            if (best == null || employees[i].calculateSalary() > best.calculateSalary()) {
                best = employees[i];
            }
        }

        return best;
    }

    public int getCount() {
        return count;
    }

    public Employee getEmployee(int index) {
        if (index < 0 || index >= count) return null;
        return employees[index];
    }
}