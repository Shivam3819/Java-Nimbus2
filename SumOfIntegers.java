import java.util.*; // For Scanner and ArrayList

public class SumOfIntegersAutoboxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Create a list to store Integer objects
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers separated by spaces:");
        String input = sc.nextLine();  // e.g. "10 20 30 40"

        // Step 2: Split input into parts and parse each string to Integer
        String[] parts = input.split(" ");
        for (String part : parts) {
            // Convert string to int using parseInt()
            int value = Integer.parseInt(part);

            // Autoboxing: automatically converting int → Integer
            numbers.add(value);
        }

        // Step 3: Calculate sum (unboxing occurs automatically)
        int sum = 0;
        for (Integer num : numbers) {
            sum += num;  // Unboxing: Integer → int
        }

        // Step 4: Display results
        System.out.println("Numbers entered: " + numbers);
        System.out.println("Sum of integers: " + sum);

        sc.close();
    }
}
