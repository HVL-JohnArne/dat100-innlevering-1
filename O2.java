import java.util.Scanner;

public class O2 {
 private static Scanner s;

 public static void main(String[] args) {
  // Obligatorisk oppgave O2 DAT 100 av John-Arne Lillebø

  boolean ferdig = false;
  s = new Scanner(System.in);

  while (!ferdig) {
   LesInnPoengsum();
   System.out.print("Vil du skrive inn en ny poengsum? (n for å avslutte): ");
   String svar = s.next().toLowerCase();
   if (svar.equals("n")) {
    ferdig = true;
    s.close();
   }
  }
 }

 public static void LesInnPoengsum() {
  System.out.print("Skriv inn poengsum (0-100): ");
  int poengsum = s.nextInt();

  String karakter = "";

  if (poengsum >= 0 && poengsum <= 39) {
   karakter = "F";
  } else if (poengsum >= 40 && poengsum <= 49) {
   karakter = "E";
  } else if (poengsum >= 50 && poengsum <= 59) {
   karakter = "D";
  } else if (poengsum >= 60 && poengsum <= 79) {
   karakter = "C";
  } else if (poengsum >= 80 && poengsum <= 89) {
   karakter = "B";
  } else if (poengsum >= 90 && poengsum <= 100) {
   karakter = "A";
  } else {
   karakter = "Ugyldig poengsum";
  }

  if (karakter.length() == 1) {
   System.out.println("Karakteren er: " + karakter);
  } else {
   System.out.println(karakter);
  }
 }
}
