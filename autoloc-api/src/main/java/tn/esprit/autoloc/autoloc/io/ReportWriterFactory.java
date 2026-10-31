package tn.esprit.autoloc.autoloc.io;

public class ReportWriterFactory {

    private ReportWriterFactory() {
    }

    public static ReportWriter create(Class<?> clazz) {
        ReportWriter writer = new StringReportWriter();
        if (clazz.isAnnotationPresent(ConsoleReport.class)) {
            writer = new ConsoleReportWriter(writer);
        }
        return writer;
    }
}