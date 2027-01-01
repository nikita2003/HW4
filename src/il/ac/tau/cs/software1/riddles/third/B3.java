package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {
    private String str;

    public B3(String str) {
        super(str);
        this.str = str;
    }

    @Override
    public void foo(String s) throws B3 {
        throw new B3(s);
    }

    @Override
    public String getMessage() {
        return str;
    }
}