public class Main {
    public static void main(String[] args) {
        System.out.println("Часть 1: Движение");
        Cat Calts = new Cat("Кальц");
        Cat Baron = new Cat("Барон");
        Dog Tyson = new Dog("Тайсон");
        Dog Ozzy = new Dog("Оззи");

        Calts.run(200);
        Calts.run(300);
        Calts.swim(10);

        Baron.run(150);
        Baron.run(250);
        Baron.swim(5);

        Tyson.run(500);
        Tyson.run(600);
        Tyson.swim(7);
        Tyson.swim(15);

        Ozzy.run(450);
        Ozzy.run(550);
        Ozzy.swim(10);
        Ozzy.swim(13);

        System.out.println("\n Статистика ");
        System.out.println("Создано животных: " + Animal.getAnimalCount());
        System.out.println("Создано котов: " + Cat.getCatCount());
        System.out.println("Создано собак: " + Dog.getDogCount());

        System.out.println("\n Часть 2: Миска и сытость котов ");

        Bowl bowl = new Bowl(20);
        Cat[] cats = {
                new Cat("Кальц"),
                new Cat("Маркиз"),
                new Cat("Барон"),
                new Cat("Нисса")
        };

        cats[0].eat(bowl, 10);

        System.out.println("\n Сытость котов ");
        for (Cat cat : cats) {
            System.out.println(cat.getName() + (cat.isFull() ? " — сыт" : " — голоден"));
        }

        System.out.println("\n=== Добавление еды ===");
        bowl.addFood(30);
        System.out.println("Еды в миске: " + bowl.getFoodAmount());

        cats[2].eat(bowl, 5);
        System.out.println(cats[2].getName() + (cats[2].isFull() ? " — сыт" : " — голоден"));
    }
}
