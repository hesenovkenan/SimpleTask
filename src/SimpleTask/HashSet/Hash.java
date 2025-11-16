package SimpleTask.HashSet;
import java.util.HashSet;

public class Hash {
    public static void main(String[] args) {


        HashSet<String> phoneNumbers = new HashSet<>();


        phoneNumbers.add("0501112233");
        phoneNumbers.add("0512345678");
        phoneNumbers.add("0501112233");
        phoneNumbers.add("0709998877");
        phoneNumbers.add("0512345678");


        System.out.println("Təkrarsız telefon nömrələri: " + phoneNumbers);

        String searchNumber = "0512345678";
        if (phoneNumbers.contains(searchNumber)) {
            System.out.println(searchNumber + " siyahıda VAR.");
        } else {
            System.out.println(searchNumber + " siyahıda YOXDUR.");
        }
        String removeNumber = "0709998877";
        if (phoneNumbers.remove(removeNumber)) {
            System.out.println(removeNumber + " silindi.");
        } else {
            System.out.println(removeNumber + " tapılmadı, silmək mümkün olmadı.");
        }

        System.out.println("Silindikdən sonra nömrələr: " + phoneNumbers);
    }
}


