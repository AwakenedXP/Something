import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);
    boolean hasItem = false;
    boolean won = false;
    String failsafe = "You fail, type one of the options given next time.";
    System.out.println("Enter your name");
    String yes = "Good, let's begin.";
    String no = "You will be given a choice, at the end of each choice you will see a 2 different options you can make, type in one of the two (MAKE SURE IT'S CAPITALIZED) and press enter to make your decision";
    String playerName = scanner.nextLine();
    String intro = "Welcome player, to the game";
    System.out.println(intro.replace("player", playerName));
    System.out.println("You get to decide your fate. Do you understand? (1 or 0)");
    int answer1 = scanner.nextInt();


    String usedItem = scanner.nextLine();

    if (answer1 == 1) {
        System.out.println(yes);
    } else if (answer1 == 0) {
        System.out.println(no);
    } else {
        System.out.println(failsafe);
        return;
    }

    System.out.println("______________________");
    System.out.println("You come to a room with two doors. Which way do you want to go? (L or R)");
    String left = "*You got item*";
    String right = "Nothing here";
    String answer2 = scanner.next();

    if (answer2.equals("L")) {
        System.out.println(left);
        hasItem = true;
    } else if (answer2.equals("R")) {
        System.out.println(right);
    } else {
        System.out.println(failsafe);
        return;
    }

    System.out.println("You find a door, try and use something to open it? (I)");
    String useYes = "U used item";
    String useNo = "No item";
    String usedKey = scanner.next();

    if (usedKey.equals("I")) {
        System.out.println("You approach the door");
        if (hasItem) {
            System.out.println(useYes);
            System.out.println("The key opens the door, you escape");
            won = true;
        } else if (!hasItem) {
            System.out.println(useNo);
        }
    } else {
        System.out.println(failsafe);
        return;
    }

    if (won) {
        System.out.println("Congratulations, you won!");
    } else {
        System.out.println("You lost the game.");
    }
}