import java.util.*;

public class Main {

    public static void main(String[] args) {

        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Селезнев", "8-965-369-17-89");
        phoneBook.add("Букин", "8-913-111-22-44");
        phoneBook.add("Голощапов", "8-900-715-27-17");
        phoneBook.add("Фриц", "8-936-122-85-52");

        System.out.println("Селезнев: " + phoneBook.get("Селезнев"));
        System.out.println("Букин: " + phoneBook.get("Букин"));
        System.out.println("Смирнов: " + phoneBook.get("Смирнов"));
    }
}

class PhoneBook {

    private Map<String, List<String>> phoneBook = new HashMap<>();

    public void add(String surname, String phoneNumber) {

        phoneBook.computeIfAbsent(
                surname,
                k -> new ArrayList<>()
        ).add(phoneNumber);
    }

    public List<String> get(String surname) {

        return phoneBook.getOrDefault(
                surname,
                Collections.emptyList()
        );
    }
}