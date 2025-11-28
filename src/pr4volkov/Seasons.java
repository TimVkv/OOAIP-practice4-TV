package pr4volkov;

public enum Seasons {
    SUMMER(27.0),
    WINTER(-15.0),
    AUTUMN(5.0),
    SPRING(12.0);
    private final double avgTemp;

    private Seasons(double avgTemp) {
        this.avgTemp = avgTemp;
    }

    public double getSeasons() {
        return this.avgTemp;
    }

    public String getDescription(){
        if  (this  == SUMMER) {
            return ("Теплое время года");
        }
        else if (this == WINTER) {
            return ("Холодное время года");
        }
        else {
            return ("Прохладное время года");
        }
    }
}
