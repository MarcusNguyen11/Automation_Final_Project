Dự án final project automation test sử dụng **Selenium WebDriver + TestNG + Gradle** theo mô hình **Page Object Model (POM)**.
Đề tài: Test trang web đặt phòng
Framework được thiết kế để:
- Tái sử dụng code tốt
- Dễ bảo trì và mở rộng
- Hỗ trợ data-driven testing (Excel)
- Tích hợp report + screenshot khi fail

---

Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Gradle
- Log4j2 (logging)
- Extent Report (report test)
- Apache POI (đọc file Excel)

Framework hiện đang cover các chức năng:

- Login
- Logout
- Register
- Search
- Payment
- Modify User Information

Report & Logs
 
Extent Report: sau khi run sẽ generate report HTML 

Screenshot khi fail: test-output/screenshots/ 

Log file: test-output/automation.log

Data-Driven Testing

Dữ liệu test được lưu tại: src/test/resources/DataTest

Được đọc bằng class: ExcelUtils.java