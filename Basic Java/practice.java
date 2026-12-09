interface B{
  void display();
}
interface C{
  void show();
}
class A implements B,C{
  public void display(){
    System.out.println(("sherrr"));
  }
  public void show(){
    System.out.println(("sheerrniii"));
  }
}
public class practice{
  public static void main(String[] args) {
A ojb=new A();
ojb.display();
ojb.show();
  }
}