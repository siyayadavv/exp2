import java.util.Scanner;
class Roots {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
double a;
double b;
double c;
double d;
System.out.print("Enter coefficients");
a = scan.nextDouble();
b = scan.nextDouble();
c = scan.nextDouble();
d = b*b-4*a*c;
if (d >0){
double r1=(-b+Math.sqrt(d))/(2*a);
double r2=(-b-Math.sqrt(d))/(2*a);
System.out.println("Roots are real and different:");
System.out.print(r1);
System.out.print(r2);
} else if (d==0) {
double r = -b/(2*a);
System.out.print("Roots are real and same:");
System.out.print(r);
} else {
double real = -b/(2*a);
double imag = Math.sqrt(-d)/(2*a);
System.out.print("Roots are complex:");
System.out.print(real + " + " + imag + "i");
System.out.print(real + " - " + imag + "i");
}
System.out.print("\nYASH YADAV 24CSU240");
}
}
