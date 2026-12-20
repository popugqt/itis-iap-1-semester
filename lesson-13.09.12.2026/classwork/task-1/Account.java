public abstract class Account {
    private final String login;
    private final String code;
    private AccountStatus status = AccountStatus.ACTIVE;
    private int failedAttempts = 0;
    private int usedLessons = 0;
    private final static int MAX_ATTEMPTS = 3;

    public Account(String login, String code) {
        this.login = login;
        this.code = code;
    }

    public String getLogin() {
        return login;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public int getUsedLessons() {
        return usedLessons;
    }

    public static boolean isValidLogin(String login) {
        if (login == null) return false;
        return login.matches("[a-zA-Z][0-9a-zA-Z]{3,7}");
    }

    public static boolean isValidCode(String code) {
        if (code == null) return false;
        return code.matches("[0-9]{4}");
    }

    public boolean authenticate(String input) {
        if (status == AccountStatus.BLOCKED) return false;

        if (input != null && input.equals(code)) {
            failedAttempts = 0;
            return true;
        }

        failedAttempts++;
        if (failedAttempts >= MAX_ATTEMPTS) {
            status = AccountStatus.BLOCKED;
        }

        return false;
    }

    public abstract int getDailyLimit();

    public abstract int getMonthlyPrice();

    public boolean useLesson(int count) {
        if (status != AccountStatus.ACTIVE) return false;
        if (count <= 0) return false;
        if (usedLessons + count > getDailyLimit()) return false;

        usedLessons += count;
        return true;
    }

    public boolean useLesson() {
        return useLesson(1);
    }

    @Override
    public String toString() {
        return String.format(
            "Логин - %s,%nСтатус - %s,%nНеудачных попыток - %d,%nИспользовано уроков - %d,%nЛимит в день - %d,%nЦена в месяц - %d",
            getLogin(),
            getStatus(),
            getFailedAttempts(),
            getUsedLessons(),
            getDailyLimit(),
            getMonthlyPrice()
        );
    }
}