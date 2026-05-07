import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static HashMap<String, String> map = new HashMap<>();
    public static void main(String[] args) {

        
        Scanner scanner = new Scanner(System.in);
        int choose = 0;
        while (choose != 5){
            System.out.println("=======Menu=======");
            System.out.println("1. Add contact");
            System.out.println("2. Search contact");
            System.out.println("3. Show all contacts");
            System.out.println("4. Remove contact");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            choose = scanner.nextInt();
            switch (choose){
                case 1-> addContact(scanner);
                case 2-> searchContact(scanner);
                case 3-> showAll();
                case 4-> removeContact(scanner);
                case 5 -> {
                    System.out.println("Good Bye!");
                    break;
                }
                default -> System.out.println("Invalid input!");
            }
        }

        
        
        
        
        
        scanner.close();
    }

    public static void addContact(Scanner scanner){
        String name;

        String phoneNumber;
        System.out.print("Enter a name: ");
        name = scanner.next();
        if (map.containsKey(name)) {
            System.out.println("The name is already exist!");
            return;
        }
        System.out.print("Enter the phone number: ");
        phoneNumber = scanner.next();

        map.put(name,phoneNumber);
        System.out.println("The new contact added.");
        System.out.println("the number of contact: "+map.size());


        
    }
    public static void searchContact(Scanner scanner){
        String name;
        System.out.print(" Enter the name: ");
        name = scanner.next();
        if (map.containsKey(name)){
            System.out.println(name+"'s phone number is: "+map.get(name));
        }
        else {
            System.out.println("Name does not exist!");
        }



    }
    public static void showAll(){
        for (String key : map.keySet()){
            System.out.println("Name: "+key+" | phone: "+map.get(key));
        }
    }
    public static void removeContact(Scanner scanner){
        String name;
        System.out.print("Enter the name you want to remove: ");
        name = scanner.next();
        if (map.containsKey(name)){
            map.remove(name);
            System.out.println(name +" is removed");
        }
        else {
            System.out.println("The name is not in your contact list!");
        }


    }
}

