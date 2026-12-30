# Hiển thị đúng tổng tiền

tags: ui, booking

## Khi ở một hoặc nhiều đêm

tags: smoke

Tổng tiền = giá một đêm x số đêm + phí dọn phòng + phí dịch vụ.
Giá một đêm lấy theo giá đang hiện trên trang.

   |phòng|số đêm|
   |-----|------|
   |2    |1     |
   |1    |2     |

* chọn <số đêm> đêm còn trống của phòng <phòng> và lưu ngày nhận vào ":SC_ngayNhan", ngày trả vào ":SC_ngayTra"
* mở trang phòng <phòng> từ ":SC_ngayNhan" đến ":SC_ngayTra"
* kiểm tra bảng giá <số đêm> đêm với phí dọn phòng "25" và phí dịch vụ "15"
