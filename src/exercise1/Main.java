package exercise1;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.log("Bắt đầu ứng dụng Bài tập 1");

        Report pdf = ReportFactory.createReport("PDF");
        pdf.generate();

        Report html = ReportFactory.createReport("HTML");
        html.generate();

        logger.log("Kết thúc Bài tập 1");
    }
}
