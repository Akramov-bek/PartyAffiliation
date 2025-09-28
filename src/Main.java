import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String party = "";

        System.out.print("Choose your party affiliation: (D) Democrat, (R) Republican, or (I) Independent: ");
        party = in.nextLine().toUpperCase(); // Convert input to uppercase to handle lowercase entries

        if(party.equals("R"))
        {
          System.out.println("You chose Republican. You get an Elephant.");
        }
        else if(party.equals("D")) {
            System.out.println("You chose Democrat. You get a Donkey.");
        }
        else if(party.equals("I")) {

            System.out.println("You chose Independent. You get a Person.");
        }
        else {
            System.out.println("I don't know what party this is " + party);
        }
    }
}
