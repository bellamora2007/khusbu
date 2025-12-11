public class DatatypesExample {

    public static void main(String[] args) {

        int age = 30;
        double salary = 500.65;
        boolean isActive = true;
        char grade = 'A';

        System.out.println("Primitive types:");
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Is Active: " + isActive);
        System.out.println("Grade: " + grade);

        String name = "Khusbu";
        int[] numbers = {1, 2, 3, 4, 5};

        MyClass myObject = new MyClass("Hello World");

        System.out.println("\nName: " + name);
        System.out.println("Numbers: ");

        for (int num : numbers) {
            System.out.print(num + " ");
        }

        System.out.println("\nMy message: " + myObject.getMessage());
    }
}

class MyClass {

    String message;

    public MyClass(String msg) {
        this.message = msg;
    }

    public String getMessage() {
        return message;
    }
}





