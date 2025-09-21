import java.util.Scanner;
class Pattern {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.print("Enter number of rows: ");
int n = scan.nextInt();
int i;
int j;
for (i=1;i<=n;i++) {
for (j=1;j<=n-i;j++){
 System.out.print(" ");
}
for (j=1;j<=i;j++){
 System.out.print("* ");
}
System.out.print("\n");
}
for (i=1;i<=n;i++) {
for (j=1;j<=i;j++){
 System.out.print("*");
}
System.out.print("\n");
}
for (i=1;i<=n;i++) {
for (j=1;j<=n-i;j++) {
System.out.print(" ");
}
for (j=1;j<=i;j++){
System.out.print("*");
}
System.out.print("\n");
}
for (i = 1; i <= n; i++) {
for (j = 1; j <= n - i; j++)
System.out.print(" ");
for (j = 1; j <= 2 * i - 1; j++)
System.out.print("*");
System.out.println();
}
for (i = n - 1; i >= 1; i--) {
for (j = 1; j <= n - i; j++)
System.out.print(" ");
for (j = 1; j <= 2 * i - 1; j++)
System.out.print("*");
System.out.println();
}
System.out.print(""\nYASH YADAV 24CSU240"");
}

}