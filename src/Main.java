import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static boolean askExit(Scanner input, String action){
        System.out.println("Did you finish " + action + "? (y/n)");
        String answer = input.nextLine().trim().toLowerCase();
        if (answer.equals("y")){
            System.out.println("Bye");
            return true;
        } else if (answer.equals("n")) {
            return false;
        } else {
            System.out.println("Okay");
            return false;
        }
    }

    public static void main(String[] args) {
        Diary new_record = new Diary();
        Scanner input = new Scanner(System.in);
        String actionType;

        while (true){
            String answer;
            System.out.println("Choose option: \n"
                    + "1 - Add new diary file\n"
                    + "2 - Read existing file\n"
                    + "3 - Edit existing file\n"
                    + "4 - Delete existing file\n"
                    + "5 - Exit\n");

            answer = input.nextLine();

                switch(answer){
                    case "1" -> {
                        actionType = "adding";

                        System.out.println("Enter name of the file: ");
                        String name = input.nextLine() + ".txt";

                        System.out.println("Enter your record: ");
                        String text = input.nextLine();

                        new_record.addRecord(name, text);

                        if(askExit(input, actionType)){
                            return;
                        }
                    }
                    case "2" -> {
                        actionType = "reading";
                        List<Path> files = new_record.listFiles();

                        if (!files.isEmpty()) {
                            System.out.println("Enter the number:");
                            String inputStr = input.nextLine();
                            try {
                                int index = Integer.parseInt(inputStr) - 1;
                                if (index >= 0 && index < files.size()) {
                                    new_record.readRecord(files.get(index).toString());
                                } else {
                                    System.out.println("Error: No such record number!");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Error: Please enter a number.");
                            }
                        }
                        if (askExit(input, actionType)) return;
                    }

                    case "3" -> {
                        actionType = "editing";
                        List<Path> files = new_record.listFiles();

                        if (!files.isEmpty()) {
                            System.out.println("Enter the number of record to edit:");
                            String inputStr = input.nextLine();

                            try {
                                int index = Integer.parseInt(inputStr) - 1;
                                if (index >= 0 && index < files.size()) {
                                    Path selectedPath = files.get(index);

                                    System.out.println("Record: ");
                                    new_record.readRecord(files.get(index).toString());

                                    System.out.println("Enter new record text: ");
                                    String x = input.nextLine();

                                    new_record.editRecord(selectedPath.toString(), x);
                                } else {
                                    System.out.println("Error: No such record number!");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Error: Please enter a number.");
                            }
                        }
                        if (askExit(input, actionType)) return;
                    }

                    case "4" ->{
                        actionType = "removing";
                        System.out.println("Enter path to the file directory: \n");

                        List<Path> files = new_record.listFiles();

                        if(!files.isEmpty()){
                            System.out.println("Enter the number");
                            String inputStr = input.nextLine();

                            try {
                                int choice = Integer.parseInt(inputStr);
                                int index = choice - 1;

                                if(index >= 0 && index < files.size()){
                                    Path selectedPath = files.get(index);
                                    new_record.deleteRecord(selectedPath.toString());
                                } else {
                                    System.out.println("Error: No such record number!");
                                }
                            } catch (NumberFormatException e){
                                System.out.println("Error: Please enter a number, not text.");
                            }
                        }


                        if (askExit(input, actionType)){
                            return;
                        }
                    }

                    case "5" ->{
                        System.out.println("Bye!");
                        return;
                    }
                }
            }
        }
    }
