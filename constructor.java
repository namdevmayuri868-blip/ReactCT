

// public class constructor {
//     public static void main(String[] args) {
//         // Padosi p=new Padosi();// non parameterised constructor (Default)
//         // Padosi p=new Padosi("Durgesh","Audi");
//         Padosi p1=new Padosi("Durgesh");
//         // System.out.println(p.car);
//         // System.out.println(p.name);
//         // System.out.println(p.age);
//         // int x; // 
//         Padosi p2=new Padosi();
//         Padosi p3=new Padosi("Vadant","Porsche");
//         Padosi p4=new Padosi("Vedant","Porsche");
//         System.out.println(p3.name+" "+p3.car);
//         System.out.println(p2.name+" "+p2.age);
//         System.out.println(p1.name+" "+p1.age);
//     }
// }
// class Padosi{
//     String name,car; // they are properties which are initialized by making objects
//     int age;
//     Padosi(String name){
//     // Padosi(String s,String c){
//         this.name=name;
//         // name=s;
//         // car=c;
//         // age=a;
//     }
//     Padosi(String name, String car){
//         this.name=name;
//         this.car=car;
//     }
//     Padosi(){

//     }}
public class constructor{
    public static void main(String[] args) {
        Insect n1=new Insect();
        Insect n2=new Insect("Housefly");
        Insect n3=new Insect(5);
        Insect n4=new Insect("Housefly",5);
        
        System.out.println(n2.name);
        System.out.println(n3.legs);
        System.out.println(n2.name+" "+n3.legs);

    }
}








class Insect{
    int legs;
    String name;
    public static void display(String s) {
        System.out.println("");
        
    }
    public  void display(String s,int x) {
        System.out.println(name);
        System.out.println(this.legs);
    }
}

//Copy Constructor
// public class copy{

//     public static void main(String[] args) {
//         Padosi p=new Padosi("Deepak",51);
//         Padosi p2=new Padosi(p);
//         p.show();
//         p2.show();
//         p2.name="puneet";p2.age=52;
//         p.show();
//         p2.show();
      
        
//     }
// }

// class Padosi{
//     static String name;
//     static int age;
//     Padosi(String name,int age){ //parameterised constructor
//         this.name=name;
//         this .age=age;

//     }
//     Padosi(Padosi p){ // copy constructor
//         this.name=p.name;
//         this.age=p.age;
//     }
//     public   void show() {
//         System.out.println(this.name+" "+this.age);
        
//     }
// }

// class Padosi{
//     static String name;
//     int age;
//     Padosi(String name,int age){ //parameterised constructor
//         this.name=name;
//         this .age=age;

//     }
//     Padosi(Padosi p){ // copy constructor
//         this.name=p.name;
//         this.age=p.age;
//     }
//     public   void show() {
//         System.out.println(name+" "+age);
        
//     }
// }