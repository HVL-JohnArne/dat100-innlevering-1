import java.util.Scanner;

public class O3 {
 public static void main(String[] args) {
  // Obligatorisk oppgave O3 DAT 100 av John-Arne Lillebø

  Scanner s = new Scanner(System.in);

  System.out.print("Tast inn et positivt heltall: ");
  int tall = s.nextInt();

  if (tall <= 0) {
   System.out.println("Du tastet inn et ugyldig tall");
  } else {
   int sum = Fakultet(tall);

   System.out.println(tall + "! = " + sum);
  }

  s.close();
 }

 private static int Fakultet(int n) {
  int sum = 1; // Sum kan aldri bli lavere enn 1 ved gyldig verdi
  int i = 1;

  while (i <= n) {
   sum *= i;

   i++;
  }

  return sum;
 }

}
