public class CryptoWallet {
    private final String OWNER;
    private static final double BTC_PRICE = 5_000;
    private static final float COMMISSION = 1;
    private double usdBalance;
    private double btcBalance = 0;

    public CryptoWallet(String owner, double usdBalance) {
        OWNER = owner;
        this.usdBalance = Math.max(0, usdBalance);
    }

    public CryptoWallet(String owner) {
        this(owner, 0);
    }

    public String showBalance() {
        String borders = "=".repeat(15);
        
        return String.format(
            ".%s.%n%nOwner: %s%nUSD: %.2f%nBTC: %.6f%n%n.%s.",
            borders,
            OWNER,
            usdBalance,
            btcBalance,
            borders
        );
    }

    public boolean buyBtc(double amount) {
        double cost = amount * BTC_PRICE;
        cost *= 1+COMMISSION/100;
        
        if (amount <= 0 || cost > usdBalance) {
            return false;
        }

        usdBalance -= cost;
        btcBalance += amount;

        return true;
    }

    public boolean sellBtc(double amount) {
        double cost = amount * BTC_PRICE;
        cost *= 1-COMMISSION/100;
        
        if (amount <= 0 || amount > btcBalance) {
            return false;
        }

        usdBalance += cost;
        btcBalance -= amount;

        return true;
    }

    public boolean transferBtc(CryptoWallet receiver, double amount) {
        if (receiver == null || receiver == this || amount <= 0 || amount > btcBalance) {
            return false;
        }

        if (receiver.receiveBtc(this, amount)) {
            btcBalance -= amount;
            return true;
        }

        return false;
    }

    public boolean receiveBtc(CryptoWallet sender, double amount) {
        if (sender == null || amount <= 0) {
            return false;
        }

        btcBalance += amount;
        return true;
    }
    
    public static double getBtcPrice() {
        return BTC_PRICE;
    }

    public static double getCommission() {
        return COMMISSION;
    }
    
    public String getOwner() {
        return OWNER;
    }
    
    public double getUsdBalance() {
        return usdBalance;
    }
    
    public double getBtcBalance() {
        return btcBalance;
    }
}
