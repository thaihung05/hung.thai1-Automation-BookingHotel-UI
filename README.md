# UI Automation cho trang đặt phòng khách sạn

Bài tập tuần 4, SDET Talent 2026. Kiểm thử tự động qua giao diện cho luồng đặt phòng của trang demo [automationintesting.online](https://automationintesting.online).

Công cụ: Gauge, Java 17, Selenium 4, Maven, Chrome.

## Phạm vi kiểm thử

| File spec | Scenario |
|---|---|
| Đặt phòng thành công (`booking_success.spec`) | Khi thông tin hợp lệ |
| Đặt phòng thành công (`booking_success.spec`) | Khi chọn ngày và phòng từ trang chủ |
| Đặt phòng thành công (`booking_success.spec`) | Khi độ dài đúng bằng giới hạn |
| Đặt phòng thành công (`booking_success.spec`) | Khi sửa thông tin sai rồi gửi lại |
| Đặt phòng thành công (`booking_success.spec`) | Khi bấm gửi nhiều lần, chỉ tạo một booking |
| Đặt phòng thành công (`booking_success.spec`) | Khi liền ngày với khách khác |
| Đặt phòng thất bại (`booking_fail.spec`) | Khi để trống thông tin khách |
| Đặt phòng thất bại (`booking_fail.spec`) | Khi thông tin khách không hợp lệ |
| Đặt phòng thất bại (`booking_fail.spec`) | Khi phòng vừa được khách khác đặt |
| Đặt phòng thất bại (`booking_fail.spec`) | Khi ngày trả không sau ngày nhận |
| Không tạo booking (`booking_cancel.spec`) | Khi khách hủy trước khi gửi |
| Không tạo booking (`booking_cancel.spec`) | Khi khách hủy sau khi form báo lỗi |
| Hiển thị đúng tổng tiền (`booking_price.spec`) | Khi ở một hoặc nhiều đêm |
| Không hiển thị phòng (`booking_search.spec`) | Khi tìm theo ngày trùng với khách khác |

## Kết quả thực thi

Báo cáo đầy đủ ở [`bao-cao/index.html`](bao-cao/index.html).

| Tổng | Pass | Fail |
|---|---|---|
| 14 scenario | 9 | 5 |

5 scenario fail đều do bug của trang web:

- **4 scenario luôn fail.**
- **1 scenario flaky:** "Khi bấm gửi nhiều lần, chỉ tạo một booking". Flaky nghĩa là cùng một test, code không đổi, nhưng lần pass lần fail. Trong lần chạy này scenario này fail.

Trong báo cáo, ô "Total scenario" ghi 38 vì Gauge đếm từng dòng dữ liệu, còn ô Passed và Failed đếm theo scenario.

### Các scenario fail do bug của trang web

| Scenario | Loại | Khi nào xảy ra | Mong đợi | Thực tế |
|---|---|---|---|---|
| `booking_fail.spec`: Khi phòng vừa được khách khác đặt | Luôn fail | Khách thứ hai gửi khi phòng vừa bị khách thứ nhất đặt | Form vẫn mở và báo phòng không còn trống | Trang sập |
| `booking_fail.spec`: Khi ngày trả không sau ngày nhận | Luôn fail | Ngày trả trùng hoặc trước ngày nhận | Form vẫn mở và báo ngày không hợp lệ | Trang sập |
| `booking_success.spec`: Khi liền ngày với khách khác, dòng 2 | Luôn fail | Khách sau trả phòng đúng ngày khách trước nhận | Đặt thành công vì không trùng đêm nào | API trả 409, trang sập |
| `booking_success.spec`: Khi bấm gửi nhiều lần, chỉ tạo một booking | Flaky | Khách bấm gửi hai lần liên tiếp | Hiện Booking Confirmed, chỉ có một booking | Trang sập dù booking đã được tạo |
| `booking_search.spec`: Khi tìm theo ngày trùng với khách khác, dòng 2 | Luôn fail | Khoảng ngày tìm chỉ trùng một phần với booking đã có | Phòng không có trong danh sách | Phòng vẫn hiện trong danh sách |

**Trang bị sập:** bốn scenario đầu có cùng biểu hiện. Web từ chối yêu cầu (API trả 409) nhưng giao diện không báo lỗi mà hiện "This page couldn't load".

**Khi liền ngày với khách khác:** web coi hai khách liền ngày là trùng lịch khi khách sau ở trước, nhưng lại cho đặt khi khách sau ở ngay sau.

**Khi bấm gửi nhiều lần (flaky):** bấm hai lần sẽ gửi hai yêu cầu, một nhận 201 và một nhận 409. Nếu 409 về trước thì trang sập và test fail, nếu 201 về trước thì trang hiện đúng và test pass. Thử riêng 10 lần thì 3 lần sập, đều là 409 về trước. Đây là bug của web, không phải do test chờ chưa đủ.

**Khi tìm theo ngày trùng với khách khác:** khi thử các kiểu trùng, web chỉ ẩn phòng nếu cả booking nằm trọn trong khoảng ngày tìm. Trùng một phần ở đầu hoặc ở cuối thì phòng vẫn hiện.

Kết quả mong đợi được giữ nguyên theo test design, không sửa test cho pass. Năm scenario này có tag `known-bug`.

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
| Chạy nhanh các luồng chính | `mvn test "-Dtags=smoke"` |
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
| Spec | `success`, `fail`, `cancel`, `search` | Kết quả của nhóm scenario |
| Scenario | `smoke` | Luồng chính, chạy nhanh để biết trang còn dùng được |
| Scenario | `known-bug` | Luôn fail hoặc flaky do bug của web |

Báo cáo sau mỗi lần chạy: mở `reports/html-report/index.html` bằng trình duyệt. Bước nào fail sẽ có ảnh chụp trang web lúc đó.

## Cấu trúc mã nguồn

```
concept/
  booking_form.cpt              Hành động của khách: tìm phòng, mở trang, nhập thông tin, gửi, hủy
  booking_verify.cpt            Kiểm tra kết quả: thành công, bị từ chối, bảng giá
specs/                          Test scenario, mỗi dòng * là một bước nghiệp vụ
env/                            Cấu hình: địa chỉ web, thời gian chờ, chạy ẩn
src/test/java/booking/
  steps/ActionSteps             Step thao tác nhỏ: mở, bấm, nhập, chờ
  steps/VerificationSteps       Step kiểm tra thứ đang hiện trên trang
  steps/CalendarSteps           Step chọn ngày trống, tính ngày, kiểm tra lịch phòng
  steps/TeardownSteps           Step xóa booking sau mỗi scenario
  pages/                        Locator và cách thao tác trên trang, trên lịch
  support/                      Cấu hình, biến :SC_, tìm ngày còn trống, gọi API để xóa booking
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
| `tìm phòng trống từ ... đến ...` | Mở trang chủ, nhập ngày nhận và ngày trả, bấm Check Availability |
| `mở form đặt phòng <phòng> từ ... đến ...` | Mở trang phòng, mở form |
| `gửi yêu cầu đặt phòng cho khách tên ...` | Nhập thông tin khách, gửi |
| `đặt thành công phòng ... cho khách ...` | Mở form, gửi, kiểm tra thành công. Dùng để tạo sẵn booking của khách khác |
| `kiểm tra booking phòng ... đã được tạo` | Trang báo thành công, lịch hiện đã có khách |
| `kiểm tra form trống khi mở lại` | Mở lại form, bốn ô đều trống |

Tên bắt đầu bằng `:SC_`, ví dụ `:SC_ngayNhan`, là biến lưu ngày đã chọn, chỉ dùng trong một scenario.

## Dọn dữ liệu test (teardown)

Cuối mỗi file spec có thể tạo booking có khối teardown, nằm dưới dòng gạch `___`:

```
___
* xóa các booking do scenario vừa tạo
```

- Gauge chạy khối này sau **mỗi** scenario và sau mỗi dòng dữ liệu, kể cả khi scenario fail.
- Step đăng nhập admin qua API, tìm và xóa booking do scenario vừa tạo. Chỉ xóa booking khớp cả ba: đúng phòng, ngày nằm trong khoảng còn trống mà scenario đã chọn, họ tên là họ tên scenario đã nhập. Booking của người khác không bị đụng tới.
- Dọn không được thì báo cáo ghi dòng "CẢNH BÁO", kết quả pass hoặc fail của scenario không đổi.

Tài khoản admin không để trong repo. Trước khi chạy, tạo file `env/default/admin.properties` (đã có trong `.gitignore`):

```
admin_username = <tên đăng nhập>
admin_password = <mật khẩu>
```

Thiếu file này thì test vẫn chạy bình thường, chỉ không xóa được booking. Dữ liệu khách trong bài đều là giả.
