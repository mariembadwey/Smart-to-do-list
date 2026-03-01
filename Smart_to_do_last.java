import java.util.*;

public class Smart_to_do_last {
    static String listName = "Step Towards the Summit";
    static ArrayList<Subject> subjects = new ArrayList<>();
    static Scanner input = new Scanner (System.in);
    public static void main (String[]args){
        while (true){
            printMenu();

            int choice = input.nextInt();
            input.nextLine();


            switch(choice){
                case 1 -> addSubject();
                case 2 ->viewSubjects();
                case 3 ->markCompleted();
                case 4 ->deleteSubject();
                case 5-> changeListName();
                case 6 ->{
                    System.out.println("\nGoodbye👋");
                    System.out.println("Future you is waiting… don’t disappoint her 💪");
                    return;
                }

                default -> System.out.println("\ninvalid choice! Try again.  \n");
            }
        }
    }
    static void printMenu() {
        System.out.println("\n=====================================");
        System.out.println("        📚 SMART TO-DO LIST 📚       ");
        System.out.println("=====================================");
        System.out.println(" 1️⃣  Add Subject");
        System.out.println(" 2️⃣  View Subjects");
        System.out.println(" 3️⃣  Mark as Completed");
        System.out.println(" 4️⃣  Delete Subject");
        System.out.println(" 5️⃣  Change List Name");
        System.out.println(" 6️⃣  Exit 👋");
        System.out.println("=====================================");
        System.out.print("👉 Enter your choice: ");
    }
    static void addSubject() {

        System.out.println("Name: ");
        String name = input.nextLine();

        System.out.println("num of Lectures: ");
        int lectures = input.nextInt();
        input.nextLine();

        System.out.println("Difficulty (Easy /Medium / Hard ): ");
        String difficulty = input.nextLine();

        System.out.println("Exam soon? (true/false): ");
        boolean exam = input.nextBoolean();

        int examDays = 0;

        if (exam) {
            System.out.println("How many days until exam?");
            examDays = input.nextInt();
        }
        input.nextLine();

        subjects.add(new Subject(name, lectures, difficulty, exam, examDays));

        System.out.println("Added successfully!");

        printLine();
    }
    static void viewSubjects() {

        Collections.sort(subjects, Comparator.comparingInt(s -> -s.priority));

        System.out.println("\n");


        System.out.println("\n            ╔══════════════════════════════════════╗");
        System.out.println("                  💎🌸"+ listName +"🌸💎      ");
        System.out.println("            ╚══════════════════════════════════════╝");

            System.out.println("+-------+---------------+----------+------------+-------+--------+\n" +
                    "| Index | Name          | Lectures | Difficulty | Exam  | Done   |\n" +
                    "+-------+---------------+----------+------------+-------+--------+");

            for (int i = 0; i < subjects.size(); i++) {
                Subject s = subjects.get(i);

                System.out.printf("| %-5d | %-13s | %-8d | %-10s | %-7s | %-4s |\n",
                        i,
                        s.name,
                        s.lectures,
                        s.difficulty,
                        //s.hasExam ? "Yes" : "No",
                        s.hasExam ? s.examDays + " days" : "   -",
                        s.Done ? "✔" : "✘");
            }

            System.out.println("+-------+---------------+----------+------------+-------+--------+");
            System.out.println("\n");

        }



    static void markCompleted() {
        System.out.print("Enter subject index: ");
        int index = input.nextInt();

        subjects.get(index).markAsCompleted();
        System.out.println("Marked as completed!");

        printLine();
    }

    static void deleteSubject() {
        System.out.print("Enter subject index: ");
        int index = input.nextInt();

        subjects.remove(index);
        System.out.println("Deleted!");

        printLine();
    }
    static void changeListName() {
        System.out.print("Enter new list name: ");
        String newName = input.nextLine();

        if (!newName.isBlank()) {
            listName = newName;
            System.out.println("List name updated to: " + listName + " 💎🌸");
        } else {
            System.out.println("No name entered. List name remains: " + listName);
        }
    }
    static void printLine() {
        System.out.println("========================================");
    }
}
