import java.util.Arrays;

public class Main {
    /*1. Создайте метод printThreeWords(),
     который при вызове должен отпечатать в столбец три слова:
     Orange, Banana, Apple*/
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }
    /*2. Создайте метод checkSumSign(), в теле которого объявите две int переменные a и b,
    и инициализируйте их любыми значениями, которыми захотите.
     Далее метод должен просуммировать эти переменные, и если их сумма больше или равна 0,
      то вывести в консоль сообщение “Сумма положительная”,
      в противном случае - “Сумма отрицательная”;*/
    public static void checkSumSign() {
        int a = 2;
        int b = -5;
        int c = a + b;

        if (c >= 0) {
            System.out.println("Сумма положительная и равна " +c);
        }else {
            System.out.println("Сумма отрицательная и равна " +c);
        }
    }
    /*3. Cоздайте метод printColor() в теле которого задайте int переменную value и
    инициализируйте ее любым значением. Если value меньше 0 (0 включительно),
    то в консоль метод должен вывести сообщение “Красный”,
    если лежит в пределах от 0 (0 исключительно) до 100 (100 включительно),
    то “Желтый”, если больше 100 (100 исключительно) - “Зеленый”;*/
    public static void printColor(){
        int value = 7;
        if (value <= 0) {
            System.out.println("Красный");
        }
        else if  (value > 0 && value <= 100){
            System.out.println("Желтый");
        }
        else if (value > 100) {
            System.out.println("Зеленый");
        }

    }
    /*4.Создайте метод compareNumbers(), в теле которого объявите две int переменные a и b,
     и инициализируйте их любыми значениями, которыми захотите. Если a больше или равно b,
      то необходимо вывести в консоль сообщение “a >= b”, в противном случае “a < b”;*/
    public static void compareNumbers() {
        int a=9;
        int b=7;
        if (a >= b){
            System.out.println("Число a = " + a + " и оно больше либо равно числу b =" + b);
        }
        else {
            System.out.println("Число a = " + a + " и оно меньше числа b = " + b);
        }
    }

    /*5. Напишите метод, принимающий на вход два целых числа и проверяющий,
    что их сумма лежит в пределах от 10 до 20 (включительно),
    если да – вернуть true, в противном случае – false.*/

    public static boolean checkSum(int a , int b) {
        int sum = a + b;
        if (sum >= 10 && sum <=20){
            return true;
        }
        else
            return false;
    }

    /*6. Напишите метод, которому в качестве параметра передается целое число,
    метод должен напечатать в консоль, положительное ли число передали или отрицательное.
     Замечание: ноль считаем положительным числом.*/

    public static void positiveNegativeNumber (int a) {
        if (a >= 0){
            System.out.println("Число положительное = " +a);
        }
        else {
            System.out.println("Число отрицательное = " +a);
        }
    }

    /*7. Напишите метод, которому в качестве параметра передается целое число.
    Метод должен вернуть true, если число отрицательное, и вернуть false если положительное.
    Замечание: ноль считаем положительным числом.*/

    public static boolean checkNumber(int a) {
        if (a < 0){
            return true;
        }
        else {
            return false;
        }
    }

    /*8. Напишите метод, которому в качестве аргументов передается строка и число,
     метод должен отпечатать в консоль указанную строку, указанное количество раз;*/
    public static void printString(String text, int a) {
        for (int i = 0; i < a; i++) {
            System.out.println(text);
        }
    }
    /*9. Напишите метод, который определяет, является ли год високосным,
    и возвращает boolean (високосный - true, не високосный - false).
     Каждый 4-й год является високосным, кроме каждого 100-го,
     при этом каждый 400-й – високосный.*/

    public static boolean yearsCheck(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0){
            return true;
        } else{
            return false;
        }
    }

    /*14. Написать метод, принимающий на вход два аргумента:
    len и initialValue, и возвращающий одномерный массив типа int длиной len,
     каждая ячейка которого равна initialValue.*/

    public static int[] createArray (int len , int initialValue) {
        int[] array = new int[len];
        for (int i = 0; i < len; i++) {
            array[i] = initialValue;
        }
        return array;
    }





    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        System.out.println(checkSum(15 , 6));
        positiveNegativeNumber(-5);
        System.out.println(checkNumber(0));
        printString("проверяем текст выеден ",4);
        System.out.println(yearsCheck(2000));

            /*10. Задать целочисленный массив, состоящий из элементов 0 и 1.
    Например: [ 1, 1, 0, 0, 1, 0, 1, 1, 0, 0 ].
    С помощью цикла и условия заменить 0 на 1, 1 на 0;*/

        int[] numbers = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < numbers.length; i++) {
            System.out.print( numbers[i] + " ");
        }
        System.out.println("\n");
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 0) {
                numbers[i] = 1;
            } else {
                numbers[i] = 0;
            }
        }
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");

        }

        System.out.println("\n");
            /*11. Задать пустой целочисленный массив длиной 100.
            С помощью цикла заполнить его значениями 1 2 3 4 5 6 7 8 ... 100;*/
        int[] array = new int[100];
        for (int i = 0; i < 100; i++) {
            array[i] = i + 1;
        }

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");

        }
        System.out.println("\n");
            /*12. Задать массив [ 1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1 ] пройти по нему циклом,
             и числа меньшие 6 умножить на 2;*/

        int[] numb = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < numb.length; i++) {
            System.out.print( numb[i] + " ");
        }
        System.out.println("\n");
        for (int i = 0; i < numb.length; i++) {
            if (numb[i] <= 6) {
                numb[i] = numb[i] * 2;
            }
        }
        for (int i = 0; i < numb.length; i++) {
            System.out.print(numb[i] + " ");

        }

        System.out.println("\n");


        System.out.println(Arrays.toString(createArray(4, 7)));



    }
}