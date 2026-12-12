public abstract class Employee {
    private final String id;
    private final String name;
    private EmployeeStatus status = EmployeeStatus.ACTIVE;

    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public static boolean isValidId(String id) {
        if (id == null) {
            return false;
        }

        return id.matches("EMP-[0-9]{4}");
    }

    public boolean changeStatus(EmployeeStatus next) {
        if (next == null || next == status) {
            return false;
        }

        switch (status) {
            case ACTIVE: {
                if (next == EmployeeStatus.ON_LEAVE || next == EmployeeStatus.DISMISSED) {
                    status = next;
                    return true;
                }
                return false;
            }
            case ON_LEAVE: {
                if (next == EmployeeStatus.ACTIVE || next == EmployeeStatus.DISMISSED) {
                    status = next;
                    return true;
                }
                return false;
            }
            case DISMISSED: {
                return false;
            }
        }

        return false;
    }

    public abstract int calculateSalary();

    @Override
    public String toString() {
        return String.format(
            "%s,%n%s,%n%s",
            Color.field("Табельный номер", getId()),
            Color.field("Имя", getName()),
            Color.field("Статус", getStatus().getLabel())
        );
    }
}