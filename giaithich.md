# PHẦN 1: PHÂN TÍCH LOGIC

### Nguyên nhân gốc rễ:
* **Sai định dạng (Format):** Hàm `products.toString()` chỉ trả về một chuỗi văn bản thô (Plain Text) mô tả đối tượng của Java. Chuỗi này hoàn toàn không tuân thủ cấu trúc cú pháp của JSON (thiếu các cặp key-value, dấu ngoặc nhọn `{}` và dấu nháy kép `""`).
* **Sai Content-Type:** Do phương thức khai báo kiểu trả về là `String`, Spring Boot sẽ cấu hình Header `Content-Type` là `text/plain` thay vì `application/json`.

### Hệ quả:
Các ứng dụng client (Frontend/Mobile) khi nhận được phản hồi sẽ không thể nhận diện và không thể phân tích cú pháp (parse) chuỗi văn bản thô này, dẫn đến lỗi tích hợp dữ liệu.