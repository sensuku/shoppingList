import java.util.ArrayList;
import java.util.Scanner;

public class ShoppingList {
    public static void main(String[] args) {
        ArrayList<String> shoppingList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);


        while (true) {
            System.out.println("1. Add item\n2. Show list \n3. Remove item (by number) \n4. Search item \n0. Exit\n\n");
            String choice = scanner.nextLine();
            if ("1".equals(choice)) {
                System.out.println("What do u want to add?");
                String item = scanner.nextLine();
                addItem(shoppingList, item);
            } else if ("2".equals(choice)) {
                showList(shoppingList);
            } else if ("3".equals(choice)) {
                System.out.println("What do u want to remove?");
                int item = Integer.valueOf(scanner.nextLine());
                if (item > 0 && item <= shoppingList.size()) {
                    removeItem(shoppingList, item);
                } else {
                    System.out.println("Wrong number");
                }
            } else if ("4".equals(choice)) {
                System.out.println("What do u want to find?");
                String item = scanner.nextLine();
                searchItem(shoppingList, item);
            } else if ("0".equals(choice)) {
                break;
            } else {
                System.out.println("Wrong number");
            }
        }
    }

    public static void addItem(ArrayList<String> list, String itemAdd) {
        list.add(itemAdd);
        System.out.println("Added to list - " + itemAdd);
    }

    public static void showList(ArrayList<String> list) {
        System.out.println("Shopping list: ");
        for (int i = 1; i <= list.size(); i++) {
            System.out.println(i + ": " + list.get(i - 1));
        }
        System.out.println();
    }

    public static void removeItem(ArrayList<String> list, int itemRemove) {
        System.out.println("Done! Remove item - " + list.get(itemRemove - 1));
        list.remove(itemRemove - 1);
    }

    public static void searchItem(ArrayList<String> list, String itemNeed) {
        for (int i = 1; i <= list.size(); i++) {
            if (itemNeed.equals(list.get(i - 1))) {
                System.out.println("Item found - " + itemNeed + "\n its index - " + (i));
                return;
            }
        }
        System.out.println("Not found item");
    }
}