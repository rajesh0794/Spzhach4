import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // user were Input taken by code text taking 
        System.out.print("Enter a text: ");
        String text = sc.nextLine();
        // We initially set to the v,c,= 0
         int vowels = 0;
        int consonants = 0;
        // next the code as The converting to lowercases 
        text = text.toLowerCase();
        //count the vowel, consonants , length of That text
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            // so the Char need to have A-Z and a-z not included Special cases 
            if (ch >= 'a' && ch <= 'z') {
                // check the Condition for vowels
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels = vowels + 1;
                } else {
                    consonants = consonants + 1;
                }
            }
        }
        // print The vowels
        System.out.println("Vowels = " + vowels);
        System.out.println("Consonants = " + consonants);
        sc.close();
    }
}