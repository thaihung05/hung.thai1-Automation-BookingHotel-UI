# Không hiển thị phòng

tags: ui, booking, search

## Khi tìm theo ngày trùng với khách khác

tags: known-bug

Lấy 6 đêm còn trống liền nhau, ngày đầu tiên là ngày 0. Khách trước ở từ ngày 2 đến ngày 4.

   |ghi chú       |tìm từ ngày|tìm đến ngày|
   |--------------|-----------|------------|
   |trùng y hệt   |2          |4           |
   |trùng một phần|3          |5           |

* chọn "6" đêm còn trống của phòng "3" và lưu ngày nhận vào ":SC_ngayDau", ngày trả vào ":SC_ngayCuoi"
* tính ngày ":SC_ngayDau" cộng "2" ngày và lưu vào ":SC_khachTruocNhan"
* tính ngày ":SC_ngayDau" cộng "4" ngày và lưu vào ":SC_khachTruocTra"
* tính ngày ":SC_ngayDau" cộng <tìm từ ngày> ngày và lưu vào ":SC_ngayNhan"
* tính ngày ":SC_ngayDau" cộng <tìm đến ngày> ngày và lưu vào ":SC_ngayTra"
* đặt thành công phòng "3" từ ":SC_khachTruocNhan" đến ":SC_khachTruocTra" cho khách "Tran" "Lan"
* tìm phòng trống từ ":SC_ngayNhan" đến ":SC_ngayTra"
* kiểm tra danh sách không có phòng "3"

___
* xóa các booking do scenario vừa tạo
