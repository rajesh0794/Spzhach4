import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // user were Input taken by code text taking 
        System.out.print("Enter a text to find an Vowel or consonant:");
        String letters = sc.nextLine();
        // We initially set to the v,c,= 0
        int vls = 0;
        int cns = 0;
        // next the code as The converting to lowercases 
        letters = letters.toLowerCase();
        //count the vowel, consonants , length of That text
        for (int i = 0; i < letters.length(); i++) {
            char ch = letters.charAt(i);
            // so the Char need to have A-Z and a-z not included Special cases 
            if (ch >= 'a' && ch <= 'z') {
                // check the Condition for vowels
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vls = vls + 1;
            } else {
            cns = cns + 1;
        }
        }
        }
        // print The vowels
        System.out.println("Vowels are  = " + vls);
        System.out.println("Consonants are = " + cns);
        sc.close();
    }
}