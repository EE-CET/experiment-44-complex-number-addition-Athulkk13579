import java.util.Scanner;

class Complex {
    int real;
    int imag;

    Complex(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }

    Complex add(Complex other) {
        return new Complex(this.real + other.real, this.imag + other.imag);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int r1 = scanner.nextInt();
        int i1 = scanner.nextInt();
        Complex c1 = new Complex(r1, i1);

        int r2 = scanner.nextInt();
        int i2 = scanner.nextInt();
        Complex c2 = new Complex(r2, i2);

        Complex sum = c1.add(c2);

        System.out.println(sum.real + " + " + sum.imag + "i");
        
        scanner.close();
    }
}
