public class Bowl {
    private int foodAmount;

    public Bowl(int initialFood) {
        if (initialFood >= 0) {
            this.foodAmount = initialFood;
        } else {
            this.foodAmount = 0;
        }
    }

    public boolean takeFood(int amount) {
        if (amount <= foodAmount && amount >= 0) {
            foodAmount -= amount;
            return true;
        }
        return false;
    }

    public void addFood(int amount) {
        if (amount > 0) {
            foodAmount += amount;
            System.out.println("В миску добавлено " + amount + " еды. Теперь в миске: " + foodAmount);
        } else {
            System.out.println("Нельзя добавить отрицательное количество еды.");
        }
    }

    public int getFoodAmount() {
        return foodAmount;
    }
}
