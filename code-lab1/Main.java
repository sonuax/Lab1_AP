import java.math.BigInteger;

// оголошуємо клас для представлення одного числа Люка
// private — інкапсуляція (змінні доступні лише всередині класу)
class ChysloLuka {
    //nomer — номер у послідовності
    private final int nomer;
    //znachennya — саме значення числа Люка
    private final BigInteger znachennya;
    // final - значення змінних не можна змінити після присвоєння

    // конструктор, який викликається при створенні об'єкта
    public ChysloLuka(int nomer, BigInteger znachennya) {
        this.nomer = nomer;
        this.znachennya = znachennya;
    }

    // метод виводить інформацію про число Люка
    public void pokazaty() {
        System.out.println("Число Люка #" + nomer + " = " + znachennya);
    }
}

public class Main {

    // метод для обчислення числа Люка
    public static BigInteger luka(int n) {
        if (n == 1) return BigInteger.valueOf(2);
        if (n == 2) return BigInteger.valueOf(1);

        BigInteger a = BigInteger.valueOf(2);
        BigInteger b = BigInteger.valueOf(1);

        for (int i = 3; i <= n; i++) {
            BigInteger c = a.add(b); // замість a + b
            a = b;
            b = c;
        }
        return b;
    }

    // приймає масив рядків, який містить аргументи командного рядка; момент запуску програми
    public static void main(String[] args) {
        int N;  // кількість перших чисел Люка
        if (args.length > 0) {
            N = Integer.parseInt(args[0]);
        } else {

            System.out.println("Введіть кількість перших чисел Люка (N) в командному рядку.");
            return;
        }

        if (N <= 0) {
            System.out.println("N має бути більше 0!");
            return;
        }

        // створюємо масив об’єктів
        ChysloLuka[] masiv = new ChysloLuka[N];
        BigInteger suma = BigInteger.ZERO;

        for (int i = 1; i <= N; i++) {
            BigInteger zn = luka(i);
            masiv[i - 1] = new ChysloLuka(i, zn);   // створюємо новий об'єкт класу ChysloLuka
            suma = suma.add(zn); // замість suma += zn
        }

        // виводимо всі числа
        System.out.println("\nПерші " + N + " чисел/числа Люка:");
        for (ChysloLuka chyslo : masiv) {
            chyslo.pokazaty();
        }

        System.out.println("\nСума перших " + N + " чисел Люка = " + suma);

        // проста перевірка формули S(N)=L(N+2)-1
        BigInteger perevirka = luka(N + 2).subtract(BigInteger.ONE);

        System.out.println("Перевірка за формулою: " + perevirka);

        if (suma.equals(perevirka)) {
            System.out.println("Результат співпадає з формулою!");
        } else {
            System.out.println("Результат НЕ співпадає з формулою!");
        }
    }
}
