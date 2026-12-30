package tn.esprit.autoloc.autoloc.io;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AgenceHybridReporter implements IAgenceReporter {

    private static final Logger LOG = LoggerFactory.getLogger(AgenceHybridReporter.class);

    private final StringBuilder builder = new StringBuilder();

    @Override
    public void putHeader(String msg) {
        LOG.info("{}", msg);   // en-tête affiché sur la console
        builder.append(msg);   // et conservé dans le rapport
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
