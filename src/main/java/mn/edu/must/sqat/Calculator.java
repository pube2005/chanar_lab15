package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** Хоёр тооны үржвэр. */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Бутархай хэсгийг тэг рүү тасалж бүхэл ногдворыг буцаана.
     *
     * @throws IllegalArgumentException хуваагч {@code b} тэг бол
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
