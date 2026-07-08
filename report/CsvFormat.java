package report;

import java.util.ArrayList;
import java.util.List;

public final class CsvFormat implements ReportFormat {

    @Override
    public String format(Report report) {

        List<String> lines = new ArrayList<>();

        lines.add(report.title());      // First line

        lines.addAll(report.rows());    // Remaining lines

        return String.join("\n", lines);
    }
}