public enum EmployeeStatus {
    ACTIVE("Работает"),
    ON_LEAVE("В отпуске"),
    DISMISSED("Уволен");

    private final String label;

    EmployeeStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}