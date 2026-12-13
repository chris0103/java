package chap10.interfaces.interfaceprocessor;

import java.util.Arrays;

class Upcase implements StringProcessor {

    @Override
    public String process(Object input) {
        return ((String) input).toUpperCase();
    }
}

class Downcase implements StringProcessor {

    @Override
    public String process(Object input) {
        return ((String) input).toLowerCase();
    }
}

class Splitter implements StringProcessor {

    @Override
    public String process(Object input) {
        return Arrays.toString(((String) input).split(" "));
    }
}

interface StringProcessor extends Processor {

    @Override
    String process(Object input);

    String s = "If she weights the same as a duck, she's made of wood";

    static void main(String[] args) {
        Applicator.apply(new Upcase(), s);
        Applicator.apply(new Downcase(), s);
        Applicator.apply(new Splitter(), s);
    }
}
