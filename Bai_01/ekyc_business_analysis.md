# BÀI TẬP 01: Phân tích yêu cầu nghiệp vụ mở tài khoản ngân hàng trực tuyến (eKYC) bằng Prompt
# TÀI LIỆU PHÂN TÍCH NGHIỆP VỤ (BUSINESS ANALYSIS DOCUMENT)
## HỆ THỐNG MỞ TÀI KHOẢN TRỰC TUYẾN TỰ ĐỘNG QUA eKYC - ABC BANK

---

### THÔNG TIN TÀI LIỆU
* **Tên dự án:** Hệ thống mở tài khoản trực tuyến tự động qua định danh điện tử (eKYC Account Opening System)
* **Đơn vị yêu cầu:** Ban Dự án Ngân hàng số - ABC Bank
* **Mã tài liệu:** ABC-BA-eKYC-001
* **Phiên bản:** V1.0
* **Trạng thái:** Sẵn sàng phê duyệt (Ready for Review)
* **Tác giả:** Chuyên viên Phân tích Nghiệp vụ Cao cấp (Senior Business Analyst - FinTech & Digital Banking)

---

### 1. TÁC NHÂN HỆ THỐNG (ACTORS)

Dưới đây là danh sách các tác nhân trực tiếp và gián tiếp tham gia vào hệ thống eKYC mở tài khoản trực tuyến của ABC Bank:

| Tên Tác Nhân (Actor Name) | Vai Trò (Role) | Trách Nhiệm Chi Tiết (Responsibility) |
| :--- | :--- | :--- |
| **Khách hàng** (Customer / User) | Tác nhân chính (Primary Actor) | - Tải ứng dụng Mobile App của ABC Bank.<br>- Nhập thông tin đăng ký cơ bản (SĐT, Email).<br>- Thực hiện chụp ảnh mặt trước/sau của giấy tờ tùy thân (CCCD).<br>- Thực hiện các thao tác xác thực khuôn mặt sinh trắc học (Face Liveness Check).<br>- Xác nhận và hoàn tất đăng ký mở tài khoản. |
| **Hệ thống OCR** (OCR System) | Tác nhân hệ thống hỗ trợ | - Nhận diện ký tự quang học từ ảnh chụp CCCD mặt trước và mặt sau.<br>- Tự động trích xuất các thông tin định danh cá nhân (Số CCCD, Họ tên, Ngày sinh, Địa chỉ...).<br>- Phân tích chất lượng ảnh chụp giấy tờ (mờ, lóa, mất góc, chụp lại từ màn hình khác) và cắt ảnh chân dung trên thẻ CCCD. |
| **Hệ thống Liveness Check** (Liveness Verification) | Tác nhân hệ thống hỗ trợ | - Tiếp nhận luồng video/hình ảnh khuôn mặt trực tiếp của khách hàng qua camera trước.<br>- Áp dụng thuật toán AI để xác định thực thể sống (liveness check), ngăn chặn gian lận giả mạo (spoofing) như dùng ảnh tĩnh, video phát lại hoặc mặt nạ 3D. |
| **Hệ thống So khớp Khuôn mặt** (Face Matching System) | Tác nhân hệ thống hỗ trợ | - Thực hiện so sánh đặc điểm sinh trắc học giữa ảnh chân dung trích xuất từ CCCD và ảnh/video từ bước Face Liveness Check.<br>- Tính toán điểm số tương đồng (Confidence Score) và trả về kết quả đạt/không đạt dựa trên ngưỡng cấu hình. |
| **Hệ thống Quản lý Gian lận & Tuân thủ** (Fraud & AML System) | Tác nhân hệ thống hỗ trợ | - Tự động đối chiếu thông tin khách hàng với cơ sở dữ liệu danh sách đen (Blacklist), danh sách cấm vận phòng chống rửa tiền (AML/PEP).<br>- Kiểm tra tính trùng lặp dữ liệu trong hệ thống của ABC Bank để tránh trường hợp một khách hàng đăng ký nhiều tài khoản trực tuyến bất hợp pháp. |
| **Hệ thống Core Banking** (Core Banking System) | Tác nhân hệ thống hỗ trợ | - Tiếp nhận yêu cầu mở tài khoản tự động từ hệ thống eKYC khi hồ sơ được phê duyệt hoàn toàn.<br>- Khởi tạo mã định danh khách hàng (CIF), số tài khoản thanh toán trực tuyến.<br>- Kích hoạt dịch vụ Ngân hàng số (Mobile Banking) đi kèm. |
| **Kiểm soát viên Hậu kiểm** (Operations/Compliance Officer) | Tác nhân gián tiếp (Internal Auditor) | - Thực hiện hậu kiểm (Post-audit) các hồ sơ eKYC đã mở tự động theo quy định của Ngân hàng Nhà nước.<br>- Giám sát các giao dịch đáng ngờ hoặc xử lý các khiếu nại của khách hàng liên quan đến lỗi hệ thống eKYC.<br>- *Lưu ý: Không can thiệp vào quy trình mở tài khoản thời gian thực (Zero Manual Operation).* |

---

### 2. QUY TRÌNH NGHIỆP VỤ CHI TIẾT (BUSINESS FLOW)

Quy trình nghiệp vụ eKYC mở tài khoản trực tuyến tự động được thiết kế trải qua các bước tuần tự dưới đây nhằm tối ưu hóa trải nghiệm khách hàng và đảm bảo tính an toàn bảo mật tuyệt đối:

