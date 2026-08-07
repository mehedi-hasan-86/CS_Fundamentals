public class Example6 {

    public void fullThrottle(){
        System.out.println("The car is going as fast as it can");
    }

    public void speed(int mxSpeed){
        System.out.println("Max speed is : " + mxSpeed);
    }

    public static void main(String[] args) {
        Example6 myCar = new Example6();
        myCar.fullThrottle();
        myCar.speed(200);
        
    }
    
}
