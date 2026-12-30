# UI Automation cho trang đặt phòng khách sạn

Bài tập tuần 4, SDET Talent 2026. Kiểm thử tự động qua giao diện cho luồng đặt phòng của trang demo [automationintesting.online](https://automationintesting.online).

Công cụ: Gauge, Java 17, Selenium 4, Maven, Chrome.

## Phạm vi kiểm thử

Mỗi file spec là một kết quả mong đợi, mỗi scenario trong file là một tình huống dẫn đến kết quả đó. Mã UI-xx là mã trong test design, tra theo bảng dưới.

| File spec | Mã | Scenario |
|---|---|---|
| Đặt phòng thành công (`booking_success.spec`) | UI-01 | Khi thông tin hợp lệ |
| Đặt phòng thành công (`booking_success.spec`) | UI-02 | Khi độ dài đúng bằng giới hạn |
| Đặt phòng thành công (`booking_success.spec`) | UI-05 | Khi sửa thông tin sai rồi gửi lại |
| Đặt phòng thành công (`booking_success.spec`) | UI-08 | Khi bấm gửi nhiều lần, chỉ tạo một booking |
| Đặt phòng thành công (`booking_success.spec`) | UI-10 | Khi liền ngày với khách khác |
| Đặt phòng thất bại (`booking_fail.spec`) | UI-03 | Khi để trống thông tin khách |
| Đặt phòng thất bại (`booking_fail.spec`) | UI-04 | Khi thông tin khách không hợp lệ |
| Đặt phòng thất bại (`booking_fail.spec`) | UI-09 | Khi phòng vừa được khách khác đặt |
| Đặt phòng thất bại (`booking_fail.spec`) | UI-11 | Khi ngày trả không sau ngày nhận |
| Không tạo booking khi khách hủy (`booking_cancel.spec`) | UI-06 | Khi khách hủy trước khi gửi |
| Không tạo booking khi khách hủy (`booking_cancel.spec`) | UI-06 | Khi khách hủy sau khi form báo lỗi |
| Hiển thị đúng tổng tiền (`booking_price.spec`) | UI-07 | Khi ở một hoặc nhiều đêm |

Không nằm trong phạm vi: sai method, sai header, sai kiểu JSON và cấu trúc response, vì khách không thao tác được những phần này trên giao diện.

## Kết quả thực thi

Báo cáo đầy đủ ở [`bao-cao/index.html`](bao-cao/index.html) (tải repo về rồi mở bằng trình duyệt).

| Tổng | Pass | Fail |
|---|---|---|
| 12 scenario | 9 (hoặc 8) | 3 (hoặc 4) |

UI-09, UI-10 và UI-11 luôn fail. UI-08 lúc pass lúc fail, nên số lượng có thể lệch một ca giữa các lần chạy.

UI-06 có hai scenario (hủy trước khi gửi, hủy sau khi báo lỗi) nên 11 mã thành 12 scenario. Trong báo cáo, ô "Total scenario" ghi 35 vì Gauge đếm từng dòng dữ liệu, còn ô Passed và Failed đếm theo scenario.

### Các scenario fail do bug của trang web

Tất cả cùng một biểu hiện: web từ chối yêu cầu (API trả 409) nhưng giao diện không báo lỗi mà bị sập, hiện "This page couldn't load".

| Mã | Khi nào xảy ra | Mong đợi | Thực tế |
|---|---|---|---|
| UI-09 | Khách thứ hai gửi khi phòng vừa bị khách thứ nhất đặt | Form vẫn mở và báo phòng không còn trống | Trang sập |
| UI-10, dòng 2 | Khách sau trả phòng đúng ngày khách trước nhận | Đặt thành công vì không trùng đêm nào | API trả 409, trang sập |
| UI-11 | Ngày trả trùng hoặc trước ngày nhận | Form vẫn mở và báo ngày không hợp lệ | Trang sập |
| UI-08, không phải lần nào cũng xảy ra | Khách bấm gửi hai lần liên tiếp | Hiện Booking Confirmed, chỉ có một booking | Trang sập dù booking đã được tạo |

UI-10 còn cho thấy một bug khác: web coi hai khách liền ngày là trùng lịch khi khách sau ở trước, nhưng lại cho đặt khi khách sau ở ngay sau.

UI-08 không ổn định vì bấm hai lần sẽ gửi hai yêu cầu, một nhận 201 và một nhận 409. Nếu 409 về trước thì trang sập, nếu 201 về trước thì trang hiện đúng. Thử riêng 10 lần thì 3 lần sập, đều là 409 về trước. Đây là bug của web, không phải do test chờ chưa đủ.

Kết quả mong đợi được giữ nguyên theo test design, không sửa test cho pass. Bốn scenario này có tag `known-bug`.

## Cài đặt trên Windows

1. Cài **JDK 17** trở lên, **Maven** và **Google Chrome**.
2. Cài **Gauge**: tải và chạy [gauge-1.6.44-windows.x86_64.exe](https://github.com/getgauge/gauge/releases/tag/v1.6.44).
3. Mở terminal mới, cài plugin:

   ```
   gauge install java
   gauge install html-report
   ```

4. Kiểm tra, cả ba lệnh đều phải hiện phiên bản:

   ```
   java -version
   mvn -v
   gauge version
   ```

Không cần tải ChromeDriver, Selenium tự tải bản khớp với Chrome trên máy.

Đặt project ở đường dẫn không có dấu và khoảng trắng, ví dụ `D:\booking-ui-automation`.

## Chạy test

Chạy trong thư mục chứa `pom.xml`:

| Mục đích | Lệnh |
|---|---|
| Chạy tất cả | `mvn test` |
| Chạy nhanh các luồng chính (UI-01, UI-07) | `mvn test "-Dtags=smoke"` |
| Chạy các ca đặt phòng thành công | `mvn test "-Dtags=success"` |
| Chạy các ca đặt phòng thất bại | `mvn test "-Dtags=fail"` |
| Bỏ qua các ca đang vướng bug | `mvn test "-Dtags=!known-bug"` |
| Chạy một file spec | `mvn test "-Dspecs=specs/booking_fail.spec"` |
| Chạy một scenario | `mvn test "-Dspecs=specs/booking_success.spec:5"`, số 5 là số dòng có tên scenario |
| Chạy ẩn, không mở Chrome | `mvn test "-Denv=headless"` |

### Quy tắc đặt tag

Tag là nhãn nhóm, dùng để chọn nhiều scenario cùng loại khi chạy. Tag ở đầu file áp dụng cho mọi scenario trong file, tag ở scenario chỉ gắn khi scenario đó khác các scenario còn lại.

| Vị trí | Tag | Ý nghĩa |
|---|---|---|
| Spec | `ui`, `booking` | Loại test và module |
| Spec | `success`, `fail`, `cancel` | Kết quả của nhóm scenario |
| Scenario | `smoke` | Luồng chính, chạy nhanh để biết trang còn dùng được |
| Scenario | `known-bug` | Đang fail hoặc không ổn định do bug của web |

Báo cáo sau mỗi lần chạy: mở `reports/html-report/index.html` bằng trình duyệt. Bước nào fail sẽ có ảnh chụp trang web lúc đó.

## Cấu trúc mã nguồn

```
specs/                          Test scenario, mỗi dòng * là một bước nghiệp vụ
  concepts/
    booking_form.cpt            Hành động của khách: mở trang, nhập thông tin, gửi, hủy
    booking_verify.cpt          Kiểm tra kết quả: thành công, bị từ chối, bảng giá
env/                            Cấu hình: địa chỉ web, thời gian chờ, chạy ẩn
src/test/java/booking/
  steps/ActionSteps             Step thao tác nhỏ: mở, bấm, nhập, chờ
  steps/VerificationSteps       Step kiểm tra thứ đang hiện trên trang
  steps/CalendarSteps           Step chọn ngày trống, tính ngày, kiểm tra lịch phòng
  pages/                        Locator và cách thao tác trên trang, trên lịch
  support/                      Cấu hình, biến :SC_, tìm ngày còn trống
  driver/                       Mở, đóng Chrome và chụp ảnh khi fail
bao-cao/                        Báo cáo của lần chạy nộp bài
```

### Ba tầng: scenario, concept, step

| Tầng | Trả lời câu hỏi | Ví dụ |
|---|---|---|
| Scenario (`.spec`) | Khách làm gì? | `nhập thông tin khách tên "Minh" họ "Nguyen" ...` |
| Concept (`.cpt`) | Bước đó gồm những thao tác nào? | `nhập ô "Firstname" bằng <tên>`, `nhập ô "Lastname" bằng <họ>`, ... |
| Step (Java) | Thao tác đó chạy bằng code gì? | Selenium tìm ô, xóa giá trị cũ rồi nhập |

Một bước nghiệp vụ là một concept, dữ liệu truyền vào qua tham số `<...>`. Khi giao diện đổi, sửa trong file concept, các scenario giữ nguyên.

Cụm bước lặp lại ở nhiều scenario được gom thành concept lớn hơn, dùng lại các concept nhỏ:

| Concept | Gồm |
|---|---|
| `mở form đặt phòng <phòng> từ ... đến ...` | Mở trang phòng, mở form |
| `gửi yêu cầu đặt phòng cho khách tên ...` | Nhập thông tin khách, gửi |
| `đặt thành công phòng ... cho khách ...` | Mở form, gửi, kiểm tra thành công. Dùng để tạo sẵn booking của khách khác |
| `kiểm tra booking phòng ... đã được tạo` | Trang báo thành công, lịch hiện đã có khách |
| `kiểm tra form trống khi mở lại` | Mở lại form, bốn ô đều trống |

Tên bắt đầu bằng `:SC_`, ví dụ `:SC_ngayNhan`, là biến lưu ngày đã chọn, chỉ dùng trong một scenario.

## Vì sao chạy lại được nhiều lần

- Trang web dùng chung với người khác, nên mỗi scenario chọn ngẫu nhiên một khoảng ngày rồi xem lịch để chắc là phòng còn trống. Đêm của ngày trả cũng phải trống, để bug ở UI-10 không làm các scenario khác fail theo. Khoảng ngày đã dùng được ghi trong báo cáo.
- Mỗi scenario mở Chrome mới, không dùng lại dữ liệu của scenario khác.
- Code chờ đến khi element sẵn sàng (explicit wait), không dùng `Thread.sleep`.

Lưu ý: chạy test sẽ tạo booking thật trên trang demo. Dữ liệu khách trong bài đều là giả.