| Bước | Tên Bước (Step Name) | Đầu Vào (Input) | Luồng Xử Lý (Processing) | Đầu Ra (Output) |
| :--- | :--- | :--- | :--- | :--- |
| **1** | **Khởi tạo & Xác thực OTP** | - Số điện thoại di động.<br>- Địa chỉ Email cá nhân. | - Khách hàng nhập SĐT và Email trên Mobile App.<br>- Hệ thống kiểm tra định dạng và tính duy nhất của SĐT trên hệ thống.<br>- Hệ thống tạo mã OTP (6 chữ số) gửi qua tin nhắn SMS/Email.<br>- Khách hàng nhập OTP chính xác để xác thực. | - SĐT và Email được xác thực.<br>- Phiên đăng ký eKYC được khởi tạo tạm thời. |
| **2** | **Thu thập ảnh Giấy tờ tùy thân** | - Ảnh chụp trực tiếp mặt trước và mặt sau CCCD. | - Khách hàng đặt thẻ CCCD vào khung hình camera theo hướng dẫn.<br>- Hệ thống tự động kiểm tra chất lượng ảnh (độ sáng, độ nét, độ tương phản) trước khi chụp.<br>- Hệ thống kiểm tra chống gian lận ảnh chụp (không chụp lại màn hình thiết bị khác). | - File ảnh mặt trước và mặt sau của CCCD đạt chất lượng tiêu chuẩn. |
| **3** | **Trích xuất thông tin OCR** | - Ảnh chụp CCCD hợp lệ từ Bước 2. | - Hệ thống OCR nhận diện ký tự quang học và trích xuất dữ liệu.<br>- Tách lấy ảnh chân dung trên thẻ CCCD.<br>- Kiểm tra tính hợp lệ logic của số CCCD (đủ 12 số, mã tỉnh, mã năm sinh hợp lệ).<br>- Điền tự động các thông tin văn bản vào biểu mẫu hiển thị cho khách hàng xác nhận. | - Cấu trúc dữ liệu thông tin cá nhân trích xuất.<br>- Ảnh chân dung cắt ra từ thẻ CCCD.<br>- Mẫu thông tin điền sẵn trên giao diện. |
| **4** | **Kiểm tra Khuôn mặt thực tế (Liveness)** | - Luồng ảnh sinh trắc học trực tiếp từ camera trước của điện thoại. | - Yêu cầu khách hàng thực hiện các cử động khuôn mặt ngẫu nhiên (hoặc quét 3D thụ động).<br>- Thuật toán AI phân tích độ sâu, cử động để xác minh đối tượng trước camera là thực thể sống thực sự. | - Kết quả Liveness Check: Đạt (Genuine) hoặc Không đạt (Spoofing).<br>- Ảnh chụp sinh trắc học sắc nét nhất của khách hàng. |
| **5** | **So khớp khuôn mặt (Face Matching)** | - Ảnh chân dung từ CCCD (Bước 3).<br>- Ảnh sinh trắc học Liveness (Bước 4). | - Hệ thống AI phân tích các điểm mốc sinh trắc học (facial landmarks) trên hai khuôn mặt.<br>- Tính toán tỷ lệ tương đồng (Confidence Score).<br>- Đối chiếu điểm tương đồng với ngưỡng quy định của ngân hàng (Ngưỡng đạt: $\ge 85\%$). | - Tỷ lệ tương đồng sinh trắc học (%).<br>- Trạng thái so khớp: ĐẠT hoặc KHÔNG ĐẠT. |
| **6** | **Xác thực tự động & Kiểm tra tuân thủ** | - Toàn bộ dữ liệu OCR, SĐT, CCCD.<br>- Kết quả Liveness và Face Matching. | - Hệ thống kiểm tra tuổi của khách hàng ($\ge 18$ tuổi).<br>- Truy vấn cơ sở dữ liệu AML/PEP và Blacklist nội bộ của ABC Bank.<br>- Kiểm tra trùng lặp thông tin khách hàng hiện hữu để tránh tạo CIF ảo. | - Quyết định phê duyệt hồ sơ eKYC tự động: ĐỒNG Ý hoặc TỪ CHỐI. |
| **7** | **Khởi tạo Tài khoản tự động** | - Hồ sơ eKYC được phê duyệt ở Bước 6. | - Hệ thống eKYC gọi API Core Banking mở mã khách hàng (CIF).<br>- Tiếp tục gọi API tạo số tài khoản thanh toán trực tuyến.<br>- Tự động đăng ký dịch vụ Digital Banking.<br>- Gửi thông tin đăng nhập tạm thời và hướng dẫn kích hoạt qua SMS/Email. | - Mã CIF và Số tài khoản thanh toán được kích hoạt.<br>- SMS & Email thông báo thành công được gửi tới khách hàng. |

---

### 3. YÊU CẦU CHỨC NĂNG (FUNCTIONAL REQUIREMENTS)

