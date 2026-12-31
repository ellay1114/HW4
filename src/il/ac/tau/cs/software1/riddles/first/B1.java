package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {

    @Override
    protected String foo() {
        String currSecret = new C1().foo();

        // Remove the last char because it is added when calling the method
        return currSecret.substring(0, currSecret.length() - 1);
    }
}
