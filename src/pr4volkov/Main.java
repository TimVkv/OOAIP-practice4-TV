package pr4volkov;
import java.util.Scanner;
import static pr4volkov.LovestSeason.printLovestSeason;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите время года:");
        String a = sc.next();
        Seasons season = Seasons.valueOf(a.toUpperCase());
        printLovestSeason(season);

        for (Seasons i : Seasons.values()) {
            double gs = i.getSeasons();
            String gd = i.getDescription();
            System.out.println(i + " | " + gs + " | " + gd);
        }



    }
}
