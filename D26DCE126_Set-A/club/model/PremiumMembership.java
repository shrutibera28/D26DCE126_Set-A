
package club.model;

public class PremiumMembership extends Membership
        implements Freezable {

    private int frozenDays = 0;

    public PremiumMembership(String name) {
        super(name);
    }

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500.0;
    }

    @Override
    public double totalFee() {

        double total = super.totalFee();

        if (months >= 6) {
            total = total - (total * 0.10);
        }

        return total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {

        int daysLeft = MAX_FREEZE_DAYS - frozenDays;

        if (days <= 0 || days > daysLeft) {
            throw new FreezeLimitException(
                "Freeze limit exceeded: only "
                + daysLeft + " day(s) left"
            );
        }

        frozenDays = frozenDays + days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
