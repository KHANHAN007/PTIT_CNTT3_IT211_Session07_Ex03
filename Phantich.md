# Phân tích bài 3 - Bảo mật động bằng Custom Annotation

## Input
- withdraw(double amount, String otp)
  - amount: số tiền rút
  - otp: mã OTP người dùng nhập

- transfer(String toUser, double amount, String otp)
  - toUser: người nhận
  - amount: số tiền chuyển
  - otp: mã OTP người dùng nhập

- getBalance()
  - không cần OTP

## Output
- Nếu OTP hợp lệ: cho phép method gốc chạy và trả kết quả giao dịch thành công.
- Nếu OTP null hoặc rỗng: chặn request và trả lỗi.
- Nếu OTP sai: chặn request và trả lỗi.
- getBalance không bị chặn vì không cần OTP.

## Vì sao dùng Custom Annotation tốt hơn Pointcut theo tên hàm?

Nếu dùng Pointcut theo tên hàm như withdraw* hoặc transfer*, logic bảo mật phụ thuộc vào tên method. Khi dev đặt tên method khác hoặc thêm giao dịch mới, rất dễ quên cập nhật Pointcut.

Custom Annotation `@RequiresOTP` tốt hơn vì method nào cần OTP thì đánh dấu trực tiếp lên method đó. Cách này rõ ràng, dễ đọc, dễ mở rộng và ít phụ thuộc vào tên hàm.

AOP sẽ quét các method có `@RequiresOTP`, nhờ đó tách logic kiểm tra OTP ra khỏi business logic, giảm lặp code và tránh Code Tangling.