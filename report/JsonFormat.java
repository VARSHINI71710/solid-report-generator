package report;

import java.util.StringJoiner;

public final class JsonFormat implements ReportFormat {

    @Override
    public String format(Report report) {

        StringJoiner rows = new StringJoiner(",", "[", "]");

        for (String row : report.rows()) {
            rows.add("\"" + row + "\"");
        }

        return "{\"title\":\"" + report.title() +
               "\",\"rows\":" + rows.toString() + "}";
    }
}