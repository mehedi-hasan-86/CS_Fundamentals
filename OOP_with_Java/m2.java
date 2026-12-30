public class m2 {
    int  x  = 5;
    int y = 3;

    final int z = 10;

    public static void main(String[] args){
        m2 obj1 = new m2();
        System.out.println(obj1.x); // 3
        System.out.println(obj1.y); // 5

        obj1.x = 40;
        m2 obj2 = new m2();
        obj2.x = 25;

        System.out.println(obj1.x); // 40
        System.out.println(obj2.x); // 25
        System.out.println(obj1.z ); // 10

        // obj1.z = 20; // Eorror final cnnot be changed

    }


    
}
