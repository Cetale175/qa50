public class park {
    private String name;
    private String address;

    public park(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public static class Attraction {
        private String attractionName;
        private String workingHours;
        private double ticketPrice;

        public Attraction(String attractionName, String workingHours, double ticketPrice) {
            this.attractionName = attractionName;
            this.workingHours = workingHours;
            this.ticketPrice = ticketPrice;
        }

        public void printAttractionInfo() {
            System.out.println("Аттракцион: " + attractionName);
            System.out.println("Время работы: " + workingHours);
            System.out.println("Цена билета: " + ticketPrice + " руб.");
            System.out.println();
        }
    }

    public void printParkInfo() {
        System.out.println("=== Парк: " + name + " ===");
        System.out.println("Адрес: " + address);
        System.out.println();
    }
}
