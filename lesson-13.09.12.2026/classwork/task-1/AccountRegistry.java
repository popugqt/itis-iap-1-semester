public class AccountRegistry {
    private Account[] accounts;
    private int count;

    public AccountRegistry() {
        this.accounts = new Account[20];
        this.count = 0;
    }

    public boolean register(String login, String code, boolean premium) {
        if (!Account.isValidLogin(login)) {
            return false;
        }

        if (!Account.isValidCode(code)) {
            return false;
        }

        if (count >= accounts.length) {
            return false;
        }

        if (findByLogin(login) != null) {
            return false;
        }

        if (premium) {
            accounts[count++] = new PremiumAccount(login, code);
        } else {
            accounts[count++] = new FreeAccount(login, code);
        }

        return true;
    }

    public Account findByLogin(String login) {
        if (login == null) return null;

        for (int i=0; i<count; i++) {
            if (accounts[i].getLogin().equals(login)) {
                return accounts[i];
            }
        }

        return null;
    }

    public int calculateMonthlyRevenue() {
        int sum = 0;

        for (int i=0; i<count; i++) {
            if (accounts[i].getStatus() == AccountStatus.ACTIVE) {
                sum += accounts[i].getMonthlyPrice();
            }
        }

        return sum;
    }

    public int getCount() {
        return count;
    }

    public Account getAccount(int index) {
        if (index < 0 || index >= count) {
            return null;
        }

        return accounts[index];
    }
}