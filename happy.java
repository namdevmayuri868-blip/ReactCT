public class happy{
static class face{    //inner class should be static for accessing,
    public void show() {
        System.out.println("inner");
        
    }
}
    public static void main(String[] args) {
        happy h=new happy();
        face f=new face();
        f.show();
        // h.show(); //outer class can not access the inner class's  methods  
                     //but inner class can access the outer class's methods
                     
        

    }
    
}
