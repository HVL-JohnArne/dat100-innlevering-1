import java.util.Scanner;

public class O1 {
 public static void main(String[] args) {
  // Obligatorisk oppgave O1 DAT 100 av John-Arne Lillebø
  // Fikk problemer med Jdoodle, der jeg får melding om å kontakte support, så jeg
  // bruker VS Code og laster opp til GitHub istedenfor.

  Scanner s = new Scanner(System.in);
  int bruttolonn;
  double skatteprosent = 0;

  // Øvre grenser for trinnskatt basert på 2025 tabell
  int trinn0 = 217400;
  int trinn1 = 306050;
  int trinn2 = 697150;
  int trinn3 = 942400;
  int trinn4 = 1410750;

  System.out.print("Skriv inn bruttolønn: ");
  bruttolonn = s.nextInt();
  s.close();

  // Sett korrekt skatteprosent
  if (bruttolonn <= trinn0) {
   skatteprosent = 0;
  } else if (bruttolonn <= trinn1) {
   skatteprosent = 1.7;
  } else if (bruttolonn <= trinn2) {
   skatteprosent = 4.0;
  } else if (bruttolonn <= trinn3) {
   skatteprosent = 13.7;
  } else if (bruttolonn <= trinn4) {
   skatteprosent = 16.7;
  } else {
   skatteprosent = 17.7;
  }

  double trinnskatt = (bruttolonn * skatteprosent) / 100;
  System.out.println("Din skatteprosent er " + skatteprosent + "%");
  System.out.println("Din trinnskatt er kr. " + trinnskatt);
  System.out.println("Din lønn etter trinnskatt er kr. " + (bruttolonn - trinnskatt));

 }
}