package hardLevel;

public class Hard {

    void withoutLoop(int n) {
        if (n < 9) {
            return;
        }

        System.out.println(n);
        withoutLoop(n + 1);
    }

    public static void main(String[] args) {
        Hard obj = new Hard();
        obj.withoutLoop(1);
    }
}
