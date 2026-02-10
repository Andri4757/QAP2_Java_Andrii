import java.util.Objects;

public class Money implements Comparable<Money> {
    private long totalCents;

    public Money() {
        this.totalCents = 0;
    }

    public Money(int dollars) {
        this.totalCents = dollars * 100L;
    }

    public Money(double amount) {
        this.totalCents = Math.round(amount * 100.0);
    }

    public Money(int dollars, int cents) {
        long sign = (dollars < 0 || cents < 0) ? -1 : 1;
        long absDollars = Math.abs((long) dollars);
        long absCents = Math.abs((long) cents);
        this.totalCents = sign * (absDollars * 100L + absCents);
    }

    // Copy constructor
    public Money(Money other) {
        this.totalCents = other.totalCents;
    }

    public int getDollars() {
        return (int) (totalCents / 100);
    }

    public int getCents() {
        long abs = Math.abs(totalCents);
        return (int) (abs % 100);
    }

    public long getTotalCents() {
        return totalCents;
    }

    public Money add(Money other) {
        Money result = new Money();
        result.totalCents = this.totalCents + other.totalCents;
        return result;
    }

    public Money subtract(Money other) {
        Money result = new Money();
        result.totalCents = this.totalCents - other.totalCents;
        return result;
    }

    @Override
    public int compareTo(Money other) {
        return Long.compare(this.totalCents, other.totalCents);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Money))
            return false;
        Money other = (Money) o;
        return this.totalCents == other.totalCents;
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalCents);
    }

    @Override
    public String toString() {
        long abs = Math.abs(totalCents);
        long dollars = abs / 100;
        long cents = abs % 100;
        String sign = totalCents < 0 ? "-" : "";
        return String.format("%s$%d.%02d", sign, dollars, cents);
    }
}
