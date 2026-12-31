package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {

    String str;

    public B3(String s) {
        super(s);
        this.str = s;
    }

    @Override
    public String getMessage() {
        return this.str;
    }

    @Override
    public void foo(String s) throws Exception {
        throw new B3(this.str);
    }

}
