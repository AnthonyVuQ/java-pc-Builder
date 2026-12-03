public class Build {
    private Cpu cpu;
    private Gpu gpu;
    private Psu psu;
    private Motherboard motherboard;

    public Build(Cpu cpu, Gpu gpu, Psu psu, Motherboard motherboard) {
        this.cpu = cpu;
        this.gpu = gpu;
        this.psu = psu;
        this.motherboard = motherboard;
    }
    public double totalPrice(){
        return  cpu.getPrice() + gpu.getPrice() + psu.getPrice() + motherboard.getPrice();
    }
    public boolean socketMatch(){
        return cpu.getSocket() == motherboard.getSocket();
    }
    public boolean psuWatts() {
       return psu.getWatts() >= (gpu.getWatts() + cpu.getWatts()) * 1.2;

    }
    public void checkCompatibility(){
        if(socketMatch()){
            System.out.println("Sockets match [ PASS ]");
        }
        else{
            System.out.println("Sockets do not match [ Fail ]");
        }


        if(psuWatts()) {
            System.out.println("There is enough watts [ Pass ]");

        }
        else{
            System.out.println("Not enough watts [ FAIL ]");
        }
    }
    public void viewBuild(){
        System.out.println("====Your Build====");
        System.out.println("MotherBoard: "+motherboard.getDetails());
        System.out.println("Cpu: "+cpu.getDetails());
        System.out.println("Gpu: "+gpu.getDetails());
        System.out.println("Psu: "+psu.getDetails());

        System.out.println("Total price is 4" +String.format("%.2f",totalPrice()));
        checkCompatibility();



    }

}

