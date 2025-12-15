public class Person {

    protected final String name;
    protected final String surname;
    private final boolean hasAge;
    private Integer age;
    private String address;

    public Person(String name, String surname) {

        this.name = name;
        this.surname = surname;
        this.hasAge = false;
    }

    public Person(String name, String surname, int age) {

        this.name = name;
        this.surname = surname;
        this.age = age;
        this.hasAge = true;
    }

    public boolean hasAge() {
        return hasAge;
    }

    public boolean hasAddress() {
        return address != null;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public Integer getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void happyBirthday() {
        if (hasAge) {
            age++;
        }
    }

    public PersonBuilder newChildBuilder() {

        PersonBuilder childBuilder = new PersonBuilder();

        childBuilder.setSurname(this.surname);

        childBuilder.setAddress(this.address);

        if (this.hasAge) {
            childBuilder.setAge(0);
        }
        return childBuilder;
    }

    static class PersonBuilder {

        private String name;
        private String surname;
        private Integer age;
        private String address;

        public PersonBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public PersonBuilder setSurname(String surname) {
            this.surname = surname;
            return this;
        }

        public PersonBuilder setAge(int age) {
            if (age < 0) {
                throw new IllegalArgumentException("Возраст не может быть отрицательным");
            }
            this.age = age;
            return this;

        }

        public PersonBuilder setAddress(String address) {
            this.address = address;
            return this;
        }

        public Person build() {
            if (name == null || surname == null) {
                throw new IllegalStateException("Не указано имя или фамилия");
            }

            Person person;
            if (age != null) {
                person = new Person(name, surname, age);
                person.address = address;

            } else {
                person = new Person(name, surname);
                person.setAddress(address);
            }
            return person;
        }
    }
}
