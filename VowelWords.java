//Q8 Write a program to enter a sentence form keyboard and also find all the words in that sentence with
//starting character as vowel.


import java.util.Scanner;
public class VowelWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String line = sc.nextLine();
        String[] parts = line.split("\\s+");
        System.out.println("Words starting with vowels:");
        for (String word : parts) {
            if (!word.isEmpty()) {
                char ch = Character.toLowerCase(word.charAt(0));
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    System.out.println(word);
                }
            }
        }
        sc.close();
    }
}
