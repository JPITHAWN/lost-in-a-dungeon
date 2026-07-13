import javax.swing.JTextArea;

// Centralised print helpers for game UI output.
// Static methods used by state classes and managers.
public class GamePrint {

    // GUI output helpers — return strings instead of printing to System.out
    public static String invalidGUIInputError() {
        return "Invalid Input Error: Must enter from the choices provided. Please try Again.\n";
    }

    public static String enterGUIChoice(int lim) {
        return "Enter digit of choice [1-" + lim + "]: ";
    }

    // Printed once during state_Setup after the game is fully initialised
    public static void setupGame(JTextArea console) {
        console.append("\nPlayer initialised..\n");
        console.append("Dungeon initialised..\n");
        console.append("Starting loot initialised..\n\n");
    }

    public static void instructionsAffinity(JTextArea console) {
        console.append("Choose an Affinity\n");
        console.append("1. EARTHGROWLER\n2. BLAZEKIN\n3. SKYDWELLER\n4. AQUAMANCER\n5. LUMENATOR\n6. SHADOWLING\n");
        console.append(GamePrint.enterGUIChoice(6));
    }

    public static void instructionsInGameMenu(JTextArea console) {
        console.append("\n");
        console.append("--GAME ACTIONS--:\n");
        console.append("1. Explore\n2. Inventory\n3. Stats\n4. Map\n5. Quit\n");
        console.append(GamePrint.enterGUIChoice(5));
    }

    public static void instructionsExplore(Dungeon dungeon, JTextArea console) {
        console.append("\n");
        console.append("--EXPLORE--\n");
        dungeon.printMap(console);
        console.append("\n");
        console.append("W. Move North\n");
        console.append("A. Move West\n");
        console.append("S. Move South\n");
        console.append("D. Move East\n");
        console.append("B. <- Return\n");
        console.append("\n");
        console.append("Enter letter[UPPERCASE] of choice: ");
    }

    public static void inventoryItem(JTextArea console) {
        console.append("1. Equip\n");
        console.append("2. Unequip\n");
        console.append("3. Consume\n");
        console.append("4. Return\n");
    }

    public static void gameIntroduction(JTextArea console) {
        console.append("\n");
        console.append("You wake up in a very strange place. An eerie place that reeks a very strange scent.\n");
        console.append("The last thing you remember was being tucked in your bed at the tavern.\n");
        console.append("Either the gods have played on too many tricks at you,\n");
        console.append("or you must be having a very realistic dream.\n");
        console.append("Unfortunately for you, its the former.\n");
        console.append("In the world of Lost where people suddenly end up missing for no reason,\n");
        console.append("you find out why.\n");
        console.append("You must escape this dungeon with these extraordinary powers,\n");
        console.append("given to you by the very gods that brought you here.\n");
        console.append("Escape this forsaken dungeon by collecting the three keys of hope.\n");
        console.append("Make your way to the exit portal once you have all three.\n");
        console.append("Be wary. There are monsters lurking everywhere.\n");
        console.append("Gift from the gods are scattered in the dungeon waiting to be found.\n");
        console.append("May the god of hope guide your path.\n");
        console.append("Good luck, dear traveller.\n");
        console.append("\n");
        console.append("Press any key to continue\n");
    }
}
