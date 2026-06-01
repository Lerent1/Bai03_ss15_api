# Phần 1: Phân tích logic

## Tại sao có thể truy cập `/products` mà không cần đăng nhập?

Nguyên nhân là do ứng dụng Spring Boot hiện tại chưa được tích hợp Spring Security.

Controller hiện tại:
```java
@RestController
public class ProductController {

    @GetMapping("/products")
    public List<String> getAllProducts() {
        return Arrays.asList("Laptop Thinkpad", "Mouse Logitech", "Keyboard Akko"
        );
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to SmartRetail Hub!";
    }
}
```

Khi người dùng gửi request tới:
```http
GET /products
```

Spring Boot sẽ chuyển request trực tiếp đến phương thức:
```java
getAllProducts();
```

và trả về dữ liệu mà không thực hiện bất kỳ bước kiểm tra xác thực nào.

---

## Nguyên nhân gốc rễ
Project hiện tại chưa thêm dependency:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
```

Do đó:
- Không có Security Filter Chain.
- Không có cơ chế đăng nhập.
- Không có kiểm tra xác thực người dùng.
- Không có phân quyền truy cập.

Mọi request đều được phép truy cập công khai.

---

## Rủi ro bảo mật
Điều này có thể dẫn đến:
- Rò rỉ dữ liệu sản phẩm.
- Truy cập trái phép vào thông tin kho hàng.
- Khó kiểm soát người dùng truy cập hệ thống.