public class PremiumAccount extends Account implements PromoApplicable {
    private boolean promoApplied = false;

    public PremiumAccount(String login, String code) {
        super(login, code);
    }

    @Override
    public int getDailyLimit() {
        return 10;
    }

    @Override
    public int getMonthlyPrice() {
        if (promoApplied) {
            return 480;
        }

        return 600;
    }

    @Override
    public boolean applyPromo(String promo) {
        if (promoApplied) return false;
        if (getStatus() != AccountStatus.ACTIVE) return false;
        if (promo == null) return false;

        if (!promo.matches("EDU-[0-9]{4}")) {
            return false;
        }

        promoApplied = true;
        return true;
    }
}