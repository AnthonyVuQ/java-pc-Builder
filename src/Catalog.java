import java.util.HashMap;

public class Catalog {

    private HashMap<String, Part> parts = new HashMap<>();

  public   Catalog(){
      parts.put("cpu1", new Cpu("Ryzen 9 9950X", 699.99, Socket.AM5,170));
      parts.put("cpu2", new Cpu("Ryzen 7 5800X3D", 450.99, Socket.AM4,105));
      parts.put("cpu3", new Cpu("Ryzen 7 5700X", 299.99, Socket.AM4,105));

      parts.put("gpu1", new Gpu("GeForce RTX 4070 Super", 799.99, 220));
      parts.put("gpu2", new Gpu("ASRock Radeon RX 7800 XT", 650.99,260));
      parts.put("gpu3", new Gpu("GeForce RTX 4090", 2299.99 ,450));

      parts.put("psu1", new Psu("MSI MAG A850", 199.99, 850));
      parts.put("psu2", new Psu("MSI MAG A650", 150.99 ,650));
      parts.put("psu3", new Psu("ASUS ROG STRIX", 199.99,1000));

      parts.put("motherboard1", new Motherboard("ASUS ROG Crosshair x870E", 699.99, Socket.AM5));
      parts.put("motherboard2", new Motherboard("MSI MAG X870", 350.99 ,Socket.AM5));
      parts.put("motherboard3", new Motherboard("ASROCK b550m", 199.99,Socket.AM4));


    }
    public Part getPart(String code){
      return parts.get(code);
    }
    public void showParts() {
        for (String name : parts.keySet()) {
            System.out.println(name + " | " + parts.get(name).getDetails());
        }
    }
      public void showPartsByType(String type){
          for (String name : parts.keySet()){
              if(name.startsWith(type)){
                  System.out.println(name + " | " + parts.get(name).getDetails());
              }
        }
    }

}
