package SimpleTask.ArrayList;

import java.util.List;
import java.util.ArrayList;

public class Telebe {
    public static void main(String[] args) {

        List<String> students = new ArrayList<>();

        // 5 tələbə əlavə edilir
        students.add("Ali");
        students.add("Aysel");
        students.add("Kenan");
        students.add("Nigar");
        students.add("Lale");


        System.out.println("Tələbə siyahısı:");
        for (String s : students) {
            System.out.println(s);
        }


        students.remove(3);


        students.add("hesen");


        System.out.println("\nYenilənmiş siyahı:");
        for (String s : students) {
            System.out.println(s);
        }
    }
}