| Mã Yêu Cầu | Chức Năng (Feature) | Mô Tả Nghiệp Vụ Chi Tiết (Description) | Độ Ưu Tiên |
| :--- | :--- | :--- | :--- |
| **FR-01** | Đăng ký & Xác thực OTP | Hệ thống phải cho phép đăng ký số điện thoại/email, tạo mã OTP động có hiệu lực trong 120 giây và thực hiện đối khớp OTP chính xác trước khi chuyển sang bước eKYC. | **High** |
| **FR-02** | Chụp ảnh CCCD thông minh | Hệ thống phải tích hợp camera SDK có khả năng hướng dẫn khách hàng chụp ảnh CCCD góc rộng, tự động phát hiện độ lóa sáng, mờ nét, hoặc mất góc để nhắc nhở người dùng điều chỉnh trước khi bấm chụp. | **High** |
| **FR-03** | Trích xuất ký tự quang học (OCR) | Hệ thống phải tự động nhận diện và trích xuất chính xác 100% các thông tin trên CCCD (Số CCCD, Họ tên, Ngày sinh, Địa chỉ thường trú, Ngày cấp, Nơi cấp, Hạn sử dụng) và tự động cắt ảnh thẻ chân dung. | **High** |
| **FR-04** | Kiểm soát chỉnh sửa thông tin OCR | Hệ thống phải cho phép khách hàng chỉnh sửa các trường thông tin không cốt lõi (như Địa chỉ liên lạc, Nghề nghiệp). Các trường thông tin cốt lõi (Số CCCD, Họ tên, Ngày sinh) khóa không cho sửa; nếu OCR trích xuất sai, bắt buộc khách hàng chụp lại giấy tờ. | **High** |
| **FR-05** | Xác thực Liveness Check | Hệ thống phải bắt buộc khách hàng xác thực khuôn mặt động (Live camera), phân tích các điểm chuyển động sinh trắc học để đảm bảo không sử dụng ảnh chụp lại, video giả mạo hay các công cụ giả lập camera. | **High** |
| **FR-06** | So khớp khuôn mặt AI (Face Match) | Hệ thống phải thực hiện so sánh ảnh chân dung trích xuất từ CCCD với ảnh thu được từ bước Liveness Check, tính toán tỷ lệ phần trăm tương đồng chính xác. | **High** |
| **FR-07** | Tự động kiểm tra tuân thủ & Blacklist | Hệ thống phải thực hiện kết nối thời gian thực đến CSDL danh sách đen (Blacklist), danh sách PEP, AML của ngân hàng để lọc hồ sơ rủi ro cao trước khi phê duyệt mở tài khoản. | **High** |
| **FR-08** | Tự động mở CIF & Tài khoản | Hệ thống eKYC phải tự động kết nối qua API với hệ thống Core Banking để tạo mã CIF và số tài khoản thanh toán cho khách hàng ngay lập tức khi tất cả các kiểm tra eKYC thành công. | **High** |
| **FR-09** | Kích hoạt dịch vụ Ngân hàng số | Hệ thống phải tự động tạo tài khoản dịch vụ Mobile Banking, thiết lập mật khẩu tạm thời hoặc tạo liên kết kích hoạt an toàn cho khách hàng. | **High** |
| **FR-10** | Gửi thông báo thành công | Hệ thống phải gửi thông tin số tài khoản và thông tin đăng nhập tạm thời qua SMS và Email của khách hàng ngay sau khi Core Banking xác nhận tạo thành công. | **High** |
| **FR-11** | Quản lý Quy trình thử lại (Retry Flow) | Khi phát hiện lỗi ở bất kỳ bước nào (OCR lỗi, Face Match không khớp, Liveness thất bại), hệ thống phải hiển thị thông báo lý do rõ ràng (Tiếng Việt) và hướng dẫn khách hàng cách khắc phục để thử lại. | **High** |
| **FR-12** | Lưu trữ hồ sơ định danh điện tử | Hệ thống phải lưu trữ toàn bộ lịch sử giao dịch eKYC bao gồm ảnh CCCD gốc, ảnh chân dung sinh trắc học, điểm số so khớp khuôn mặt, thông tin OCR ban đầu và sau chỉnh sửa để phục vụ hậu kiểm. | **High** |

---

### 4. YÊU CẦU PHI CHỨC NĂNG (NON-FUNCTIONAL REQUIREMENTS)

Để đảm bảo hệ thống vận hành an toàn, ổn định và tuân thủ các quy định khắt khe của ngành ngân hàng, các yêu cầu phi chức năng sau đây cần được áp dụng:

#### 4.1. Security (An ninh bảo mật)
* **Mã hóa dữ liệu:** Toàn bộ dữ liệu truyền tải giữa Mobile App và Máy chủ eKYC/Core Banking bắt buộc phải được mã hóa bằng giao thức HTTPS với chứng chỉ bảo mật TLS 1.3. Dữ liệu lưu trữ trong CSDL (đặc biệt là thông tin định danh cá nhân - PII và ảnh sinh trắc học) phải được mã hóa bằng thuật toán AES-256.
* **Bảo mật Camera SDK:** Ngăn chặn các hành vi can thiệp vào camera ở cấp độ hệ điều hành (Virtual Camera/Camera giả lập) bằng cách tích hợp công nghệ chống giả mạo chữ ký ứng dụng và chống gỡ lỗi (Anti-debugging/Anti-tampering).
* **Kiểm soát quyền truy cập:** Áp dụng mô hình bảo mật Zero Trust; các dịch vụ nội bộ kết nối qua API eKYC phải được xác thực bằng OAuth2 và chữ ký số (HMAC/RSA).

#### 4.2. Performance (Hiệu năng)
* **Thời gian xử lý OCR:** Không quá $2.0\text{ giây}$ cho một yêu cầu trích xuất dữ liệu từ cặp ảnh mặt trước/sau CCCD.
* **Thời gian xử lý sinh trắc học (Liveness + Face Match):** Không quá $3.0\text{ giây}$ từ khi người dùng hoàn thành quét mặt đến khi nhận được kết quả so khớp.
* **Tổng thời gian xử lý eKYC đầu-cuối (End-to-End Latency):** Từ khi người dùng nhấn "Hoàn tất đăng ký" đến khi hệ thống Core Banking hoàn thành mở tài khoản và gửi SMS thông báo phải dưới $15.0\text{ giây}$ (trong điều kiện kết nối mạng đạt chuẩn).

