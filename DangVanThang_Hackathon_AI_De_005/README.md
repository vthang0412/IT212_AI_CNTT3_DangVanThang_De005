# PHẦN 1: REFACTORING HỆ THỐNG CHUYỂN TIỀN

## Mục tiêu kỹ thuật

### Giải pháp lựa chọn

- Áp dụng nguyên lý SOLID.
- Áp dụng Strategy Pattern cho việc tính phí giao dịch.
- Áp dụng Dependency Injection để giảm sự phụ thuộc giữa các lớp.
- Tách Notification Service khỏi TransferService.
- Tách Core Banking Gateway khỏi nghiệp vụ chuyển tiền.

### Mục tiêu

- Loại bỏ chuỗi if-else phức tạp.
- Tuân thủ Single Responsibility Principle.
- Tuân thủ Open/Closed Principle.
- Dễ mở rộng khi thêm loại giao dịch mới.

---

# Prompt Chain

## Prompt 1

### Prompt

```text
Phân tích đoạn mã TransferService dưới đây.

Yêu cầu:

- Chỉ ra Code Smell.
- Phân tích các nguyên lý SOLID đang bị vi phạm.
- Chưa viết code.
```

### AI trả lời

AI xác định:

- Long Method
- If-Else Chain
- Hard Code Business Rule

Vi phạm:

- SRP
- OCP
- DIP

---

## Prompt 2

### Prompt

```text
Refactor phần tính phí bằng Strategy Pattern.

Giữ nguyên nghiệp vụ.
Không sửa logic.
```

### AI trả lời

AI tạo:

- FeeStrategy
- InternalFeeStrategy
- NapasFeeStrategy
- SwiftFeeStrategy

---

## Prompt 3

### Prompt

```text
Tiếp tục refactor.

Tách chức năng gửi OTP khỏi TransferService.

Áp dụng Interface.
```

### AI trả lời

AI tạo:

- NotificationService
- EmailNotificationService

---

## Prompt 4

### Prompt

```text
Tiếp tục refactor.

Tách chức năng đồng bộ Core Banking thành Service độc lập.
```

### AI trả lời

AI tạo:

- CoreBankingGateway
- CoreBankingApi

---

## Prompt 5

### Prompt

```text
Refactor lại TransferService sử dụng các interface đã tạo.

Giữ nguyên chữ ký hàm.
```

### AI trả lời

TransferService chỉ còn:

- kiểm tra số dư
- tính phí
- trừ tiền
- gọi Notification
- gọi Core Banking

---

## Phân tích lỗi AI

Ở lần sinh code đầu tiên, AI vẫn sử dụng switch trong FeeStrategyFactory.

Điều này hoạt động đúng nhưng chưa tận dụng Dependency Injection của Spring.

Sau khi xem xét, tôi giữ FeeStrategyFactory để phù hợp phạm vi bài tập, tuy nhiên trong dự án thực tế tôi sẽ sử dụng Spring Bean để inject các Strategy nhằm tuân thủ Dependency Inversion Principle tốt hơn.

---

## Kết quả

TransferService sau Refactoring:

- Tuân thủ SOLID.
- Dễ mở rộng.
- Giảm phụ thuộc.
- Tách rõ nghiệp vụ và dịch vụ phụ trợ.

---

# PHẦN 2: DEBUG SPRING SECURITY

## Mục tiêu kỹ thuật

### Giải pháp lựa chọn

- Spring Security
- AccessDeniedHandler
- ExceptionTranslationFilter
- JSON Response thống nhất

### Mục tiêu

- Không còn HTTP 500.
- Trả về HTTP 403.
- Xử lý lỗi tập trung.
- Không sử dụng try-catch trong Filter.

---

# Prompt Chain

## Prompt 1

### Prompt

```text
Phân tích Stack Trace.

Xác định:

- Exception Type
- Root Cause
- Error Location

Chưa sửa code.
```

### AI trả lời

Root Cause:

AccessDeniedException được throw trong JwtAuthenticationFilter.

Không có thành phần xử lý nên server trả HTTP 500.

---

## Prompt 2

### Prompt

```text
Giải thích luồng hoạt động của Spring Security Filter Chain.

Tập trung vào ExceptionTranslationFilter.
```

