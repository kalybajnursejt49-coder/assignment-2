public abstract class Person implements Payable, Comparable<Person> {
    protected static int nextId = 1;
    protected int id;
    protected String name;
    protected String surname;

    public Person() {
        this.id = nextId++;
        this.name = "NoName";
        this.surname = "NoSurname";
    }

    public Person(String name, String surname) {
        this.id = nextId++;
        this.name = name;
        this.surname = surname;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPosition() {
        return "Student";
    }

    @Override
    public int compareTo(Person other) {
        double a = this.getPaymentAmount();
        double b = other.getPaymentAmount();
        if (a > b) return 1;
        if (a < b) return -1;
        return 0;
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }
}