#### 4.3. Availability (Độ khả dụng)
* **Tỷ lệ Uptime:** Cam kết độ sẵn sàng của dịch vụ tối thiểu đạt $99.9\%$ (tương đương thời gian ngừng hoạt động ngoài dự kiến không quá $8.76\text{ giờ}$ trong một năm).
* **Chế độ hoạt động:** Hoạt động liên tục 24/7/365, kể cả ngày nghỉ lễ Tết.
* **Kế hoạch bảo trì:** Việc nâng cấp, bảo trì hệ thống phải được thực hiện vào khung giờ thấp điểm (từ 01:00 AM đến 03:00 AM) và phải thông báo trước cho khách hàng trên ứng dụng tối thiểu 24 giờ.

#### 4.4. Reliability (Độ tin cậy)
* **Tỷ lệ lỗi hệ thống (System Error Rate):** Nhỏ hơn $0.1\%$ trên tổng số lượt yêu cầu giao dịch mở tài khoản trực tuyến.
* **Khả năng phục hồi (Disaster Recovery):** Thời gian phục hồi hệ thống khi có sự cố nghiêm trọng (RTO - Recovery Time Objective) dưới $30\text{ phút}$. Mục tiêu tổn thất dữ liệu tối đa (RPO - Recovery Point Objective) bằng 0 (áp dụng cơ chế ghi log giao dịch đồng bộ và sao lưu dữ liệu thời gian thực).

#### 4.5. Scalability (Khả năng mở rộng)
* **Số lượng người dùng đồng thời (Concurrency):** Hệ thống phải đáp ứng tối thiểu $5,000$ người dùng thực hiện eKYC đồng thời tại một thời điểm.
* **Khả năng tải giao dịch (Throughput):** Đạt tối thiểu $200\text{ TPS}$ (Transactions Per Second) và có khả năng tự động mở rộng (Auto-scaling) trên hạ tầng Cloud/Kubernetes khi tải tăng đột biến (ví dụ các đợt chạy chiến dịch marketing của ngân hàng).

#### 4.6. Privacy (Quyền riêng tư)
* **Tuân thủ bảo vệ dữ liệu cá nhân:** Tuân thủ tuyệt đối Nghị định 13/2023/NĐ-CP của Chính phủ Việt Nam về bảo vệ dữ liệu cá nhân.
* **Quyền chấp thuận của người dùng:** Ứng dụng Mobile App phải hiển thị rõ ràng điều khoản sử dụng và yêu cầu khách hàng tích chọn "Đồng ý cho phép ABC Bank thu thập và xử lý thông tin cá nhân và dữ liệu sinh trắc học" trước khi tiến hành eKYC.
* **Che giấu dữ liệu (Data Masking):** Trên các màn hình hiển thị hoặc trong báo cáo quản trị, các thông tin nhạy cảm như số điện thoại, số CCCD phải được che bớt một phần (ví dụ: `0987***345`, `037199***342`).

#### 4.7. Compliance (Tuân thủ pháp lý)
* **Quy định Ngân hàng Nhà nước:** Tuân thủ Thông tư 16/2020/TT-NHNN của Ngân hàng Nhà nước Việt Nam về việc mở tài khoản thanh toán bằng phương thức điện tử (eKYC).
* **Hạn mức giao dịch:** Tự động áp dụng hạn mức giao dịch cho tài khoản mở bằng eKYC theo quy định (không quá 100 triệu đồng/tháng/khách hàng đối với tài khoản chưa xác thực trực tiếp tại quầy).

#### 4.8. Audit Logging (Nhật ký kiểm toán)
* **Nội dung ghi log:** Ghi nhận đầy đủ tất cả các bước thao tác của người dùng, bao gồm: IP truy cập, ID thiết bị, hệ điều hành, thời điểm bắt đầu/kết thúc giao dịch eKYC, kết quả của từng bước xử lý (OCR trích xuất được những gì, điểm tương đồng Face Match là bao nhiêu, mã phản hồi của Core Banking).
* **Thời gian lưu trữ:** Log giao dịch eKYC và dữ liệu định danh phải được lưu trữ tối thiểu $05\text{ năm}$ theo Luật Phòng chống rửa tiền và các văn bản quy định hiện hành của ngành ngân hàng. Log không được phép sửa đổi hoặc xóa (Chỉ đọc - Read-Only đối với nhân viên vận hành).

#### 4.9. Accessibility (Khả năng tiếp cận)
* **Hướng dẫn người dùng:** Giao diện camera chụp ảnh CCCD và quét khuôn mặt phải có chỉ dẫn bằng cả văn bản trực quan (Tiếng Việt rõ ràng) và âm thanh/giọng nói hướng dẫn (ví dụ: "Vui lòng đưa giấy tờ lại gần hơn", "Vui lòng quay mặt sang phải").
* **Độ tương thích thiết bị:** Hỗ trợ tốt trên cả hai hệ điều hành phổ biến nhất hiện nay: iOS (từ phiên bản 14.0 trở lên) và Android (từ phiên bản 9.0 trở lên).

#### 4.10. Maintainability (Khả năng bảo trì)
* **Kiến trúc hệ thống:** Phát triển hệ thống theo mô hình Microservices độc lập giúp dễ dàng nâng cấp riêng rẽ các module (Module OCR, Module Sinh trắc học, Module kết nối Core Banking).
* **Hệ thống Quản lý Quy tắc (Rules Engine):** Các tham số nghiệp vụ như ngưỡng điểm so khớp sinh trắc học ($\ge 85\%$), số lần chụp ảnh tối đa, thời gian hiệu lực OTP phải được quản lý tập trung và cho phép cấu hình thay đổi tức thời thông qua giao diện quản trị mà không cần phát hành bản cập nhật ứng dụng mới.

