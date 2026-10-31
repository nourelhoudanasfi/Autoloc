package tn.esprit.autoloc.autoloc.io;

public interface ReportWriter {
    void writeHeader(String header);
    void writeTotal(double total);
    String getReport();
}