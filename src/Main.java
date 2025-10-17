public class Main {
    public static void main(String[] args) {
        //Task 1
        System.out.println("Practice 1");
        System.out.println();
        String firstName = "Dmitrii";
        String middleName = "Alexeivich";
        String lastName = "Sinchinov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф.И.О. сотрудника - " + fullName);
        System.out.println();
        //Task 2
        System.out.println("Practice 2");
        System.out.println();
        System.out.println("Данные Ф.И.О. сотрудника для заполнения отчета — " + fullName.toUpperCase());
        System.out.println();
        //Task 3
        System.out.println("Task 3");
        System.out.println();
        String fullNameTwo = "Иванов Семён Семёнович";
        String fullNameTwoNew = fullNameTwo.replace('ё', 'е');
        System.out.println(fullNameTwoNew);
    }
}