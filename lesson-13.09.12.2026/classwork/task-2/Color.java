public enum Color {
    RESET("\033[0m"),
    INPUT("\033[33m"),
    LABEL("\033[90m"),
    VALUE("\033[97m"),
    ACCENT("\033[36m"),
    SUCCESS("\033[32m"),
    ERROR("\033[31m"),
    TITLE("\033[1;35m");

    private final String code;

    Color(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return code;
    }

    public static String paint(Color color, Object value) {
        return color + String.valueOf(value) + RESET;
    }

    public static String field(String label, Object value) {
        return LABEL + label + RESET + " - " + VALUE + String.valueOf(value) + RESET;
    }
}