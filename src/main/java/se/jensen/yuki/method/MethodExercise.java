package se.jensen.yuki.method;

public class MethodExercise {
    public static void main(String[] args) {
        int a = 4;
        int b = 5;
/*
        printHelloWorld();
        printHello("Yuki");

        printGreeting();
        printPersonalGreeting("Yuki");
        printPersonalGreeting("Håkan");
        printPersonalGreeting("Hanna");
        printSum(a, b);
        printSum(65, 78);

        int sum = add(a, b);
        System.out.println("a + b = " + sum);
        System.out.println("a + b = " + add(a, b));

        int result = multiplyNumbers(6, 432);
        System.out.println("a" + " * " + "b = " +  result);
        System.out.println("a" + " * " + "b = " +  multiplyNumbers(a, b));

        String fullName = createFullName("Yuki", "Janse");
        System.out.println(fullName);
        System.out.println(createFullName("Håkan", "Gleissman"));
        System.out.println(createFullName("Anna", "Petterson"));

        int[] numbers = {56, 34, 78};
        System.out.println("det största mellan " + numbers[0] +  ", " +  numbers[1] +  ", " +  numbers[2] + " är " + max(numbers[0], numbers[1], numbers[2]));
        numbers = replaceNumbers(numbers);
        System.out.println("det största mellan " + numbers[0] +  ", " +  numbers[1] +  ", " +  numbers[2] + " är " + max(numbers[0], numbers[1], numbers[2]));

 */
        int year = 4;
        showIsleapYear(year);
        year = 2000;
        showIsleapYear(year);
        year = 100;
        showIsleapYear(year);

    }


    public static void printGreeting() {
        System.out.println("Hej, välkommen till Java!");
    }

    public static void printPersonalGreeting(String name) {
        System.out.println("Hej, " + name + "!");
    }

    public static void printHelloWorld() {
        System.out.println("Hello World!");
    }

    public static void printHello(String name) {
        System.out.println("Hello " + name + "!");

    }

    public static void printSum(int a, int b) {
        System.out.println(a + " + " + b + " = " + (a + b));
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int multiplyNumbers(int a, int b) {
        return a * b;
    }

    public static String createFullName(String firstName, String lastName) {
        return firstName + " " + lastName;
    }

    public static int max(int a, int b, int c) {
        int maxValue = Math.max(a, b);
        maxValue = Math.max(maxValue, c);
        return maxValue;
    }

    public static int[] replaceNumbers(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int)(Math.random() * 101);
        }
        return numbers;
    }

/*
    public static void showMaxValue(int[] numbers) {
        String str = "det största mellan ";
        for (int i = 0; i < numbers.length; i++) {
            str += (i < numbers.length - 1) ? numbers[i] + ", " : numbers[i];
        }
        str += " är "
        System.out.println("det största mellan " + numbers[0] +  ", " +  numbers[1] +  ", " +  numbers[2] + " är " + max(numbers[0], numbers[1], numbers[2]));
    }
*/
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0) && (year % 100 != 0 || year % 400 == 0);
    }

    public static void showIsleapYear(int year) {
        System.out.println(year  + (isLeapYear(year) ? " is a leap year." : " is not a leap year."));
    }
}
