package block5;

interface Complex {
    String toString();
}

class ComplexNumber implements Complex {
    private int real;
    private int image;

    public ComplexNumber(int real, int image) {
        this.real = real;
        this.image = image;
    }

    @Override
    public String toString() {
        return real + (image >= 0 ? " + " : " - ") + Math.abs(image) + "i";
    }
}

interface ComplexAbstractFactory {
    Complex createComplex();
    Complex createComplex(int real, int image);
}

class ConcreteFactory implements ComplexAbstractFactory {
    @Override
    public Complex createComplex() {
        return new ComplexNumber(0, 0); // Число по умолчанию
    }

    @Override
    public Complex createComplex(int real, int image) {
        return new ComplexNumber(real, image);
    }
}

public class lab24_1 {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();

        Complex c1 = factory.createComplex();
        Complex c2 = factory.createComplex(5, -3);

        System.out.println("Число 1 (по умолчанию): " + c1);
        System.out.println("Число 2 (заданное): " + c2);
    }
}
