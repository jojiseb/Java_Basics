public class BasicsCode {
    public static void main(String[] args) {
        int a = 7;
        change(a);
        System.out.println("a : "+a);

        G g = new G();
        g.val = 80;

        System.out.println("g : "+g.val);

        g.changeG(450);

        System.out.println("g after trying to update : "+g.val);
    }


    public static void change(int s) {
        s = 50;
        System.out.println("Inside Change method: "+s);
    }
}


class G {
    int val;

    public G() {

    }


    void changeG(int val) {
        this.val = val;
    }
}
