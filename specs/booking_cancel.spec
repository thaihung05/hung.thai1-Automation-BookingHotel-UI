# Không tạo booking

tags: ui, booking, cancel

## Khi khách hủy trước khi gửi

* chọn "2" đêm còn trống của phòng "2" và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* mở form đặt phòng "2" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* nhập thông tin khách tên "Minh" họ "Nguyen" email "minh@example.com" điện thoại "09012345678"
* hủy đặt phòng
* kiểm tra form trống khi mở lại
* kiểm tra lịch phòng "2" còn trống từ ":SC_ngayNhan" đến ":SC_ngayTra"

## Khi khách hủy sau khi form báo lỗi

* chọn "2" đêm còn trống của phòng "2" và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* mở form đặt phòng "2" từ ":SC_ngayNhan" đến ":SC_ngayTra"
* gửi yêu cầu đặt phòng cho khách tên "Minh" họ "Nguyen" email "hung@" điện thoại "09012345678"
* kiểm tra đặt phòng bị từ chối với lỗi "must be a well-formed email address"
* hủy đặt phòng
* kiểm tra form trống khi mở lại
* kiểm tra không có thông báo lỗi
* kiểm tra lịch phòng "2" còn trống từ ":SC_ngayNhan" đến ":SC_ngayTra"

___
* xóa các booking do scenario vừa tạo
