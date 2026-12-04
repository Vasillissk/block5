package block5;

interface Chair {
    void sitOn();
}

class VictorianChair implements Chair {
    private int age;

    public VictorianChair(int age) {
        this.age = age; }
    public int getAge() {
        return age; }

    @Override
    public void sitOn() {
        System.out.println("Сидим на викторианском стуле (возраст: " + age + " лет)");
    }
}

class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Магия! Стул парит в воздухе!");
    }

    @Override
    public void sitOn() {
        System.out.println("Сидим на магическом стуле");
    }
}

class FunctionalChair implements Chair {
    public int sum(int a, int b) {
        return a + b;
    }

    @Override
    public void sitOn() {
        System.out.println("Сидим на многофункциональном стуле");
    }
}

interface AbstractChairFactory {
    VictorianChair createVictorianChair(int age);
    MagicChair createMagicanChair();
    FunctionalChair createFunctionalChair();
}

class ChairFactory implements AbstractChairFactory {
    @Override
    public VictorianChair createVictorianChair(int age) {
        return new VictorianChair(age); }
    @Override
    public MagicChair createMagicanChair() {
        return new MagicChair(); }
    @Override
    public FunctionalChair createFunctionalChair() {
        return new FunctionalChair(); }
}

// 5. Клиент (как на UML)
class Client {
    private Chair chair;

    public void sit() {
        if (chair != null) {
            chair.sitOn();
        } else {
            System.out.println("Стула нет! Сначала вызовите setChair()");
        }
    }

    public void setChair(Chair chair) {
        this.chair = chair;
    }
}

// Тестирование
public class lab24_2 {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();

        client.setChair(factory.createVictorianChair(150));
        client.sit();

        MagicChair magic = factory.createMagicanChair();
        client.setChair(magic);
        client.sit();
        magic.doMagic();

        FunctionalChair functional = factory.createFunctionalChair();
        client.setChair(functional);
        client.sit();
        System.out.println("Сумма на стуле: 5 + 7 = " + functional.sum(5, 7));
    }
}
