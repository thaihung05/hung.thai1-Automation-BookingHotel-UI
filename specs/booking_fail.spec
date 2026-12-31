# Đặt phòng thất bại

tags: ui, booking, fail

## Khi để trống thông tin khách

   |để trống  |tên |họ    |email           |điện thoại |
   |----------|----|------|----------------|-----------|
   |tên       |    |Nguyen|minh@example.com|09012345678|
   |họ        |Minh|      |minh@example.com|09012345678|
   |email     |Minh|Nguyen|                |09012345678|
   |điện thoại|Minh|Nguyen|minh@example.com|           |
   |cả bốn ô  |    |      |                |           |

* chọn "2" đêm còn trống của phòng "1" và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* mở form đặt phòng "1" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* gửi yêu cầu đặt phòng cho khách tên <tên> họ <họ> email <email> điện thoại <điện thoại>
* kiểm tra đặt phòng bị từ chối
* kiểm tra form đang có tên <tên> họ <họ> email <email> điện thoại <điện thoại>
* kiểm tra lịch phòng "1" còn trống từ ":SC_ngayNhan" đến ":SC_ngayTra"

## Khi thông tin khách không hợp lệ

   |ghi chú              |tên                |họ                             |email                |điện thoại            |lỗi                                |
   |---------------------|-------------------|-------------------------------|---------------------|----------------------|-----------------------------------|
   |tên 2 ký tự          |Mi                 |Nguyen                         |minh@example.com     |09012345678           |size must be between 3 and 18      |
   |tên 19 ký tự         |Minhminhminhminhmin|Nguyen                         |minh@example.com     |09012345678           |size must be between 3 and 18      |
   |họ 2 ký tự           |Minh               |Ng                             |minh@example.com     |09012345678           |size must be between 3 and 30      |
   |họ 31 ký tự          |Minh               |NguyenNguyenNguyenNguyenNguyenn|minh@example.com     |09012345678           |size must be between 3 and 30      |
   |điện thoại 10 ký tự  |Minh               |Nguyen                         |minh@example.com     |0901234567            |size must be between 11 and 21     |
   |điện thoại 22 ký tự  |Minh               |Nguyen                         |minh@example.com     |0901234567890123456789|size must be between 11 and 21     |
   |email thiếu @        |Minh               |Nguyen                         |hung.example.com     |09012345678           |must be a well-formed email address|
   |email thiếu tên      |Minh               |Nguyen                         |@example.com         |09012345678           |must be a well-formed email address|
   |email thiếu tên miền |Minh               |Nguyen                         |hung@                |09012345678           |must be a well-formed email address|
   |email có hai @       |Minh               |Nguyen                         |hung@@example.com    |09012345678           |must be a well-formed email address|
   |email có khoảng trắng|Minh               |Nguyen                         |hung thai@example.com|09012345678           |must be a well-formed email address|

* chọn "2" đêm còn trống của phòng "1" và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* mở form đặt phòng "1" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* gửi yêu cầu đặt phòng cho khách tên <tên> họ <họ> email <email> điện thoại <điện thoại>
* kiểm tra đặt phòng bị từ chối với lỗi <lỗi>
* kiểm tra form đang có tên <tên> họ <họ> email <email> điện thoại <điện thoại>
* kiểm tra lịch phòng "1" còn trống từ ":SC_ngayNhan" đến ":SC_ngayTra"

## Khi phòng vừa được khách khác đặt

tags: known-bug

* chọn "2" đêm còn trống của phòng "3" và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* mở form đặt phòng "3" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* mở tab mới
* mở form đặt phòng "3" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* chuyển sang tab "1"
* gửi yêu cầu đặt phòng cho khách tên "Minh" họ "Nguyen" email "minh@example.com" điện thoại "09012345678"
* kiểm tra đặt phòng thành công từ ":SC_ngayNhan" đến ":SC_ngayTra"
* chuyển sang tab "2"
* gửi yêu cầu đặt phòng cho khách tên "Lan" họ "Tran" email "lan@example.com" điện thoại "09087654321"
* kiểm tra đặt phòng bị từ chối
* kiểm tra lịch phòng "3" đã có khách từ ":SC_ngayNhan" đến ":SC_ngayTra"

## Khi ngày trả không sau ngày nhận

tags: known-bug

   |ghi chú                     |số ngày|
   |----------------------------|-------|
   |trả trùng ngày nhận         |0      |
   |trả trước ngày nhận một ngày|-1     |

* chọn "3" đêm còn trống của phòng "2" và lưu ngày nhận vào ":SC_ngayDau", ngày trả vào ":SC_ngayCuoi"
* tính ngày ":SC_ngayDau" cộng "1" ngày và lưu vào ":SC_ngayNhan"
* tính ngày ":SC_ngayNhan" cộng <số ngày> ngày và lưu vào ":SC_ngayTra"
* mở form đặt phòng "2" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* gửi yêu cầu đặt phòng cho khách tên "Minh" họ "Nguyen" email "minh@example.com" điện thoại "09012345678"
* kiểm tra đặt phòng bị từ chối
* kiểm tra lịch phòng "2" còn trống từ ":SC_ngayDau" đến ":SC_ngayCuoi"

___
* xóa các booking do scenario vừa tạo
