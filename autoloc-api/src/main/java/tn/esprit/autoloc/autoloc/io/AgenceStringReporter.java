package tn.esprit.autoloc.autoloc.io;

public class AgenceStringReporter implements IAgenceReporter {
    private final StringBuilder builder = new StringBuilder();
    @Override
    public void putHeader(String msg) {
        builder.append(msg);
    }

    @Override
    public void putTarif(String msg) {
        builder.append(msg);
    }

    @Override
    public void putEffectif(String msg) {
        builder.append(msg);
    }

    @Override
    public String getString() {
        return builder.toString();
    }
}
