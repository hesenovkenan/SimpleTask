package SimpleTask.LinkedList;

import java.util.LinkedList;

public class Link {

    public static void main(String[] args) {


        LinkedList<String> tasks = new LinkedList<>();

        tasks.add("Login");
        tasks.add("Upload file");
        tasks.add("Logout");

        tasks.addFirst("Start system");

        tasks.add(2, "Verify user");

        tasks.removeFirst();

        tasks.removeLast();

        System.out.println("Final task list:");
        for (String task : tasks) {
            System.out.println(task);
        }
    }
}



