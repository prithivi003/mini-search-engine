import java.util.*;

public class SimpleSearchEngine {

    
    private static HashMap<String, ArrayList<Integer>> wordIndex = new HashMap<>();

    
    private static HashMap<Integer, String> documentStore = new HashMap<>();

    private static Scanner input = new Scanner(System.in);
    private static int documentCounter = 1;

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Mini Search Engine Menu ---");
            System.out.println("1. Add Document");
            System.out.println("2. Search Keyword");
            System.out.println("3. View All Documents");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addNewDocument();
                    break;
                case 2:
                    searchKeyword();
                    break;
                case 3:
                    displayDocuments();
                    break;
                case 4:
                    System.out.println("Exiting Search Engine...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    
    private static void addNewDocument() {
        System.out.print("Enter document text: ");
        String content = input.nextLine();

        documentStore.put(documentCounter, content);

        String[] words = content.toLowerCase().split("\\s+");

        for (String word : words) {
            wordIndex.putIfAbsent(word, new ArrayList<>());
            wordIndex.get(word).add(documentCounter);
        }

        System.out.println("Document added successfully with ID: " + documentCounter);
        documentCounter++;
    }

    
    private static void searchKeyword() {
        System.out.print("Enter keyword to search: ");
        String keyword = input.nextLine().toLowerCase();

        if (!wordIndex.containsKey(keyword)) {
            System.out.println("No documents found for this keyword.");
            return;
        }

        ArrayList<Integer> resultDocs = wordIndex.get(keyword);
        System.out.println("Keyword found in " + resultDocs.size() + " document(s):");

        for (int id : resultDocs) {
            System.out.println("Document ID: " + id + " | " + documentStore.get(id));
        }
    }

    
    private static void displayDocuments() {
        if (documentStore.isEmpty()) {
            System.out.println("No documents available.");
            return;
        }

        System.out.println("\n--- Stored Documents ---");
        for (Map.Entry<Integer, String> entry : documentStore.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | " + entry.getValue());
        }
    }
}
