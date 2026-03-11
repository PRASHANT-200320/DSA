import java.util.*;

class KisanSoftware {
    static Scanner sc = new Scanner(System.in);

    // Function to display menu
    static void showMenu() {
        System.out.println("\n====== Kisan Software ======");
        System.out.println("1. Crop Disease Solution");
        System.out.println("2. Buy Agricultural Equipment");
        System.out.println("3. Track Product Prices");
        System.out.println("4. Find Farming Land");
        System.out.println("5. Weather Forecast");
        System.out.println("6. Best Fertilizers Suggestion");
        System.out.println("7. Smart Crop Rotation Plan");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }

    

    // Function to provide solutions for crop diseases
    static void cropDiseaseSolution() {
        Map<String, String> diseaseData = new HashMap<>();
        diseaseData.put("wheat", "Rust Disease - Use Propiconazole Fungicide");
        diseaseData.put("rice", "Blast Disease - Use Carbendazim Fungicide");

        System.out.println("\nEnter crop name to check for diseases: ");
        String crop = sc.nextLine().toLowerCase();

        if (diseaseData.containsKey(crop)) {
            System.out.println("Solution: " + diseaseData.get(crop));
        } else {
            System.out.println("No data available. Consult an expert.");
        }
        
    }

    // Function to handle agricultural equipment purchase
   static void buyEquipment() {
    System.out.println("\nAvailable Equipment:");
    System.out.println("1. Tractor\n2. Harvester\n3. Sprayer");
    System.out.print("Choose an option: ");
    int choice = sc.nextInt();
     sc.nextLine();
    switch (choice) {
        case 1: 
            System.out.println("You selected Tractor. Price: ₹5,00,000");
            break;  
        case 2: 
            System.out.println("You selected Harvester. Price: ₹7,00,000");
            break;  
        case 3: 
            System.out.println("You selected Sprayer. Price: ₹50,000");
            break;  
        default: 
            System.out.println("Invalid selection.");
            break; 
    }

}

    // Function to track product prices (Using Priority Queue)
    static void trackPrices() {
        PriorityQueue<Integer> priceQueue = new PriorityQueue<>();
        priceQueue.add(1500);
        priceQueue.add(1800);
        priceQueue.add(2000);

        System.out.println("\nCurrent product prices (Lowest to Highest):");
        while (!priceQueue.isEmpty()) {
            System.out.println("₹" + priceQueue.poll());
        }
         
    }

    // Function to find farming land (Using Stack)
    static void findLand() {
        Stack<String> landOptions = new Stack<>();
        landOptions.push("5 Acres - ₹10,00,000");
        landOptions.push("10 Acres - ₹18,00,000");
        landOptions.push("15 Acres - ₹25,00,000");

        System.out.println("\nAvailable Farming Land:");
        while (!landOptions.isEmpty()) {
            System.out.println(landOptions.pop());
        }
         
    }

    // Function to show weather forecast (Using Queue)
    static void weatherForecast() {
        Queue<String> weatherQueue = new LinkedList<>();
        weatherQueue.add("Monday: Sunny, 30°C");
        weatherQueue.add("Tuesday: Cloudy, 28°C");
        weatherQueue.add("Wednesday: Rainy, 25°C");
        weatherQueue.add("Thursday: Thunderstorm, 23°C");
        weatherQueue.add("Friday: Sunny, 31°C");

        System.out.println("\n7-Day Weather Forecast:");
        while (!weatherQueue.isEmpty()) {
            System.out.println(weatherQueue.poll());
        }
         
    }

    

    // Function to find best fertilizers (Using Graph - Adjacency List)
    static void bestFertilizers() {
        Map<String, List<String>> fertilizerMap = new HashMap<>();
        fertilizerMap.put("wheat", Arrays.asList("Urea", "DAP"));
        fertilizerMap.put("rice", Arrays.asList("NPK", "Potash"));
        fertilizerMap.put("maize", Arrays.asList("Zinc Sulphate", "Ammonium Nitrate"));

        System.out.println("\nEnter crop name to find best fertilizers: ");
        String crop = sc.nextLine().toLowerCase();

        if (fertilizerMap.containsKey(crop)) {
            System.out.println("Best Fertilizers for " + crop + ": " + fertilizerMap.get(crop));
        } else {
            System.out.println("No data available.");
        }
        
    }



    // Smart Crop Rotation Plan (Using Stack)
    static void cropRotationPlan() {
        Stack<String> rotationStack = new Stack<>();
        rotationStack.push("Wheat -> Rice -> Maize");
        rotationStack.push("Soybean -> Cotton -> Mustard");
        rotationStack.push("Barley -> Sugarcane -> Sunflower");

        System.out.println("\nBest Crop Rotation Plans:");
        while (!rotationStack.isEmpty()) {
            System.out.println(rotationStack.pop());
        }
         
    }

    // Main function to handle user input
    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = sc.nextInt();
            sc.nextLine();

           switch (choice) {
    case 1:
        cropDiseaseSolution();
        break;
    case 2:
        buyEquipment();
        break;
    case 3:
        trackPrices();
        break;
    case 4:
        findLand();
        break;
    case 5:
        weatherForecast();
        break;
    case 6:
        bestFertilizers();
        break;
    case 7:
        cropRotationPlan();
        break;
    case 8:
        System.out.println("Exiting... Thank you for using Kisan Software!");
        return;
    default:
        System.out.println("Invalid choice! Please try again.");
}

        }
    }
}
