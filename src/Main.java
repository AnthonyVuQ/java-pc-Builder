import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cpu chosenCpu = null;
        Gpu chosenGpu = null;
        Psu chosenPsu = null;
        Motherboard chosenMotherBoard = null;


        Catalog catalog = new Catalog();
        boolean running = true;

        while (running == true) {

            System.out.println("==PC Build Planner==");
            System.out.println("1 Pick a Cpu");
            System.out.println("2 Pick a Gpu");
            System.out.println("3 Pick a Psu");
            System.out.println("4 Pick a Motherboard");
            System.out.println("5 View Build");
            System.out.println("6 Pick a Quit");

            int choice = 0;

            try {
                choice = scanner.nextInt();
                switch (choice) {
                    case 1 :{

                        Part picked = pickPart(scanner,catalog,"cpu");

                        if(picked == null){
                            System.out.println("That Cpu is unavailable");
                        }else if (picked instanceof  Cpu) {
                            chosenCpu = (Cpu) picked;
                            System.out.println("You have chosen: " + chosenCpu.getDetails());
                        }
                            else {
                                System.out.println("That is not a Cpu");
                            }
                            break;
                        }
                    case 2 :{Part picked = pickPart(scanner,catalog,"gpu");

                        if(picked == null){
                            System.out.println("That gpu is unavailable");
                        }else if (picked instanceof  Gpu) {
                            chosenGpu = (Gpu) picked;
                            System.out.println("You have chosen: " + chosenGpu.getDetails());
                        }
                        else {
                            System.out.println("That is not a Gpu");
                        }
                        break;

                    }
                    case 3: {
                        Part picked = pickPart(scanner,catalog,"psu");

                        if(picked == null){
                            System.out.println("That Psu is unavailable");
                        }else if (picked instanceof  Psu) {
                            chosenPsu = (Psu) picked;
                            System.out.println("You have chosen: " + chosenPsu.getDetails());
                        }
                        else {
                            System.out.println("That is not a Psu");
                        }
                        break;
                    }
                    case 4 : {
                        Part picked = pickPart(scanner,catalog,"motherboard");

                        if(picked == null){
                            System.out.println("That motherBoard is unavailable");
                        }else if (picked instanceof  Motherboard) {
                            chosenMotherBoard = (Motherboard) picked;
                            System.out.println("You have chosen: " + chosenMotherBoard.getDetails());
                        }
                        else {
                            System.out.println("That is not a MotherBoard");
                        }
                        break;
                    }
                    case 5:{


                        if (chosenMotherBoard !=null && chosenCpu != null && chosenGpu != null && chosenPsu != null){
                            Build build = new Build( chosenCpu,chosenGpu,chosenPsu,chosenMotherBoard);
                            build.viewBuild();
                        } if (chosenMotherBoard == null){
                            System.out.println("You are missing a motherboard");
                            ;
                        } if (chosenCpu == null){
                            System.out.println("You are missing a Cpu");
                            ;
                        } if (chosenGpu == null){
                            System.out.println("You are missing a Gpu");
                            ;
                        } if (chosenPsu == null){
                            System.out.println("You are missing a Psu");
                            ;
                        }
                        break;

                    }
                    case 6 : {
                        System.out.println("You have the left the Pc Build plan \nHave a good day see you another time");
                        running = false;
                        break;

                    }
                    default : {
                        System.out.println("Please enter a number 1-6");
                        break;

                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Enter numbers 1-6 only");
                scanner.nextLine();
            }

            }
        scanner.close();
        }
    public static Part pickPart(Scanner scanner, Catalog catalog, String type) {
        catalog.showPartsByType(type);
        System.out.println("Enter " + type + " ID:");
        scanner.nextLine();
        String id = scanner.nextLine();

        return  catalog.getPart(id.toLowerCase());
    }
    }






