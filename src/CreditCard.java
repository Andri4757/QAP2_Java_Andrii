public class CreditCard {
    private Person owner;
    private Money balance;
    private Money creditLimit;

    public CreditCard(Person owner, Money creditLimit) {
        this.owner = new Person(owner);            // defensive copy
        this.creditLimit = new Money(creditLimit); // defensive copy
        this.balance = new Money(0);               // $0.00
    }

    public String getPersonals() {
        return owner.toString();
    }

    public Money getBalance() {
        return new Money(balance); // return copy
    }

    public Money getCreditLimit() {
        return new Money(creditLimit); // return copy
    }

    public Money getAvailableCredit() {
        return new Money(creditLimit.subtract(balance));
    }

    public void charge(Money amount) {
        Money newBalance = balance.add(amount);
        if (newBalance.compareTo(creditLimit) <= 0) {
            balance = newBalance;
            System.out.println("Charge: " + amount);
        } else {
            System.out.println("Exceeds credit limit");
        }
    }

    public void payment(Money amount) {
        balance = balance.subtract(amount);
        System.out.println("Payment: " + amount);
    }
}
