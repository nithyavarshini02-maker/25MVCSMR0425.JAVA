package week5;

class varshaDad {

    void laddu() {
        System.out.println("VarshaDad won");
    }

}

class varsha extends varshaDad {
    void laddu() {
        System.out.println("varsha won");
    }
    void jumka() {
        System.out.println("lake jumka");
    }

}

public class RuntimePolymorphismEx {
    public static void main(String[] args) {

//       varshaDad obj1  = new varsha();
        varsha obj2 = new varsha();

        varshaDad obj =  new varsha();
        obj.laddu();
        obj2.jumka();

    }
}
/*
varshaDad obj =  new varsha();
referce           actual object
 */
