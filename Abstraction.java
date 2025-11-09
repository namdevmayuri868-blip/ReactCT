// public class Abstraction {
//     public static void main(String[] args) {
//         Tiger T=new Tiger();
//        //T.eat();
//       T.show();
      

//     }
// }
//  abstract class Animal{
//     Animal(){
//         System.out.println("i am Animal");

//     }
//     abstract void eat();
//     void show(){
//         System.out.println("I show ");
//     }
// }
// class Tiger extends Animal{
// void eat(){
// System.out.println("I eat");
// }
// Tiger(){
//     System.out.println("i am Tiger");
// }
// }

 
//interface
//multiple inheritance 

public class Abstraction{
    public static void main(String[] args) {
        child c=new child();
        c.pitai();
        c.pyaar();

    }
}
interface papa{
    void pitai();
}
interface mummy{
    void pyaar();
}
class child implements papa,mummy{
   public  void pitai(){
        System.out.println("pit dunga");
    }
    public void pyaar(){
        System.out.println("pyaara baccha");
    }
}