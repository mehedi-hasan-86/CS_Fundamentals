public class Example11 {

    int modelYear;
    String modelName;

    public Example11(String modelName){
        this(2020, modelName);
    }

    public Example11(int modelYear, String modelName){
        this.modelYear = modelYear;
        this.modelName = modelName;
    }

    public void printInto(){
        System.out.println(modelYear + " " + modelName);
    }
    
    public static void main(String[] args) {
        Example11 car1 = new Example11("Corvette");
        Example11 car2 = new Example11(1969, "Mustang");

        car1.printInto();
        car2.printInto();
        
    }
    
}
