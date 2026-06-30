 class staticmethod{
    
    static void Greet(){
        System.out.print("goodmorning mam");
    }
    /*void Greet(){
        System.out.print("goodmorning mam");
    } *//// non static method would require creating object of a class
}
public class test{
    public static void main(String args[]){
        staticmethod.Greet();
        /*staticmethod obj=new staticmethod();
        obj.Greet();*/
    }
}