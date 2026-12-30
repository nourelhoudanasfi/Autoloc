package tn.esprit.autoloc.autoloc.io;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AgenceLoggerReporter implements IAgenceReporter {

    private static final Logger LOG = LoggerFactory.getLogger(AgenceLoggerReporter.class);

    @Override
    public void putHeader(String msg) {
        LOG.info("{}", msg);
    }

    @Override
    public void putTarif(String msg) {
        LOG.info("{}", msg);
    }

    @Override
    public void putEffectif(String msg) {
        LOG.info("{}", msg);
    }

    @Override
    public String getString() {
        return "";
    }
}