---

### 5. CÁC GIẢ ĐỊNH HỆ THỐNG (ASSUMPTIONS)

1. Thiết bị di động của khách hàng đăng ký phải có camera hoạt động bình thường với độ phân giải tối thiểu 720p và có kết nối internet ổn định (3G/4G/5G/Wi-Fi) để đảm bảo chất lượng hình ảnh truyền tải không bị giảm sút.
2. Các dịch vụ của bên thứ ba (như dịch vụ gửi tin nhắn SMS OTP qua nhà mạng viễn thông) hoạt động ổn định và có thời gian trễ gửi tin dưới $5.0\text{ giây}$.
3. Khách hàng sử dụng giấy tờ tùy thân là CCCD (mã vạch hoặc gắn chíp) thật, còn nguyên vẹn, không bị tẩy xóa, mờ rách vật lý ở các thông tin quan trọng.
4. Hệ thống Core Banking của ABC Bank có sẵn các API kết nối thời gian thực (Real-time API) hỗ trợ mở CIF và tài khoản trực tuyến với tốc độ xử lý nhanh dưới $3.0\text{ giây}$ cho mỗi yêu cầu.

---

### 6. QUY TẮC NGHIỆP VỤ (BUSINESS RULES)

| Mã Quy Tắc | Tên Quy Tắc (Rule Name) | Mô Tả Quy Tắc Nghiệp Vụ Chi Tiết (Business Rule Detail) |
| :--- | :--- | :--- |
| **BR-01** | Giới hạn độ tuổi mở tài khoản | Chỉ chấp nhận mở tài khoản tự động trực tuyến cho công dân Việt Nam từ đủ **18 tuổi trở lên** tính đến thời điểm đăng ký (dựa trên thông tin Ngày sinh trắc xuất từ CCCD). |
| **BR-02** | Hiệu lực của giấy tờ tùy thân | Giấy tờ tùy thân sử dụng eKYC phải là **CCCD còn hạn sử dụng** tại thời điểm thực hiện giao dịch (đối chiếu trường Hạn sử dụng trên CCCD với ngày hiện tại của hệ thống). |
| **BR-03** | Ngưỡng so khớp sinh trắc học | Tỷ lệ so khớp tương đồng khuôn mặt (Confidence Score) giữa Face Liveness và ảnh CCCD phải đạt **tối thiểu 85.0%** mới được hệ thống phê duyệt tự động. |
| **BR-04** | Ngưỡng thực thể sống sinh trắc | Hệ thống Liveness Check phải trả về kết quả là người thật đang thao tác trực tiếp (**Genuine**). Bất kỳ nghi ngờ giả mạo sinh trắc học nào đều dẫn đến từ chối giao dịch ngay lập tức. |
| **BR-05** | Tính duy nhất của thông tin cá nhân | Số CCCD và Số điện thoại đăng ký mở tài khoản **chưa từng tồn tại** trên hệ thống khách hàng của ABC Bank (chưa liên kết với bất kỳ mã CIF hoạt động nào). |
| **BR-06** | Kiểm tra danh sách cấm và rủi ro | Khách hàng **không được nằm trong danh sách đen** (Blacklist) của ngân hàng, danh sách cấm vận của Liên Hợp Quốc, danh sách phòng chống rửa tiền (AML), hoặc danh sách chính trị gia (PEP). |
| **BR-07** | Giới hạn số lần thực hiện lỗi | Một số điện thoại hoặc một ID thiết bị chỉ được phép thực hiện eKYC thất bại **tối đa 3 lần liên tiếp trong vòng 24 giờ**. Nếu vượt quá giới hạn, hệ thống sẽ tạm khóa quyền đăng ký trực tuyến của khách hàng này và yêu cầu khách hàng ra quầy giao dịch gần nhất hoặc liên hệ hotline để được hỗ trợ. |

---

### 7. CÂU CHUYỆN NGƯỜI DÙNG & TIÊU CHÍ NGHIỆM THU (USER STORIES & ACCEPTANCE CRITERIA)

#### 7.1. User Story 1: Chụp ảnh giấy tờ tùy thân (CCCD) và trích xuất OCR tự động
* **Câu chuyện người dùng (User Story):**
  > **As a** Khách hàng mới đăng ký tài khoản thanh toán của ABC Bank,
  > **I want** hệ thống hỗ trợ tôi chụp ảnh mặt trước/mặt sau CCCD và tự động trích xuất thông tin cá nhân qua công nghệ OCR,
  > **So that** tôi không phải nhập các thông tin cá nhân bằng phương pháp thủ công, giúp rút ngắn thời gian và tránh sai sót thông tin.
* **Tiêu chí nghiệm thu (Acceptance Criteria):**
  * **Kịch bản 1: Chụp ảnh và trích xuất thông tin thành công**
    * **Given (Bối cảnh):** Khách hàng đã hoàn thành bước xác thực OTP số điện thoại và đang ở màn hình yêu cầu chụp ảnh giấy tờ tùy thân.
    * **When (Hành động):** Khách hàng thực hiện chụp ảnh mặt trước và mặt sau CCCD hợp lệ, rõ nét, không bị lóa hay mất góc.
    * **Then (Kết quả mong muốn):** Hệ thống OCR trích xuất thành công toàn bộ thông tin cá nhân, điền tự động vào màn hình biểu mẫu hiển thị và cho phép khách hàng kiểm tra lại thông tin.
  * **Kịch bản 2: Ảnh chụp chất lượng kém bị từ chối**
    * **Given (Bối cảnh):** Khách hàng đang ở màn hình chụp ảnh giấy tờ tùy thân.
    * **When (Hành động):** Khách hàng chụp ảnh CCCD bị mờ, lóa ánh sáng hoặc bị mất góc.
    * **Then (Kết quả mong muốn):** Hệ thống từ chối ảnh chụp này, hiển thị cảnh báo lỗi chi tiết bằng tiếng Việt (Ví dụ: *"Ảnh chụp bị lóa sáng, vui lòng chụp ở nơi có ánh sáng dịu hơn và không bật đèn flash"*) và yêu cầu chụp lại.

