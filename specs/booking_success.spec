# Đặt phòng thành công

tags: ui, booking, success

## Khi thông tin hợp lệ

tags: smoke

   |số đêm|
   |------|
   |1     |
   |3     |

* chọn <số đêm> đêm còn trống của phòng "1" và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* mở form đặt phòng "1" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* gửi yêu cầu đặt phòng cho khách tên "Minh" họ "Nguyen" email "minh@example.com" điện thoại "09012345678"
* kiểm tra booking phòng "1" từ ":SC_ngayNhan" đến ":SC_ngayTra" đã được tạo

## Khi chọn ngày và phòng từ trang chủ

tags: smoke

* chọn "2" đêm còn trống của phòng "1" và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* tìm phòng trống từ ":SC_ngayNhan" đến ":SC_ngayTra"
* chọn phòng "1" trong danh sách
* mở form đặt phòng
* gửi yêu cầu đặt phòng cho khách tên "Minh" họ "Nguyen" email "minh@example.com" điện thoại "09012345678"
* kiểm tra booking phòng "1" từ ":SC_ngayNhan" đến ":SC_ngayTra" đã được tạo

## Khi độ dài đúng bằng giới hạn

   |ghi chú            |tên               |họ                            |email           |điện thoại           |
   |-------------------|------------------|------------------------------|----------------|---------------------|
   |tên 3 ký tự        |Min               |Nguyen                        |minh@example.com|09012345678          |
   |tên 18 ký tự       |Minhminhminhminhmi|Nguyen                        |minh@example.com|09012345678          |
   |họ 3 ký tự         |Minh              |Ngo                           |minh@example.com|09012345678          |
   |họ 30 ký tự        |Minh              |NguyenNguyenNguyenNguyenNguyen|minh@example.com|09012345678          |
   |điện thoại 11 ký tự|Minh              |Nguyen                        |minh@example.com|09012345679          |
   |điện thoại 21 ký tự|Minh              |Nguyen                        |minh@example.com|090123456789012345678|

* chọn "1" đêm còn trống của phòng "2" và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* mở form đặt phòng "2" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* gửi yêu cầu đặt phòng cho khách tên <tên> họ <họ> email <email> điện thoại <điện thoại>
* kiểm tra đặt phòng thành công từ ":SC_ngayNhan" đến ":SC_ngayTra"

## Khi sửa thông tin sai rồi gửi lại

* chọn "2" đêm còn trống của phòng "1" và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* mở form đặt phòng "1" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* gửi yêu cầu đặt phòng cho khách tên "Minh" họ "Nguyen" email "hung@" điện thoại "09012345678"
* kiểm tra đặt phòng bị từ chối với lỗi "must be a well-formed email address"
* nhập ô "Email" bằng "hung@example.com"
* gửi yêu cầu đặt phòng
* kiểm tra booking phòng "1" từ ":SC_ngayNhan" đến ":SC_ngayTra" đã được tạo

## Khi bấm gửi nhiều lần, chỉ tạo một booking

tags: known-bug

* chọn "2" đêm còn trống của phòng "3" và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* mở form đặt phòng "3" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* nhập thông tin khách tên "Minh" họ "Nguyen" email "minh@example.com" điện thoại "09012345678"
* gửi yêu cầu đặt phòng hai lần liên tiếp
* kiểm tra booking phòng "3" từ ":SC_ngayNhan" đến ":SC_ngayTra" đã được tạo

## Khi liền ngày với khách khác

tags: known-bug

   |ghi chú                       |khách sau nhận ngày|khách sau trả ngày|
   |------------------------------|-------------------|------------------|
   |nhận đúng ngày khách trước trả|4                  |6                 |
   |trả đúng ngày khách trước nhận|0                  |2                 |

* chọn "6" đêm còn trống của phòng "3" và lưu ngày nhận vào ":SC_ngayDau", ngày trả vào ":SC_ngayCuoi"
* tính ngày ":SC_ngayDau" cộng "2" ngày và lưu vào ":SC_khachTruocNhan"
* tính ngày ":SC_ngayDau" cộng "4" ngày và lưu vào ":SC_khachTruocTra"
* tính ngày ":SC_ngayDau" cộng <khách sau nhận ngày> ngày và lưu vào ":SC_ngayNhan"
* tính ngày ":SC_ngayDau" cộng <khách sau trả ngày> ngày và lưu vào ":SC_ngayTra"
* đặt thành công phòng "3" từ ":SC_khachTruocNhan" đến ":SC_khachTruocTra" cho khách "Tran" "Lan"
* mở form đặt phòng "3" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* gửi yêu cầu đặt phòng cho khách tên "Minh" họ "Nguyen" email "minh@example.com" điện thoại "09012345678"
* kiểm tra booking phòng "3" từ ":SC_ngayNhan" đến ":SC_ngayTra" đã được tạo
* kiểm tra lịch phòng "3" đã có khách từ ":SC_khachTruocNhan" đến ":SC_khachTruocTra"

___
* xóa các booking do scenario vừa tạo
