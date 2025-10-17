public class Main {
    public static void main(String[] args) {
        //Задача 1
        System.out.println("Task 1");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = "Ivanov " + "Ivan" + " Ivanovich";
        System.out.println("Ф. И. О. сотрудника  — " + fullName);

        //Задача2
        System.out.println("Task 2");
        String upperCaseName = fullName.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + upperCaseName);

        //Задача3
        System.out.println("Task 3");
        String fullName3 = "Иванов Семён Семёнович";
        String result = fullName3.replace('ё', 'е');
        System.out.println("Данные Ф. И. О. сотрудника — " + result);
    }
}