### AI trả lời

AI giải thích:

- JwtAuthenticationFilter
- ExceptionTranslationFilter
- AccessDeniedHandler

đóng vai trò xử lý AccessDeniedException.

---

## Prompt 3

### Prompt

```text
Thiết kế giải pháp xử lý lỗi tập trung.

Yêu cầu:

- HTTP 403
- JSON Response
- Không dùng try-catch.
```

### AI trả lời

AI tạo:

- ErrorResponse
- CustomAccessDeniedHandler

---

## Prompt 4

### Prompt

```text
Cập nhật SecurityConfig.

Đăng ký AccessDeniedHandler.
```

### AI trả lời

AI cấu hình:

exceptionHandling()

.accessDeniedHandler()

---

## Phân tích lỗi AI

Ở lần sinh code đầu tiên, AI đề xuất dùng try-catch trong JwtAuthenticationFilter để trả về HTTP 403.

Giải pháp này tuy chạy được nhưng không đúng kiến trúc của Spring Security.

Tôi thay thế bằng AccessDeniedHandler kết hợp ExceptionTranslationFilter.

Nhờ đó toàn bộ lỗi phân quyền được xử lý tập trung và trả về JSON thống nhất.

---

## Kết quả

Backend trả về:

```json
{
    "error":"FORBIDDEN",
    "message":"Admin role required"
}
```

HTTP Status:

403 Forbidden

---

# PHẦN 3: PHÂN TÍCH HỆ THỐNG

## Mục tiêu kỹ thuật

### Giải pháp lựa chọn

- Spring Boot
- PostgreSQL
- Redis
- Kafka
- Spring Security
- Mermaid ERD

### Mục tiêu

- Thiết kế hệ thống mở rộng.
- Đảm bảo ACID.
- Hỗ trợ Fraud Detection.
- Có khả năng triển khai Microservices.

---

# Prompt Chain

## Prompt 1

### Prompt

```text
Đề xuất Tech Stack phù hợp cho hệ thống ngân hàng số.

Giải thích lý do chọn từng công nghệ.
```

### AI trả lời

AI đề xuất:

- Spring Boot
- PostgreSQL
- Kafka
- Redis
- JWT
- ELK
- Prometheus

---

## Prompt 2

### Prompt

```text
Phân tích nghiệp vụ.

Xác định Entity.

Liệt kê:

- PK
- FK
- Relationship
```

### AI trả lời

AI xác định:

- User
- Customer
- Account
- Transaction
- SavingAccount
- InterestPolicy
- FeePolicy
- Device
- FraudAlert
- Notification

---

## Prompt 3

### Prompt

```text
Sinh mã Mermaid ERD.

Có:

PK

FK

Cardinality

Có thể render trực tiếp.
```

### AI trả lời

AI sinh Mermaid ERD.

Tôi render thành:

docs/erd_diagram.png

---

## Phân tích lỗi AI

Ở lần sinh đầu tiên, AI chưa đề xuất Entity Device.

Trong khi yêu cầu hệ thống có Fraud Detection dựa trên vị trí đăng nhập.

Tôi bổ sung:

- Device

và liên kết với Customer.

Điều này giúp hệ thống lưu lịch sử thiết bị đăng nhập để phát hiện giao dịch bất thường.

---

## Kết quả

Hoàn thành:

- Tech Stack.
- Entity Analysis.
- ERD.
- Mermaid Diagram.
- ERD PNG.

---

# KẾT LUẬN

Trong quá trình thực hiện Hackathon, AI được sử dụng như một công cụ hỗ trợ phân tích, thiết kế và sinh mã nguồn.

Tuy nhiên, tôi luôn đánh giá lại kết quả AI trả về, xác định các điểm chưa tối ưu và điều chỉnh để phù hợp với yêu cầu nghiệp vụ cũng như các nguyên tắc thiết kế phần mềm.

Qua bài làm này tôi đã:

- Refactor hệ thống theo SOLID.
- Debug Spring Security đúng kiến trúc.
- Thiết kế cơ sở dữ liệu bằng AI.
- Xây dựng Prompt Chain theo từng bước.
- Phân tích và khắc phục các đề xuất chưa tối ưu của AI.
