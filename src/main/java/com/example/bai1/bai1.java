package com.example.bai1;

public class bai1 {
}
//PHẦN 1 – TẠI SAO BỊ LỖI
//❗ 1. Lọt khoảng trắng vào DB
//
//Code hiện tại:
//
//@NotNull(message = "Địa chỉ không được thiếu")
//private String detailedAddress;
//
//👉 Vấn đề:
//
//@NotNull chỉ check:
//≠ null ✔
//
//❌ Nhưng:
//
//"   " (toàn space) → vẫn ≠ null → PASS
//
//➡ Nên:
//
//User bấm space → vẫn lưu DB → sai nghiệp vụ
//❗ 2. Postman gây lỗi 500
//
//Controller hiện tại:
//
//@PostMapping("/update")
//public ResponseEntity<String> updateAddress(@RequestBody AddressDto addressDto)
//
//👉 Vấn đề:
//
//❌ Không có @Valid
//
//➡ Không kích hoạt validation
//
//❌ Không có xử lý lỗi
//
//➡ Nếu dữ liệu:
//
//null
//sai format
//→ có thể gây exception → 500 Internal Server Error
//❌ Backend không validate
//
//➡ Hacker dùng Postman:
//
//{
//  "receiverName": "   ",
//  "detailedAddress": "   "
//}
//
//➡ Vẫn pass → hệ thống hỏng



// phan 2 sua code
//sua dto
// import jakarta.validation.constraints.NotBlank;
//
//public class AddressDto {
//
//    @NotBlank(message = "Tên người nhận không được để trống")
//    private String receiverName;
//
//    @NotBlank(message = "Địa chỉ không được để trống")
//    private String detailedAddress;
//
//    // getters, setters
//}
//@NotBlank thì gia tri null ,"" ," " deu khong cho qua
//
//import jakarta.validation.Valid;
//import org.springframework.validation.BindingResult;
//
//@PostMapping("/update")
//public ResponseEntity<?> updateAddress(
//        @Valid @RequestBody AddressDto addressDto,
//        BindingResult result
//) {
//
//    // ❗ Nếu có lỗi → trả về 400
//    if (result.hasErrors()) {
//        return ResponseEntity.badRequest().body(result.getAllErrors());
//    }
//
//    // Logic lưu DB
//    return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
//}
