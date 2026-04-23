package exercise1;

public class ReportFactory {
    public static Report createReport(String type) {
        if (type.equalsIgnoreCase("PDF")) {
            return new PdfReport();
        } else if (type.equalsIgnoreCase("HTML")) {
            return new HtmlReport();
        }
        throw new IllegalArgumentException("Loại báo cáo không hợp lệ: " + type);
    }
}