#### 7.2. User Story 2: Xác thực khuôn mặt sinh trắc học và So khớp ảnh chân dung
* **Câu chuyện người dùng (User Story):**
  > **As a** Khách hàng đăng ký tài khoản trực tuyến,
  > **I want** thực hiện quét khuôn mặt sinh trắc học để hệ thống tự động so sánh với ảnh chân dung trên CCCD,
  > **So that** hệ thống xác thực được tôi chính là chủ sở hữu hợp pháp của giấy tờ tùy thân đó, giúp ngăn chặn hành vi giả danh tôi để mở tài khoản.
* **Tiêu chí nghiệm thu (Acceptance Criteria):**
  * **Kịch bản 1: Sinh trắc học và so khớp khuôn mặt đạt yêu cầu**
    * **Given (Bối cảnh):** Khách hàng đã xác nhận thông tin OCR ở bước trước đó và đang ở giao diện quét khuôn mặt.
    * **When (Hành động):** Khách hàng đưa khuôn mặt vào khung hình camera trước và thực hiện đúng theo các chỉ dẫn Liveness (nghiêng đầu, chớp mắt...) và kết quả so khớp khuôn mặt với ảnh trên CCCD đạt điểm số tương đồng $\ge 85.0\%$.
    * **Then (Kết quả mong muốn):** Hệ thống thông báo xác thực sinh trắc học thành công và tự động chuyển tiếp khách hàng sang bước kiểm tra nghiệp vụ cuối cùng.
  * **Kịch bản 2: Không vượt qua kiểm tra so khớp khuôn mặt**
    * **Given (Bối cảnh):** Khách hàng đang thực hiện quét khuôn mặt.
    * **When (Hành động):** Người quét khuôn mặt không phải là chủ sở hữu của CCCD đã chụp trước đó, dẫn đến điểm số so khớp tương đồng dưới $85.0\%$.
    * **Then (Kết quả mong muốn):** Hệ thống hiển thị thông báo từ chối xác thực sinh trắc học (Ví dụ: *"Khuôn mặt không trùng khớp với giấy tờ tùy thân. Vui lòng kiểm tra lại hoặc thực hiện lại tại nơi đủ ánh sáng"*), cho phép khách hàng thực hiện lại luồng quét mặt (tối đa 3 lần).

#### 7.3. User Story 3: Mở tài khoản và kích hoạt ngân hàng số tự động
* **Câu chuyện người dùng (User Story):**
  > **As a** Khách hàng đã hoàn tất tất cả các bước định danh eKYC hợp lệ,
  > **I want** hệ thống tự động mở tài khoản thanh toán và gửi thông tin đăng nhập ngân hàng số cho tôi ngay lập tức,
  > **So that** tôi có thể giao dịch chuyển/nhận tiền trực tuyến ngay mà không phải chờ đợi nhân viên ngân hàng phê duyệt thủ công hoặc đi ra phòng giao dịch.
* **Tiêu chí nghiệm thu (Acceptance Criteria):**
  * **Kịch bản 1: Hệ thống tự động tạo tài khoản và gửi thông báo thành công**
    * **Given (Bối cảnh):** Hồ sơ eKYC của khách hàng đã vượt qua toàn bộ các kiểm tra nghiệp vụ và quy tắc bảo mật tự động.
    * **When (Hành động):** Khách hàng nhấn nút "Hoàn tất đăng ký mở tài khoản".
    * **Then (Kết quả mong muốn):** Hệ thống eKYC gọi API sang Core Banking tạo CIF, tạo số tài khoản thành công mà không có lỗi hệ thống phát sinh; ứng dụng hiển thị màn hình chúc mừng kèm thông tin số tài khoản thanh toán và gửi tin nhắn SMS/Email chứa tên đăng nhập và mật khẩu tạm thời cho khách hàng trong vòng 10 giây.

---

### 8. CA SỬ DỤNG CHI TIẾT (USE CASES)

#### 8.1. Use Case 1: Mở tài khoản thanh toán tự động qua eKYC (Luồng Chính Thành Công)

* **Mã ca sử dụng (Use Case ID):** UC-eKYC-01
* **Tên ca sử dụng:** Mở tài khoản thanh toán tự động trực tuyến qua eKYC
* **Tác nhân:** Khách hàng (Actor chính), Hệ thống OCR, Hệ thống Liveness, Hệ thống So khớp Khuôn mặt, Hệ thống Core Banking, Hệ thống AML/Blacklist (Actor hỗ trợ).
* **Điều kiện tiên quyết (Preconditions):**
  * Khách hàng chưa có thông tin hồ sơ khách hàng (CIF) hay tài khoản thanh toán hoạt động tại ABC Bank.
  * Khách hàng sở hữu CCCD hợp lệ và thiết bị di động có camera và kết nối mạng internet.
