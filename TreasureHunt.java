
public class TreasureHunt {

    static final int MAPWIDTH = 48; // ALl consts need to be in gobal Scope
                                                  // returns the map
    public static String renderMap(int playerPosition, int treasurePosition) {
        String result = "|"; // will hold the map
        for (int i = 0; i < MAPWIDTH; i++) { 
            if (i == playerPosition) {
                result += "@";
            } else if (i == treasurePosition) {
                result += "$";
            } else {
                result += ".";
            }
        }
        result += "|";
        return result;
    }

    public static void main(String[] args) {
       System.out.println(renderMap(22,33));
    }
}
