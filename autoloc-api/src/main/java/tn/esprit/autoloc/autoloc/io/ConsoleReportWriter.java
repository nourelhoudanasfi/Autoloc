package tn.esprit.autoloc.autoloc.io;

public class ConsoleReportWriter implements ReportWriter {

    private final ReportWriter delegate;

    public ConsoleReportWriter(ReportWriter delegate) {
        this.delegate = delegate;
    }

    @Override
    public void writeHeader(String header) {
        System.out.print(header);      // ajout : affichage sur la console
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