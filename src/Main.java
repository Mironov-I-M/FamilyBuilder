public class Main {
    public static void main(String[] args) {

        Person mom = new Person.PersonBuilder()
                .setName("Анна")
                .setSurname("Вольф")
                .setAge(31)
                .setAddress("Сидней")
                .build();
        Person son = mom.newChildBuilder()
                .setName("Антошка")
                .setAge(15)
                .build();
        System.out.println("Имя мамы: " + mom.getName());
        System.out.println("Имя сына: " + son.getName());
        System.out.println("Фамилия сына: " + son.getSurname());

        try {
            new Person.PersonBuilder().build();
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }

        try {
            new Person.PersonBuilder().setAge(-100).build();
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
}
