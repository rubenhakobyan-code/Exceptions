import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        //reciprocal();
        //arraySum();
        //divide();
        //fileTask();
        //squareRoot();

        /*try {
            int x = scanner.nextInt();
            test(x);
        } catch (RuntimeException ex) {
            System.out.println(ex.getMessage());
        }*/

        //age_user();

        //checkEmail();

        //quotient();

        //countWords();

        //stringOperations();
    }

    static void age_user(){

        try {
            int x = scanner.nextInt();
            if( x <= 0 || x > 120){
                throw new IllegalArgumentException(" 0 ic minchev 120 tiv mutqagri");
            }

            System.out.println(x);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
    static void test(int x) {
        if (x == 1) {
            throw new FirstException("araji exception");
        } else if (x == 2) {
            throw new SecondException("erkrord exception");
        } else if (x == 3) {
            throw new ThirdException("errord exception");
        }
        System.out.println("exception chka");
    }
    static void reciprocal() {
        try {
            int x = scanner.nextInt();
            if (x == 0) {
                throw new ArithmeticException("0es mutqagre");
            }
            double z = 1.0 / x;
            System.out.println(z);

        } catch (ArithmeticException ex) {
            System.out.println(ex.getMessage());
        } finally {
            scanner.nextLine();
        }
    }

    // 2. Сумма элементов массива
    static void arraySum() {
        try {
            int n = scanner.nextInt();
            if (n <= 0) {
                throw new IllegalArgumentException("chap@ petq e lini 0-ic mec");
            }
            double[] arr = new double[n];
            double sum = 0;

            for (int i = 0; i < n; i++) {
                if (!scanner.hasNextDouble()) {
                    throw new IllegalArgumentException("tiv chi");
                }
                arr[i] = scanner.nextDouble();
                sum += arr[i];
            }
            System.out.println(sum);

        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        } finally {
            scanner.nextLine();
        }
    }

    static void divide() {
        try {
            double a = scanner.nextDouble();
            double b = scanner.nextDouble();
            if (b == 0) {
                throw new ArithmeticException("0 i vra chen bajanum");
            }
            double result = a / b;
            System.out.println(result);

        } catch (ArithmeticException ex) {
            System.out.println(ex.getMessage());
        } finally {
            scanner.nextLine();
        }
    }
    static void fileTask() {
        try {
            String name = scanner.nextLine();
            File file = new File(name);

            if (!file.exists()) {
                file.createNewFile();
                System.out.println("file@ steghtsvec");
            }

            String text = scanner.nextLine();
            FileWriter writer = new FileWriter(file, true);
            writer.write(text + "\n");
            writer.close();

            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
            fileScanner.close();

        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    static void squareRoot() {
        try {
            int x = Integer.parseInt(scanner.nextLine());
            if (x < 0) {
                throw new IllegalArgumentException();
            }
            double result = Math.sqrt(x);
            System.out.println(result);

        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Good bye");
        }
    }

    static void checkEmail() {
        try {
            String email = scanner.nextLine();
            if (!email.matches("[\\w.-]+@[\\w-]+\\.[a-zA-Z]{2,}")) {
                throw new IllegalArgumentException("email@ sxal e");
            }
            System.out.println("email@ chisht e");

        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    static void quotient() {
        try {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            if (b == 0) {
                throw new ArithmeticException("0 i vra chen bajanum");
            }
            if (b < 0) {
                throw new IllegalArgumentException("erkrord tiv@ bacasakan e");
            }
            System.out.println(a / b);

        } catch (ArithmeticException ex) {
            System.out.println(ex.getMessage());
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        } finally {
            scanner.nextLine();
        }
    }

    static void countWords() {
        try {
            String name = scanner.nextLine();
            File file = new File(name);
            Scanner fileScanner = new Scanner(file);

            int count = 0;
            while (fileScanner.hasNext()) {
                fileScanner.next();
                count++;
            }
            fileScanner.close();
            System.out.println("barer: " + count);

        } catch (FileNotFoundException ex) {
            System.out.println("file@ chka kam chi bacvum");
        }
    }

    static void stringOperations() {
        try {
            String text = scanner.nextLine();
            if (text == null || text.trim().isEmpty()) {
                throw new IllegalArgumentException("string@ datark e");
            }

            System.out.println(text.toUpperCase());

            String reversed = new StringBuilder(text).reverse().toString();
            System.out.println(reversed);

            int vowels = 0;
            for (int i = 0; i < text.length(); i++) {
                char c = Character.toLowerCase(text.charAt(i));
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vowels++;
                }
            }
            System.out.println("dzaynavorner: " + vowels);

        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
}