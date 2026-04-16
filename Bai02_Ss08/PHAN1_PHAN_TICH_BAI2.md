# Phần 1 - Phân tích nguyên nhân lỗi 400 Bad Request

## Vì sao đã có `bindingResult.hasErrors()` nhưng hệ thống vẫn trả về 400?

Nguyên nhân chính là **đặt sai vị trí tham số `BindingResult` trong method Controller**.

Ví dụ sai (đúng như ảnh bạn gửi):

```java
public String saveEmployee(
    @Valid @ModelAttribute("employee") EmployeeDto employee,
    Model model,
    BindingResult bindingResult)
```

Trong Spring MVC, `BindingResult` **bắt buộc phải đứng ngay sau** đối tượng được validate (`@Valid EmployeeDto employee`).

Khi đặt `Model` chen giữa:

- Spring không gắn lỗi validate vào `bindingResult` của bạn.
- Nếu dữ liệu sai (ví dụ `age = 16`), Spring ném `MethodArgumentNotValidException`.
- Exception này mặc định dẫn đến **HTTP 400 Bad Request**.
- Vì vậy request bị dừng trước khi chạy tới `if (bindingResult.hasErrors())`.

Do đó HR thấy trang lỗi trắng (400) thay vì quay lại form có thông báo đỏ.

## Cách sửa đúng

Đặt lại chữ ký method như sau:

```java
public String saveEmployee(
    @Valid @ModelAttribute("employee") EmployeeDto employee,
    BindingResult bindingResult,
    Model model)
```

Khi đó:

- Lỗi validate sẽ nằm trong `bindingResult`.
- Điều kiện `bindingResult.hasErrors()` hoạt động đúng.
- Controller trả lại `employee-form`.
- Form Thymeleaf hiển thị được thông báo lỗi màu đỏ ngay tại trường `age`.
