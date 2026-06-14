public class Cat extends Animal {
    private boolean full = false;
    private static int catCount = 0;

    public Cat(String name) {
        super(name, 200, 0);
        catCount++;
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl.takeFood(amount)) {
            full = true;
            System.out.println(name + " покушал " + amount + " еды и сыт.");
        } else {
            System.out.println(name + " не смог покушать — недостаточно еды в миске.");
        }
    }

    public boolean isFull() {
        return full;
    }

    public static int getCatCount() {
        return catCount;
    }

    @Override
    public boolean getName() {
        return false;
    }
}
