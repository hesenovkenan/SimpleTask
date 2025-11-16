package SimpleTask.LinkedHashSet;

import java.util.LinkedHashSet;

public class LinkedHash {
    public static void main(String[] args) {

        LinkedHashSet<String> cities = new LinkedHashSet<>();


        cities.add("Bakı");
        cities.add("Gəncə");
        cities.add("Sumqayıt");
        cities.add("Şəki");
        cities.add("Bakı");


        System.out.println("Şəhərlər (əlavə olunma sırasında): " + cities);


        String removeCity = "Sumqayıt";
        if (cities.remove(removeCity)) {
            System.out.println(removeCity + " dəstdən silindi.");
        } else {
            System.out.println(removeCity + " tapılmadı, silmək mümkün olmadı.");
        }


        System.out.println("Yenilənmiş şəhər dəsti: " + cities);
    }
}

