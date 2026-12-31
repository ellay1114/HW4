package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String> {

    private String[] args;
    private int randNum;
    private int i = 0;

    public B4(String[] strings, int k) {
        this.args = strings;
        this.randNum = k;
    }

    @Override
    public boolean hasNext() {
        // Should stop eventually because C4 uses for loop over the elements
        return i < args.length * randNum;
    }

    @Override
    public String next() {
        if (!hasNext()) {
            // The modulo will continue forever
            throw new NoSuchElementException();
        }

        String result = args[i % args.length];
        i++;
        return result;
    }

}
