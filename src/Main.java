public class Main {
    public static void main(String[] args) {
        Motherboard motherboard = new Motherboard("Asr Rock", 499.99, Socket.AM5);
        Psu psu = new Psu("ATX", 399.99, 800);
        Cpu cpu = new Cpu("Ryzen 8000 ", 399.99, Socket.AM5, 105);
        Gpu gpu = new Gpu("RTX 4060 Ti", 699.99, 220);

        Build build = new Build(cpu, gpu, psu, motherboard);
        Catalog catalog = new Catalog();
        boolean running = true;
        System.out.println(catalog.getPart("cpu2").getDetails());


        while(running == true) {
            System.out.println("==PC Build Planner==");
            System.out.println("1 Pick a Cpu");
            System.out.println("2 Pick a Gpu");
            System.out.println("3 Pick a Psu");
            System.out.println("4 Pick a Motherboard");
            System.out.println("5 View Bui;d");
            System.out.println("6 Pick a Quit");

        }


    }
}
