package tn.esprit.autoloc.autoloc.io;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConsoleReportWriter implements ReportWriter {

    private static final Logger LOG = LoggerFactory.getLogger(ConsoleReportWriter.class);

    private final ReportWriter delegate;

    public ConsoleReportWriter(ReportWriter delegate) {
        this.delegate = delegate;
    }

    @Override
    public void writeHeader(String header) {
        LOG.info("{}", header);        // affichage sur la console via le logger
        delegate.writeHeader(header);  // puis comportement normal
    }

    @Override
    public void writeTotal(double total) {
        delegate.writeTotal(total);
    }

    @Override
    public String getReport() {
        return delegate.getReport();
    }
}