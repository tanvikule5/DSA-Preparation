public class nonstaticmethod{

    void Greet(){
        System.out.print("goodmorning mam");
    }
    public static void main(String args[]){
        nonstaticmethod obj = new nonstaticmethod();//create object
        obj.Greet();
    }
}