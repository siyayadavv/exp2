import java.util.Scanner;
class Vowel {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
char a;
System.out.print("Enter an alphabet: ");
a = scan.next().charAt(0);
if (!Character.isLetter(a)) {
System.out.print("Error: Not a valid alphabet");
} else {
a = Character.toLowerCase(a);
if (a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u') {
System.out.print("Vowel");
} else {
System.out.print("Consonant");
}
}
System.out.print("\nYASH YADAV 24CSU240");
}
}
