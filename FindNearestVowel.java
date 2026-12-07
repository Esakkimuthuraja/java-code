
import java.util.*;

class FindNearestVowel {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the Character: ");
        char ch = scan.next().charAt(0);

        char[] chArr = {'A', 'E', 'I', 'O', 'U'};

        int distance = 0;
        int minDistance = Integer.MAX_VALUE;
        Map<Character, Integer> vowelsAndDistance = new HashMap<>();

        ch = Character.toUpperCase(ch);

        if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            System.out.println("You enter a Vowel. --> " + ch);
        } else {
            for (char i : chArr) {
                distance = (int) ch - (int) i;
                distance = Math.abs(distance);
                vowelsAndDistance.put(i, distance);
                if (distance < minDistance) {
                    minDistance = distance;
                }
            }
            System.out.println("The Minimum Distance is: " + minDistance);
            for (Map.Entry<Character, Integer> entry : vowelsAndDistance.entrySet()) {
                if (entry.getValue() == minDistance) {
                    System.out.println("The Nearest Vowel is: " + entry.getKey());
                }
            }

        }
    }
}
