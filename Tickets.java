import java.util.*;
import static java.lang.System.*;
public class Tickets{
    public static void main(String []args){
        Scanner in = new Scanner(System.in);
        while(true){
            int numPeople = in.nextInt();
            int pricePerSeat = in.nextInt();
            int week = in.nextInt();
            double opposingWinPct = in.nextDouble();
            double homeWinPct = in.nextDouble();
            double mainNum = 0.5;
            boolean isThereError = false;
            if (numPeople >= 13){ mainNum += 999; }
            if (numPeople <= 12){ mainNum *= (1 + (0.1*(13 - numPeople))); }
            if (pricePerSeat < 130){ mainNum *= (1 + Math.abs((double)(130 - pricePerSeat) / 130.0)); }
            if (pricePerSeat * numPeople > 1500) {mainNum *= 1.25;}
            if (homeWinPct == 0.0){
                if (week > 4){ mainNum += 999; }
            }
            mainNum *= (0.5 + 0.66*(opposingWinPct / homeWinPct));
            if (numPeople >= 13){ out.println("People out of bounds"); isThereError = true;}
            if (numPeople < 2){ out.println("People out of bounds"); isThereError = true;}
            if (pricePerSeat <= 0){ out.println("Price out of bounds"); isThereError = true;}
            if (week <= 0 || week > 18){ out.println("Week out of bounds"); isThereError = true;}
            if (opposingWinPct < 0 || opposingWinPct > 1){ out.println("Opposing win % not possible"); isThereError = true;}
            if (homeWinPct < 0 || homeWinPct > 1.0){ out.println("Home win % not possible"); isThereError = true;}
            if (!isThereError){
                if (mainNum < 1){
                    out.println("Congrats! You get to go on an excursion with Vansh! Main number: " + String.format("%3f", mainNum));
                }
                else{
                    out.print("Boohoo. You don't get to go with Vansh. Main number: " + String.format("%3f", mainNum));
                    if (homeWinPct == 0.0 && week > 4){ out.println(" (Divided by zero)"); }
                    else{ out.println(); }
                }
            }
        }
    }
}