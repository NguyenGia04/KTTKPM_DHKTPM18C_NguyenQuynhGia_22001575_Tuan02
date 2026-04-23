# Bài tập Tuần 2: Design Patterns in Java

Dự án này triển khai các Design Pattern phổ biến nhằm giải quyết các bài toán thực tế trong phát triển phần mềm.

## 1. Singleton & Factory Pattern
- **Singleton**: Áp dụng cho lớp `Logger` để đảm bảo toàn bộ hệ thống chỉ sử dụng một instance duy nhất để ghi log, giúp tiết kiệm tài nguyên và đồng nhất dữ liệu log.
- **Factory**: Áp dụng cho `ReportFactory` để tạo ra các loại báo cáo khác nhau (PDF, HTML) một cách linh hoạt mà không cần quan tâm đến logic khởi tạo chi tiết của từng loại.

## 2. State, Strategy & Decorator Pattern
Cả 3 pattern này được kết hợp trong 3 bài toán mô phỏng:

### A. Hệ thống quản lý đơn hàng
- **State**: Quản lý vòng đời đơn hàng qua các trạng thái: Mới tạo -> Đang xử lý -> Đã giao/Hủy. Giúp tách biệt logic xử lý của từng giai đoạn.
- **Strategy**: Lựa chọn phương thức giao hàng (Tiêu chuẩn/Nhanh) linh hoạt tại thời điểm thực thi.
- **Decorator**: Thêm các dịch vụ đi kèm như Gói quà, Bảo hiểm vào đơn hàng hiện có mà không làm thay đổi cấu trúc lớp đơn hàng gốc.

### B. Tính toán thuế sản phẩm
- **Strategy**: Áp dụng các thuật toán thuế khác nhau (VAT, Thuế tiêu thụ, Thuế xa xỉ) tùy loại sản phẩm.
- **Decorator**: Thêm các loại phụ phí đặc thỉ (Phí nhập khẩu) vào giá sản phẩm.
- **State**: Quản lý trạng thái sản phẩm (Đang kinh doanh/Ngừng kinh doanh) để quyết định có cho phép tính toán thuế hay không.

### C. Hệ thống thanh toán
- **Strategy**: Hỗ trợ nhiều phương thức thanh toán (Thẻ tín dụng, PayPal).
- **Decorator**: Áp dụng các tính năng cộng thêm như Phí xử lý (Processing Fee) hoặc Mã giảm giá (Discount).
- **State**: Theo dõi tiến trình của một giao dịch (Pending -> Success/Failed).

## Kết luận
- **State Pattern**: Giúp mã nguồn sạch sẽ hơn bằng cách loại bỏ các khối `if-else` phức tạp khi đối tượng thay đổi hành vi theo trạng thái.
- **Strategy Pattern**: Tạo ra một hệ thống các thuật toán có thể thay thế cho nhau, giúp ứng dụng dễ dàng mở rộng thêm các thuật toán mới (ví dụ: phương thức thanh toán mới) mà không ảnh hưởng code cũ.
- **Decorator Pattern**: Cung cấp cách tiếp cận linh hoạt hơn kế thừa để mở rộng chức năng của đối tượng tại thời điểm chạy (runtime).

---
**Sinh viên thực hiện:** Nguyễn Quỳnh Gia - 22001575
**Lớp:** DHKTPM18C
