import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Motherboard motherboard = new Motherboard("Asr Rock", 499.99, Socket.AM5);
        Psu psu = new Psu("ATX", 399.99, 800);
        Cpu cpu = new Cpu("Ryzen 8000 ", 399.99, Socket.AM5, 105);
        Gpu gpu = new Gpu("RTX 4060 Ti", 699.99, 220);

        Build build = new Build(cpu, gpu, psu, motherboard);
        Catalog catalog = new Catalog();
        boolean running = true;
        System.out.println(catalog.getPart("cpu2").getDetails());


        while (running == true) {

            System.out.println("==PC Build Planner==");
            System.out.println("1 Pick a Cpu");
            System.out.println("2 Pick a Gpu");
            System.out.println("3 Pick a Psu");
            System.out.println("4 Pick a Motherboard");
            System.out.println("5 View Build");
            System.out.println("6 Pick a Quit");

            int choice = 0;
             Cpu chosenCpu = null;

            try {
                choice = scanner.nextInt();
                switch (choice) {
                    case 1 :{
                        System.out.println("select one of the given cpus");

                        System.out.println("CPU1 " +catalog.getPart("cpu1").getDetails());
                        System.out.println("CPU2 " +catalog.getPart("cpu2").getDetails());
                        System.out.println("CPU3 " +catalog.getPart("cpu3").getDetails());
                        System.out.println("Enter Cpu ID:");


                        scanner.nextLine();
                        String cpuId = scanner.nextLine();
                        Part picked = catalog.getPart(cpuId.toLowerCase());

                        if(picked == null){
                            System.out.println("That Cpu is unavaliable");
                        }else if (picked instanceof  Cpu) {
                            chosenCpu = (Cpu) picked;
                            System.out.println("You have chosen: " + chosenCpu.getDetails());
                        }
                            else {
                                System.out.println("Thats not a Cpu");
                            }
                            break;
                        }
                        }


            } catch (InputMismatchException e) {
                System.out.println("Enter numbers 1-6 only");
                break;

            }
        }
    }
}
