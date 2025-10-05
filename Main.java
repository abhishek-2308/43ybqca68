import java.util.*;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers (type 'done' to finish):");

        while (sc.hasNext()) {
            if (sc.hasNextInt()) {
                int num = sc.nextInt();
                // Autoboxing happens automatically here
                numbers.add(num);
            } else {
                String str = sc.next();
                if (str.equalsIgnoreCase("done")) {
                    break;
                } else {
                    System.out.println("Invalid input, enter integer or 'done'");
                }
            }
        }

        int sum = 0;
        for (Integer num : numbers) {
            // Unboxing happens automatically here
            sum += num;
        }

        System.out.println("Sum of Integers: " + sum);
    }
}
