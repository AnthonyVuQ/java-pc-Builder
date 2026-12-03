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
}
