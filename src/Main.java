import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    System.out.print("Введіть x (-1 < x < 1): ");
    double x = input.nextDouble();

    double eps = 0.00001;
    double sum = 0;
    double term;
    int k = 0;
    int count = 0;

    do {
      term = 2 * Math.pow(x, 2 * k + 1) / (2 * k + 1);
      sum = sum + term;
      count++;
      k++;
    } while (Math.abs(term) >= eps);

    double exact = Math.log((1 + x) / (1 - x));

    System.out.println("Сума ряду: " + sum);
    System.out.println("Значення через Math.log: " + exact);
    System.out.println("Кількість доданків: " + count);
    System.out.println("Похибка: " + Math.abs(sum - exact));

    input.close();
  }
}
