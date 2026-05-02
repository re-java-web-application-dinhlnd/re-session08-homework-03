# Báo Cáo Bài 3: Validator đặc thù của ngành Ngân hàng (FinTech)

## Phần 1 - Phân tích (I/O) và Thiết kế giải pháp

### 1. Xác định Input/Output
- **Input:** `withdrawAmount` (số tiền rút do người dùng nhập vào).
- **Output:** Thông báo rút tiền thành công (kèm số tiền đã rút và số dư còn lại), hoặc thông báo lỗi nếu dữ liệu không hợp lệ.

### 2. Đề xuất giải pháp
Sử dụng Custom Annotation `@MultipleOfTenThousand` kết hợp với các Annotation có sẵn của Java Bean Validation để tách biệt logic kiểm tra khỏi Controller (đảm bảo Clean Code):
- `@NotNull`: Bẫy dữ liệu null.
- `@Min(50000)`: Kiểm tra điều kiện tối thiểu 50.000 VNĐ.
- `@Max(...)`: Kiểm tra số dư tối đa (nếu có cấu hình).
- `@MultipleOfTenThousand`: Kiểm tra điều kiện bội số của 10.000 VNĐ.

### 3. Sơ đồ kiểm tra logic (Luồng xử lý)
```text
Người dùng nhập Input 
  -> Kiểm tra null (@NotNull) 
  -> Kiểm tra số tiền tối thiểu (@Min) 
  -> Kiểm tra số dư tối đa (@Max) 
  -> Kiểm tra bội số 10.000 (@MultipleOfTenThousand) 
  -> THÀNH CÔNG (Tiến hành rút tiền)
```
*Lưu ý: Nếu bất kỳ bước kiểm tra nào thất bại, hệ thống sẽ chặn lại, quay lại form và hiển thị thông báo lỗi cho người dùng.*
