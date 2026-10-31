package tn.esprit.autoloc.autoloc.io;

public class StringReportWriter implements ReportWriter {

    private final StringBuilder stringBuilder = new StringBuilder();

    @Override
    public void writeHeader(String header) {
        stringBuilder.append(header);
    }

    @Override
    public void writeTotal(double total) {
        stringBuilder.append("Total : " + total + "\n");
    }

    @Override
    public String getReport() {
        return stringBuilder.toString();
    }
}