package chap10.interfaces.interfaceprocessor;

import chap10.interfaces.filters.*;

import static chap10.interfaces.interfaceprocessor.Applicator.apply;

class FilterAdapter implements Processor {

    private Filter filter;

    public FilterAdapter(Filter filter) {
        this.filter = filter;
    }

    @Override
    public String name() {
        return filter.name();
    }

    @Override
    public Waveform process(Object input) {
        return filter.process((Waveform) input);
    }
}

public class FilterProcessor {

    public static void main(String[] args) {
        Waveform w = new Waveform();
        apply(new FilterAdapter(new LowPass(1.0)), w);
        apply(new FilterAdapter(new HighPass(2.0)), w);
        apply(new FilterAdapter(new BandPass(1.0, 2.0)), w);
    }
}
