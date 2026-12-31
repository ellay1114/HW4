package il.ac.tau.cs.software1.riddles.second;

class A3 extends A2 {

    private final int num;

    public A3(int num) {
        this.num = num;
    }

    @Override
    public String foo(String str) {
        int secretLen = str.length() / (num + 1);
        // Remove the duplications
        return str.substring(0, secretLen);
    }
}

public class B2 {

    public A2 getA(int num) {
        return new A3(num);
    }
}
