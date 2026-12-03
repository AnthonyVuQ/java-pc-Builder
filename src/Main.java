public class Main {
    public static void main(String[] args){
        Motherboard motherboard = new Motherboard("Asr Rock", 499.99, Socket.AM5);
        Psu psu = new Psu("ATX", 399.99, 800 );
        Cpu cpu = new Cpu("Ryzen 8000 ", 399.99,Socket.AM5, 105);
        Gpu gpu = new Gpu("RTX 4060 Ti", 699.99, 220);

        Build build = new Build(cpu,gpu,psu,motherboard);
        Catalog catalog = new Catalog();
        System.out.println(catalog.getPart("cpu2").getDetails());



        System.out.println("==PC Build Planner==");

        System.out.println(motherboard.getDetails());
        System.out.println(psu.getDetails());
        System.out.println(cpu.getDetails());
        System.out.println(gpu.getDetails());
        System.out.println(build.totalPrice());
        build.checkCompatibility();







    }
}
