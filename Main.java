import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int flag = 1;
        Group topManagment = null;
        boolean ifOrgCreated=false;

        while(flag==1){
            System.out.println("\n" + "Organization managment system");
            System.out.println("-----------------------------" + "\n");
            System.out.println("1. Create and print hard coded organization");
            System.out.println("2. Print organization, add person to it and finally print it");
            System.out.println("3. Print organization, remove person from it and finally print it");
            System.out.println("Q. Quit the aplication" + "\n");
            System.out.print("Your choice: ");
            String userChoice=scanner.nextLine();

            if(userChoice.equals("q") || userChoice.equals("Q"))
            {
                flag = 0;
                System.out.println("Process finished with exit code 0");
            }

            else if(userChoice.equals("1"))
            {
                ifOrgCreated=true;

                topManagment = new Group("Top management", "Scrooge McDuck");

                Worker grandma = new Worker("Grandma Duck", "secretary");

                Group marketing = new Group("Marketing", "Donald Duck");
                Worker gus = new Worker("Gus Goose");
                marketing.add(gus);

                Group softwareDev = new Group("Software Development", "Daisy Duck");
                Worker huey = new Worker("Huey Duck");
                Worker dewey = new Worker("Dewey Duck");
                Worker louie = new Worker("Louie Duck");
                softwareDev.add(huey);
                softwareDev.add(dewey);
                softwareDev.add(louie);

                Group customerSup = new Group("Customer Support", "Gladstone Gander");
                Worker gyro = new Worker("Gyro Gearloose");
                Worker magica = new Worker("Magica De Spell");
                Worker launchpad = new Worker("Launchpad McQuack");
                customerSup.add(gyro);
                customerSup.add(magica);
                customerSup.add(launchpad);

                topManagment.add(grandma);
                topManagment.add(marketing); 
                topManagment.add(softwareDev);
                topManagment.add(customerSup);

                topManagment.Print(0); 
            } 

            else if(userChoice.equals("2"))
            {
                if(ifOrgCreated==false) System.out.println("\n" + "Create an organization first");
                else{
                    topManagment.Print(0);

                    System.out.print("\n" + "Give unit name: ");
                    String unitName=scanner.nextLine();
                    System.out.print("\n" + "Give person name: ");
                    String personName=scanner.nextLine();
                    System.out.println();

                    Group targetGroup = topManagment.findGroup(unitName);

                    if (targetGroup != null) {
                        targetGroup.add(new Worker(personName));
                        topManagment.Print(0);
                    } else {
                        System.out.println("Unit not found!");
                    }
                }
            } 

            else if(userChoice.equals("3"))
            {
                if(ifOrgCreated==false) System.out.println("\n" + "Create an organization first");
                else{
                    System.out.println("\n" + "Not implemented yet");
                }
            }
        }
    }
}