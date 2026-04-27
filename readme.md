## Phần 1 - Phân tích logic

### Sai sót 1: Thiếu điều kiện kiểm tra còn hàng (stockQuantity > 0)

* Nghiệp vụ yêu cầu chỉ lấy sản phẩm còn hàng
* Nhưng method không có điều kiện liên quan đến `stockQuantity`
  → Dẫn đến việc trả về cả sản phẩm đã hết hàng

Ví dụ test:

| category   | price     | stockQuantity |
|------------|-----------|---------------|
| Điện thoại | 9,000,000 | 0             |

Gọi:

```java
findByCategoryAndPriceLessThan("Điện thoại",10000000.0);
```

Kết quả: vẫn trả về sản phẩm này
Trong khi thực tế sản phẩm đã hết hàng → sai với nghiệp vụ

---

### Sai sót 2: Dùng `LessThan` (<) thay vì `LessThanEqual` (<=)

* Nghiệp vụ yêu cầu: giá ≤ maxPrice
* Nhưng method dùng `LessThan` nên chỉ lấy giá < maxPrice
  → Bỏ sót các sản phẩm có giá đúng bằng maxPrice

Ví dụ test:

| category   | price      | stockQuantity |
|------------|------------|---------------|
| Điện thoại | 10,000,000 | 10            |

Gọi:

```java
findByCategoryAndPriceLessThan("Điện thoại",10000000.0);
```

Kết quả: không trả về sản phẩm này
Trong khi sản phẩm hoàn toàn hợp lệ → sai với nghiệp vụ

---

## Kết luận

Hai lỗi chính:

* Thiếu điều kiện `stockQuantity > 0`
* Dùng sai toán tử so sánh giá (`<` thay vì `<=`)

Dẫn đến việc trả về dữ liệu không đúng với yêu cầu hệ thống.
