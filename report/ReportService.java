package report;

public class ReportService {

    private final ReportFormat format;

    public ReportService(ReportFormat format) {
        this.format = format;
    }

    public String export(Report report) {

        if (report.title() == null || report.title().isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }

        return format.format(report);
    }
}