* **Sự kiện kích hoạt (Trigger):** Khách hàng tải ứng dụng Mobile App ABC Bank, mở ứng dụng và lựa chọn chức năng "Đăng ký mở tài khoản trực tuyến".
* **Luồng xử lý chính (Main Flow):**
  1. Khách hàng nhập số điện thoại và địa chỉ email cá nhân lên màn hình đăng ký.
  2. Hệ thống tạo mã OTP xác thực động và gửi tin nhắn SMS đến số điện thoại đăng ký của khách hàng.
  3. Khách hàng nhập mã OTP chính xác vào giao diện ứng dụng.
  4. Hệ thống hiển thị hướng dẫn chụp ảnh giấy tờ tùy thân (CCCD).
  5. Khách hàng tiến hành chụp ảnh mặt trước và mặt sau của CCCD.
  6. Hệ thống thực hiện kiểm tra chất lượng ảnh, chạy thuật toán OCR để trích xuất thông tin cá nhân và cắt ảnh chân dung trên thẻ CCCD.
  7. Hệ thống điền tự động dữ liệu trích xuất lên màn hình và yêu cầu khách hàng kiểm tra, bổ sung thông tin nghề nghiệp/địa chỉ liên lạc (nếu cần), sau đó nhấn xác nhận.
  8. Hệ thống yêu cầu xác thực khuôn mặt sinh trắc học và hiển thị hướng dẫn.
  9. Khách hàng đưa khuôn mặt vào trước camera trước và thực hiện thao tác Liveness Check theo chỉ dẫn trực quan.
  10. Hệ thống xác minh thực thể sống (Liveness) thành công và tiến hành so khớp khuôn mặt thực tế với ảnh chân dung trích xuất từ CCCD ở bước 6. Điểm tương đồng đạt mức $\ge 85.0\%$.
  11. Hệ thống thực hiện kiểm tra tự động các quy tắc nghiệp vụ tuân thủ: tuổi tác khách hàng, thông tin trùng lặp, truy vấn danh sách đen (Blacklist) và danh sách cấm vận AML/PEP. Kết quả ghi nhận hợp lệ 100%.
  12. Hệ thống eKYC gửi yêu cầu tạo CIF và tài khoản trực tuyến qua API kết nối tới hệ thống Core Banking.
  13. Hệ thống Core Banking khởi tạo thông tin khách hàng và số tài khoản thanh toán trực tuyến thành công, phản hồi mã kết quả thành công về hệ thống eKYC.
  14. Hệ thống tự động đăng ký dịch vụ Mobile Banking và tạo thông tin đăng nhập tạm thời.
  15. Hệ thống hiển thị giao diện chúc mừng khách hàng mở tài khoản thành công kèm thông tin số tài khoản và gửi SMS/Email hướng dẫn kích hoạt dịch vụ cho khách hàng.
* **Luồng rẽ nhánh / Thay thế (Alternative Flows):**
  * *7a. Khách hàng sửa đổi thông tin không cốt lõi:* Tại bước 7, khách hàng phát hiện địa chỉ thường trú bị thiếu ký tự do OCR nhận diện nhầm dấu chữ Việt, khách hàng có thể nhấp vào ô nhập liệu để sửa đổi địa chỉ liên hệ và nghề nghiệp trước khi nhấn xác nhận. Dữ liệu sửa đổi được hệ thống lưu lại kèm theo ghi chú trường thông tin gốc trích xuất từ OCR để phục vụ công tác đối chiếu sau này.
* **Luồng ngoại lệ (Exception Flows):**
  * *3a. Xác thực OTP thất bại quá số lần quy định:* Tại bước 3, khách hàng nhập sai OTP quá 3 lần liên tiếp. Hệ thống hiển thị thông báo khóa phiên đăng ký của số điện thoại này trong vòng 30 phút. Khách hàng phải chờ hết thời gian khóa để thử lại.
  * *6a. Ảnh chụp CCCD không đạt chất lượng:* Tại bước 6, hệ thống phát hiện ảnh chụp mặt trước/sau bị mờ hoặc lóa sáng nặng. Hệ thống báo lỗi chi tiết về chất lượng ảnh và quay lại bước 5 để khách hàng thực hiện chụp lại giấy tờ tùy thân.
  * *10a. Xác thực sinh trắc học hoặc So khớp khuôn mặt thất bại:* Tại bước 10, nếu kết quả Liveness Check báo giả mạo hoặc điểm so khớp khuôn mặt đạt dưới $85.0\%$, hệ thống ghi nhận lỗi eKYC thất bại, hiển thị thông báo lỗi chi tiết và cho phép khách hàng thực hiện lại quy trình chụp CCCD và quét khuôn mặt (tối đa 3 lần thử). Nếu vượt quá 3 lần thử thất bại, hệ thống chuyển sang luồng khóa giao dịch tự động trong 24 giờ (đối chiếu quy tắc BR-07).
  * *11a. Phát hiện rủi ro tuân thủ hoặc trùng lặp dữ liệu:* Tại bước 11, hệ thống kiểm tra phát hiện số CCCD này đã tồn tại mã CIF đang hoạt động tại ABC Bank, hoặc thông tin cá nhân trùng khớp với danh sách đen AML/PEP. Hệ thống tự động dừng quy trình mở trực tuyến và hiển thị thông báo chung: *"Yêu cầu mở tài khoản của Quý khách không thể xử lý tự động vào lúc này. Vui lòng mang giấy tờ tùy thân bản gốc đến chi nhánh/phòng giao dịch ABC Bank gần nhất để được nhân viên hỗ trợ trực tiếp"*.
  * *13a. Lỗi kết nối hệ thống Core Banking:* Tại bước 13, hệ thống Core Banking bị quá tải hoặc mất kết nối API đột xuất. Hệ thống eKYC ghi nhận sự cố, tự động rollback (hủy bỏ thông tin tạm thời của phiên đăng ký để bảo mật dữ liệu) và hiển thị thông báo xin lỗi khách hàng kèm hướng dẫn: *"Hệ thống đang bận xử lý, vui lòng thử lại sau ít phút hoặc liên hệ Hotline để được hỗ trợ"*.
