public class Person {
    private String firstName;
    private String lastName;
    private Address address;

    public Person(String firstName, String lastName, Address address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = new Address(address); // defensive copy
    }

    // Copy constructor (optional but good)
    public Person(Person other) {
        this.firstName = other.firstName;
        this.lastName = other.lastName;
        this.address = new Address(other.address);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + ", " + address.toString();
    }
}
