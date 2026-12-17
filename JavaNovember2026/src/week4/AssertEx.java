package week4;

class nithyanantham {
    int asset() {
        return 500000;
    }
}

class varsha extends nithyanantham{
    int asset(){
        return 600000;
    }
}
public class AssertEx {
   public static void main(String[] args) {

       nithyanantham obj = new nithyanantham();
       System.out.println(obj.asset());

       varsha obj1 = new varsha();
       System.out.println(obj1.asset());


    }
}