* **Điều kiện sau khi thực hiện (Postconditions):**
  * Hồ sơ thông tin khách hàng (CIF) được khởi tạo trên CSDL Core Banking.
  * Tài khoản thanh toán được mở thành công ở trạng thái hoạt động (Active) nhưng áp dụng hạn mức giao dịch trực tuyến eKYC theo quy định của Ngân hàng Nhà nước.
* **Đầu ra nghiệp vụ (Outputs):** Mã CIF khách hàng, Số tài khoản thanh toán, Thông tin tài khoản Mobile Banking tạm thời gửi qua SMS/Email.

---

### 9. SƠ ĐỒ QUY TRÌNH NGHIỆP VỤ (MERMAID FLOW DIAGRAM)

Dưới đây là sơ đồ tóm tắt toàn bộ quy trình nghiệp vụ mở tài khoản trực tuyến tự động qua định danh eKYC tại ABC Bank:

```mermaid
graph TD
    %% Định nghĩa các lớp màu sắc (Styling)
    classDef start_end fill:#F3F4F6,stroke:#4B5563,stroke-width:2px,color:#111827;
    classDef process fill:#E0F2FE,stroke:#0284C7,stroke-width:2px,color:#0369A1;
    classDef decision fill:#FEF3C7,stroke:#D97706,stroke-width:2px,color:#92400E;
    classDef error_state fill:#FEE2E2,stroke:#DC2626,stroke-width:2px,color:#991B1B;
    classDef success_state fill:#DCFCE7,stroke:#16A34A,stroke-width:2px,color:#166534;

    %% Luồng quy trình
    Start([Bắt đầu: Tải App & Mở Đăng Ký]) --> Step1[Bước 1: Nhập SĐT & Email]
    Step1 --> GetOTP[Hệ thống gửi OTP xác thực]
    GetOTP --> VerifyOTP{Xác thực OTP chính xác?}
    
    %% Nhánh OTP
    VerifyOTP -- Không / Quá 3 lần --> LockOTP[Khóa phiên đăng ký 30 phút]:::error_state
    VerifyOTP -- Có --> Step2[Bước 2: Chụp ảnh mặt trước & sau CCCD]
    
    %% Chụp CCCD & OCR
    Step2 --> CheckDocQuality{Ảnh đạt chất lượng?}
    CheckDocQuality -- Không đạt --> RetryDoc[Yêu cầu chụp lại CCCD]:::error_state --> Step2
    CheckDocQuality -- Đạt chất lượng --> Step3[Bước 3: Hệ thống chạy OCR trích xuất dữ liệu]
    
    %% Kiểm tra OCR & Chỉnh sửa
    Step3 --> VerifyOCR{Khách hàng xác nhận thông tin?}
    VerifyOCR -- Phát hiện sai sót cốt lõi --> Step2
    VerifyOCR -- Thông tin khớp / Sửa thông tin không cốt lõi --> Step4[Bước 4: Thực hiện Face Liveness Check]
    
    %% Xác thực khuôn mặt
    Step4 --> CheckLiveness{Liveness Check đạt?}
    CheckLiveness -- Không đạt --> RetryFaceLiveness[Yêu cầu quét lại khuôn mặt]:::error_state --> Step4
    CheckLiveness -- Đạt người thật --> Step5[Bước 5: Chạy Face Matching AI]
    
    %% So khớp khuôn mặt
    Step5 --> CheckMatchScore{Điểm so khớp >= 85%?}
    CheckMatchScore -- Không khớp / Thử lại quá 3 lần --> LockRegistration[Tạm khóa đăng ký trực tuyến 24h]:::error_state
    CheckMatchScore -- Khớp sinh trắc học --> Step6[Bước 6: Kiểm tra Tuân thủ, AML/PEP & Blacklist]
    
    %% Kiểm tra tuân thủ & Blacklist
    Step6 --> CheckCompliance{Hồ sơ sạch & hợp lệ?}
    CheckCompliance -- Không đạt / Trùng lặp / Nằm trong Blacklist --> RejectCompliance[Từ chối mở tự động - Yêu cầu ra Quầy]:::error_state
    CheckCompliance -- Đạt điều kiện tuân thủ --> Step7[Bước 7: Gọi API tạo CIF & Tài khoản trên Core Banking]
    
    %% Gọi Core Banking
    Step7 --> CheckCoreResponse{Tạo thành công trên Core?}
    CheckCoreResponse -- Thất bại / Lỗi kết nối --> RollbackSystem[Rollback dữ liệu & Báo lỗi hệ thống]:::error_state
    CheckCoreResponse -- Thành công --> SendNotification[Đăng ký Mobile Banking & Gửi SMS/Email thông báo]:::success_state
    
    SendNotification --> End([Kết thúc: Mở tài khoản thành công])

    %% Áp dụng style cho các node
    class Start,End start_end;
    class Step1,GetOTP,Step2,Step3,Step4,Step5,Step6,Step7,SendNotification process;
    class VerifyOTP,CheckDocQuality,VerifyOCR,CheckLiveness,CheckMatchScore,CheckCompliance,CheckCoreResponse decision;
    class LockOTP,RetryDoc,RetryFaceLiveness,LockRegistration,RejectCompliance,RollbackSystem error_state;
    class SendNotification success_state;
```
