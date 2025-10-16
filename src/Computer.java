public class Computer {

    private String model;
    private String manufacturer;
    private String operatingSystem;

    public Computer(String model, String manufacturer, String operatingSystem){
        this.model = model;
        this.manufacturer = manufacturer;
        this.operatingSystem = operatingSystem;
    }

    public String getModel(){
        return model;
    }

    public void getModel(String model){
        this.model = model;
    }

    public String getManufacturer(){
        return manufacturer;
    }

    public void getManufacturer(String manufacturer){
        this.manufacturer = manufacturer;
    }


    public abstract String getComputerType(){
        return "Tipo: ";
    }

    public abstract int calculatePortabilityScore(){
       
    }


    
}
