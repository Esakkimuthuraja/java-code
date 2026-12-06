/*
 Program for finding left & right char
 =====================================
 sample output:
 Enter a String: aba
 Enter a Single char: b
 a-b-a
 */

import java.util.Scanner;

class FindLeftRightChar {

    public void findChar(String str, char ch) {

        char[] strArray = str.toCharArray();

        if (strArray.length == 1) {
            System.out.println("No left & Right character exist!!");

        } else if (strArray.length == 2 && ch == strArray[0]) {
            System.out.println("Only Right-side character exists: " + strArray[1]);

        } else if (strArray.length == 2 && ch == strArray[1]) {
            System.out.println("Only Left-side character exists: " + strArray[0]);

        } else if (strArray.length > 1) {

            boolean isFound = false;

            for (int i = 0; i < strArray.length; i++) {

                if (ch == strArray[i] && i == 0) {
                    System.out.println("The Right Character: " + strArray[i + 1]);
                    isFound = true;

                } else if (ch == strArray[i] && i == strArray.length - 1) {
                    System.out.println("The Left Character: " + strArray[i - 1]);
                    isFound = true;

                } else if (ch == strArray[i]) {
                    System.out.println(strArray[i - 1] + "-" + strArray[i] + "-" + strArray[i + 1]);
                    isFound = true;
                }
            }

            if (!isFound) {
                System.out.println("Invalid Character!!");
            }

        } else {
            System.out.println("String input not given!!");
        }
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        FindLeftRightChar flrc = new FindLeftRightChar();

        System.out.println("==========================");

        System.out.print("Enter a String: ");
        String str = scan.nextLine();

        System.out.print("Enter a Single Char: ");
        char ch = scan.next().charAt(0);

        flrc.findChar(str, ch);
        System.out.println("==========================");
    }
}
