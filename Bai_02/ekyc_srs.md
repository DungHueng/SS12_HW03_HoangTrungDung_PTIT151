# ĐẶC TẢ YÊU CẦU PHẦN MỀM (SOFTWARE REQUIREMENTS SPECIFICATION - SRS)
## HỆ THỐNG MỞ TÀI KHOẢN TRỰC TUYẾN TỰ ĐỘNG QUA eKYC - ABC BANK

### THÔNG TIN TÀI LIỆU
* **Tên dự án:** Hệ thống mở tài khoản trực tuyến tự động qua định danh điện tử (eKYC Account Opening System)
* **Đơn vị yêu cầu:** Ban Dự án Ngân hàng số - ABC Bank
* **Mã tài liệu:** ABC-SRS-eKYC-001
* **Phiên bản:** V1.0
* **Trạng thái:** Sẵn sàng phê duyệt (Ready for Review)
* **Tác giả:** Senior Business Analyst (FinTech, Digital Banking & IEEE SRS Specialist)

---

### LỊCH SỬ THAY ĐỔI
| Phiên bản | Ngày | Tác giả | Trạng thái | Mô tả chi tiết |
| :--- | :--- | :--- | :--- | :--- |
| **V1.0** | 05/07/2026 | Senior Business Analyst | Sẵn sàng phê duyệt | Bản đặc tả yêu cầu phần mềm hoàn thiện đầu tiên dựa trên tài liệu Phân tích Nghiệp vụ (BA). |

---

## 1. GIỚI THIỆU (INTRODUCTION)

### 1.1. Mục đích (Purpose)
Tài liệu Đặc tả Yêu cầu Phần mềm (SRS) này mô tả chi tiết các yêu cầu chức năng và phi chức năng cho hệ thống mở tài khoản trực tuyến tự động qua định danh điện tử (eKYC) của ABC Bank. Tài liệu này được thiết kế theo cấu trúc IEEE SRS và đóng vai trò làm:
* **Căn cứ kỹ thuật** để đội ngũ Phát triển Phần mềm (Development Team) thiết kế kiến trúc hệ thống, xây dựng cơ sở dữ liệu và lập trình các API/giao diện người dùng.
* **Cơ sở kiểm thử** để đội ngũ Đảm bảo Chất lượng (QA/QC Team) xây dựng kịch bản kiểm thử (Test Cases) và thực hiện kiểm thử chấp nhận (Acceptance Testing).
* **Tài liệu bàn giao và phê duyệt** giữa Ban Dự án Ngân hàng số, Bộ phận Tuân thủ (Compliance), Bộ phận Bảo mật thông tin (Security) và các bên liên quan tại ABC Bank.

### 1.2. Phạm vi (Scope)
Hệ thống eKYC mở tài khoản trực tuyến tự động của ABC Bank bao gồm các cấu phần sau:
* **Mặt trước (Client Front-End):** SDK tích hợp trên ứng dụng Mobile Banking (chạy trên iOS và Android) để tương tác trực tiếp với khách hàng cá nhân. Nhiệm vụ chính là chụp ảnh giấy tờ tùy thân, thực hiện các thao tác xác thực khuôn mặt sinh trắc học và hiển thị thông tin.
* **Mặt sau (Backend Middle-Layer - eKYC Gateway):** Hệ thống API Gateway xử lý logic quy trình nghiệp vụ (Workflow Orchestration), kết nối các dịch vụ AI nhận diện và kiểm soát luồng dữ liệu.
* **Hệ thống AI xử lý (AI Core Systems):** Gồm các module trích xuất thông tin OCR, nhận diện thực thể sống (Liveness Check) và so khớp khuôn mặt (Face Matching).
* **Kết nối hệ thống nội bộ (Internal Integrations):** Tích hợp thời gian thực với Cơ sở dữ liệu danh sách đen (Blacklist), Hệ thống Phòng chống rửa tiền (Fraud & AML System) và Hệ thống Core Banking của ngân hàng để hoàn thành việc mở tài khoản và kích hoạt dịch vụ Ngân hàng số đi kèm.

Hệ thống hướng tới mục tiêu **Zero Manual Operation** (Tự động hóa hoàn toàn, không có sự can thiệp thủ công thời gian thực của con người trong quá trình khách hàng thực hiện eKYC).

### 1.3. Định nghĩa, Thuật ngữ và Từ viết tắt (Definitions, Acronyms, and Abbreviations)

| Thuật ngữ / Viết tắt | Tên đầy đủ (Tiếng Anh) | Định nghĩa / Diễn giải |
| :--- | :--- | :--- |
| **eKYC** | Electronic Know Your Customer | Định danh khách hàng bằng phương thức điện tử trực tuyến. |
| **OCR** | Optical Character Recognition | Nhận dạng ký tự quang học, dùng để trích xuất chữ viết từ hình ảnh CCCD. |
| **Liveness Check** | Biometric Liveness Verification | Kiểm tra thực thể sống sinh trắc học để đảm bảo hình ảnh khuôn mặt được cung cấp trực tiếp từ người thật trước camera, không phải giả mạo. |
| **Face Matching** | Facial Biometrics Comparison | So khớp đặc điểm sinh trắc học khuôn mặt giữa ảnh chân dung trên CCCD và ảnh thu được từ bước Liveness Check. |
| **CIF** | Customer Information File | Tệp tin thông tin khách hàng, là mã định danh duy nhất của mỗi khách hàng trên hệ thống Core Banking. |
| **AML** | Anti-Money Laundering | Phòng chống rửa tiền. |
| **PEP** | Politically Exposed Persons | Danh sách những cá nhân có ảnh hưởng chính trị cần kiểm soát rủi ro tuân thủ. |
| **Blacklist** | Blacklist | Danh sách đen chứa thông tin các cá nhân có lịch sử gian lận hoặc bị từ chối giao dịch tại ngân hàng. |
| **OTP** | One-Time Password | Mật khẩu sử dụng một lần có thời hạn ngắn, dùng để xác thực giao dịch hoặc thông tin. |
| **SDK** | Software Development Kit | Bộ công cụ phát triển phần mềm được tích hợp vào ứng dụng Mobile App. |
| **API** | Application Programming Interface | Giao diện lập trình ứng dụng dùng để kết nối trao đổi dữ liệu giữa các hệ thống. |
| **Circular 16** | Circular 16/2020/TT-NHNN | Thông tư của Ngân hàng Nhà nước Việt Nam hướng dẫn mở tài khoản thanh toán bằng phương thức điện tử. |
| **Decree 13** | Decree 13/2023/NĐ-CP | Nghị định của Chính phủ Việt Nam về bảo vệ dữ liệu cá nhân. |
| **RTO / RPO** | Recovery Time / Point Objective | Mục tiêu thời gian phục hồi và mục tiêu điểm phục hồi dữ liệu khi có sự cố xảy ra. |
| **TPS** | Transactions Per Second | Số lượng yêu cầu giao dịch được hệ thống xử lý thành công trong 1 giây. |

---

## 2. MÔ TẢ TỔNG QUAN (OVERALL DESCRIPTION)

### 2.1. Bối cảnh sản phẩm (Product Perspective)
Hệ thống eKYC này hoạt động như một module dịch vụ độc lập trong hệ sinh thái Ngân hàng số của ABC Bank. Hệ thống không hoạt động đơn lẻ mà tích hợp sâu vào kiến trúc Microservices hiện tại của ngân hàng. Sơ đồ tương tác cấp cao của sản phẩm bao gồm:
1. **Thiết bị di động của Khách hàng:** Gửi các tệp tin đa phương tiện (hình ảnh CCCD, video liveness) và nhận phản hồi giao diện.
2. **eKYC Gateway (Backend):** Điều phối toàn bộ vòng đời giao dịch eKYC, lưu trữ tạm thời trạng thái phiên đăng ký.
3. **Các Engine AI chuyên biệt (OCR, Liveness, Face Matching):** Xử lý hình ảnh ở tốc độ cao và trả về điểm tin cậy (Confidence Score).
4. **Hệ thống Kiểm soát Rủi ro (AML/Blacklist):** Tra cứu dữ liệu tuân thủ của khách hàng để đưa ra quyết định duyệt mở hay từ chối.
5. **Hệ thống Core Banking (T24 hoặc tương đương):** Khởi tạo CIF và số tài khoản chính thức cho khách hàng.

```
+------------------+     +------------------+     +-----------------------+
|  Mobile App iOS/ |<--->|   eKYC Gateway   |<--->|  AI Engine (OCR,      |
|  Android Client  |     |  (Backend Orche- |     |  Liveness, Face Match)|
+------------------+     |  stration Layer) |     +-----------------------+
                         +--------+---------+
                                  |
                                  +------------+------------------+
                                  |            |                  |
                                  v            v                  v
                            +-----------+ +----------+ +------------------+
                            | Fraud/AML | | Internal | |   Core Banking   |
                            | DB Check  | | Log/Audit| |  CIF & Account   |
                            +-----------+ +----------+ +------------------+
```

### 2.2. Tóm tắt chức năng sản phẩm (Product Functions Summary)
Hệ thống eKYC cung cấp 4 nhóm chức năng cốt lõi phục vụ hành trình khách hàng mở tài khoản:
1. **Xác thực kênh đăng ký ban đầu:** Đăng ký SĐT/Email và xác thực tính sở hữu qua SMS/Email OTP động.
2. **Số hóa và xác minh Giấy tờ tùy thân:** Chụp ảnh thông minh thông qua Camera SDK và sử dụng công nghệ OCR để trích xuất tự động toàn bộ thông tin văn bản, đồng thời kiểm tra tính logic và chất lượng giấy tờ tùy thân.
3. **Định danh sinh trắc học:** Xác minh thực thể sống khuôn mặt qua camera trước và so khớp sinh trắc học với ảnh chân dung trên CCCD để đảm bảo tính chính chủ.
4. **Mở tài khoản tự động & Tuân thủ pháp lý:** Kiểm tra đối chiếu tự động danh sách cấm AML/PEP/Blacklist, gọi API Core Banking để tạo CIF, tạo số tài khoản thanh toán và cấp quyền đăng nhập dịch vụ Ngân hàng số tạm thời.

### 2.3. Nhóm người dùng và Đặc tính (User Classes and Characteristics)
Hệ thống tương tác trực tiếp với hai nhóm người dùng chính:

| Nhóm người dùng | Đặc tính kỹ thuật | Hành vi / Tần suất tương tác | Quyền hạn trên hệ thống |
| :--- | :--- | :--- | :--- |
| **Khách hàng cá nhân** (External User) | - Sở hữu điện thoại thông minh (iOS hoặc Android).<br>- Độ tuổi từ 18 trở lên.<br>- Trình độ sử dụng công nghệ ở mức cơ bản trở lên. | - Tương tác qua ứng dụng Mobile App.<br>- Tần suất: 1 lần duy nhất khi đăng ký tài khoản mới.<br>- Đòi hỏi giao diện trực quan, phản hồi tức thời. | - Đăng ký thông tin cá nhân.<br>- Tải giấy tờ, quét mặt.<br>- Xác nhận thông tin đăng ký. |
| **Kiểm soát viên Hậu kiểm** (Internal User) | - Có kiến thức nghiệp vụ vận hành ngân hàng số và phòng chống gian lận.<br>- Sử dụng máy tính làm việc của ngân hàng. | - Tương tác qua hệ thống Dashboard nội bộ của ngân hàng.<br>- Tần suất: Hằng ngày (sau khi hệ thống mở tài khoản tự động thành công).<br>- Thực hiện hậu kiểm mẫu hoặc 100% hồ sơ. | - Chỉ đọc (Read-only) hồ sơ eKYC gồm: Ảnh CCCD gốc, thông tin OCR trích xuất, ảnh khuôn mặt Liveness và kết quả so khớp sinh trắc học.<br>- Khai thác báo cáo kiểm toán. |

### 2.4. Các Giả định và Phụ thuộc (Assumptions and Dependencies)

#### Giả định (Assumptions)
1. **Assumption-01:** Khách hàng sử dụng giấy tờ tùy thân gốc là CCCD Việt Nam (loại có mã vạch hoặc loại gắn chip) còn nguyên vẹn, không bị tẩy xóa vật lý, không bị mờ nhạt hoặc nứt gãy ở các vùng thông tin định danh cốt lõi.
2. **Assumption-02:** Thiết bị di động của khách hàng có camera hoạt động bình thường với độ phân giải tối thiểu từ 720p trở lên, ống kính không bị mờ bẩn hoặc nứt vỡ kính camera.
3. **Assumption-03:** Khách hàng có kết nối mạng Internet (Wi-Fi hoặc dữ liệu di động 3G/4G/5G) hoạt động ổn định trong suốt quá trình đăng ký trực tuyến với băng thông tối thiểu 2 Mbps.
4. **Assumption-04:** Cơ sở dữ liệu quốc gia về dân cư chưa được kết nối thời gian thực trực tiếp ở pha này; việc xác thực giấy tờ dựa trên các thuật toán phân tích chất lượng ảnh và logic kiểm tra phôi thẻ, thông tin chip/mã vạch từ phía ngân hàng.

#### Phụ thuộc (Dependencies)
1. **Dependency-01:** Phụ thuộc vào nhà mạng viễn thông để gửi tin nhắn SMS OTP. Giả định thời gian truyền tin của nhà mạng dưới 5.0 giây với tỷ lệ thành công tối thiểu 99.5%.
2. **Dependency-02:** Phụ thuộc vào tính sẵn sàng của hệ thống Core Banking của ABC Bank. Hệ thống Core Banking bắt buộc phải cung cấp API kết nối thời gian thực (API Real-time) để tạo CIF và số tài khoản với thời gian phản hồi dưới 3.0 giây.

### 2.5. Các Ràng buộc (Constraints)

#### Ràng buộc nghiệp vụ & pháp lý (Business & Legal Constraints)
1. **Constraint-01 (Quy định Nhà nước):** Tuân thủ Thông tư 16/2020/TT-NHNN của Ngân hàng Nhà nước Việt Nam về việc mở tài khoản thanh toán bằng phương thức điện tử. Tổng hạn mức giao dịch qua tài khoản eKYC không được vượt quá **100.000.000 VND/tháng/khách hàng** (trừ trường hợp khách hàng đã đến quầy xác thực trực tiếp hoặc qua các hình thức xác thực đặc biệt khác).
2. **Constraint-02 (Bảo vệ dữ liệu):** Tuân thủ Nghị định 13/2023/NĐ-CP về bảo vệ dữ liệu cá nhân. Toàn bộ dữ liệu sinh trắc học và thông tin cá nhân (PII) phải được lưu trữ trên máy chủ đặt tại Việt Nam, truyền tải an toàn và chỉ sử dụng cho mục đích cung cấp dịch vụ ngân hàng mà khách hàng đã đồng ý.

#### Ràng buộc kỹ thuật (Technical Constraints)
3. **Constraint-03 (Hệ điều hành tương thích):** Bộ SDK của camera và quét sinh trắc học bắt buộc phải tương thích với hệ điều hành iOS từ phiên bản 14.0 trở lên và hệ điều hành Android từ phiên bản 9.0 trở lên.
4. **Constraint-04 (Bảo mật kênh truyền):** Toàn bộ kết nối API giữa Mobile Client và eKYC Gateway bắt buộc phải sử dụng HTTPS với chứng chỉ TLS tối thiểu là phiên bản 1.3 và áp dụng kỹ thuật SSL Pinning trên ứng dụng di động để chống tấn công nghe lén (Man-in-the-Middle).

---

## 3. CÁC YÊU CẦU CHỨC NĂNG CHI TIẾT (SPECIFIC FUNCTIONAL REQUIREMENTS)

### 3.1. Phân hệ Đăng ký người dùng & Xác thực OTP (User Registration)

#### 3.1.1. Mô tả (Description)
Chức năng này cho phép khách hàng khởi tạo quy trình mở tài khoản bằng việc cung cấp thông tin liên hệ cơ bản (Số điện thoại và địa chỉ Email) và xác thực tính chính chủ của thông tin này qua mã OTP động được gửi bằng tin nhắn SMS/Email.

#### 3.1.2. Điều kiện tiên quyết (Preconditions)
* Khách hàng đã cài đặt ứng dụng Mobile Banking của ABC Bank trên thiết bị di động tương thích.
* Số điện thoại đăng ký chưa được sử dụng để mở bất kỳ tài khoản/CIF nào tại ABC Bank trước đó.

#### 3.1.3. Luồng xử lý chính (Main Flow)
1. Khách hàng mở ứng dụng, chọn tính năng "Đăng ký mở tài khoản eKYC".
2. Hệ thống hiển thị các thông tin điều khoản bảo mật dữ liệu theo Nghị định 13/2023/NĐ-CP.
3. Khách hàng tích chọn "Tôi đồng ý cho phép ABC Bank thu thập và xử lý dữ liệu cá nhân và dữ liệu sinh trắc học" và nhấn "Đăng ký ngay".
4. Hệ thống hiển thị màn hình nhập thông tin: Số điện thoại và Email.
5. Khách hàng nhập thông tin và bấm "Gửi mã OTP".
6. Hệ thống thực hiện kiểm tra tính hợp lệ định dạng của SĐT/Email và xác thực xem SĐT này đã tồn tại trong CSDL của ABC Bank chưa.
7. Hệ thống tạo mã xác thực OTP gồm 6 chữ số ngẫu nhiên, lưu vết phiên đăng ký eKYC tạm thời và gửi mã OTP qua SMS tới SĐT của khách hàng (hiệu lực mã OTP là 120 giây).
8. Hệ thống hiển thị màn hình nhập OTP kèm bộ đếm ngược thời gian (120 giây).
9. Khách hàng nhập chính xác mã OTP và bấm "Xác nhận".
10. Hệ thống xác thực OTP thành công, chuyển trạng thái phiên đăng ký sang "Đã xác thực liên hệ" và chuyển tiếp khách hàng sang bước Chụp ảnh Giấy tờ tùy thân.

#### 3.1.4. Luồng rẽ nhánh / Thay thế (Alternative Flows)
* **3.1.4.1. Số điện thoại đã tồn tại trên hệ thống:**
  * Tại bước 6, nếu hệ thống phát hiện số điện thoại nhập vào đã liên kết với một CIF đang hoạt động tại ABC Bank:
    * Hệ thống dừng luồng đăng ký, hiển thị thông báo: *"Số điện thoại này đã được đăng ký tài khoản tại ABC Bank. Vui lòng sử dụng chức năng Đăng nhập hoặc Khôi phục mật khẩu để tiếp tục sử dụng dịch vụ."*
    * Hệ thống hiển thị nút chuyển tiếp đến màn hình Đăng nhập và Khôi phục mật khẩu.

#### 3.1.5. Luồng ngoại lệ (Exception Flows)
* **3.1.5.1. Nhập sai OTP quá số lần quy định (Quy tắc BR-07):**
  * Tại bước 9, nếu khách hàng nhập sai mã OTP liên tiếp quá 3 lần:
    * Hệ thống dừng luồng xác thực, hiển thị thông báo lỗi: *"Quý khách đã nhập sai mã OTP quá 3 lần liên tiếp. Vì lý do bảo mật, số điện thoại này sẽ bị tạm khóa đăng ký trực tuyến trong vòng 30 phút."*
    * Hệ thống cập nhật trạng thái số điện thoại này trên hệ thống eKYC là "Tạm khóa do nhập sai OTP", ghi nhận ID thiết bị và kết thúc phiên làm việc.
* **3.1.5.2. OTP hết hạn sử dụng:**
  * Tại bước 8, nếu bộ đếm ngược kết thúc (sau 120 giây) mà khách hàng chưa nhập mã OTP:
    * Hệ thống vô hiệu hóa mã OTP cũ.
    * Hiển thị nút "Gửi lại mã OTP" trên giao diện.
    * Nếu khách hàng bấm "Gửi lại mã OTP", hệ thống quay lại bước 7 để khởi tạo và gửi mã OTP mới.

#### 3.1.6. Điều kiện sau khi thực hiện (Postconditions)
* Số điện thoại và Email được xác minh thành công.
* Một phiên đăng ký eKYC tạm thời (eKYC Session) được khởi tạo trên hệ thống eKYC Gateway cùng thông tin SĐT và Email của khách hàng.

---

### 3.2. Phân hệ Tải ảnh Giấy tờ tùy thân & OCR (Citizen ID Upload & OCR)

#### 3.2.1. Mô tả (Description)
Chức năng này sử dụng Camera SDK tích hợp trong ứng dụng để hướng dẫn khách hàng chụp ảnh trực tiếp mặt trước và mặt sau của thẻ CCCD. Hệ thống tự động kiểm tra chất lượng hình ảnh đầu vào và sử dụng công nghệ OCR để trích xuất toàn bộ thông tin cá nhân văn bản, đồng thời tự động cắt ảnh chân dung thu nhỏ từ thẻ CCCD.

#### 3.2.2. Điều kiện tiên quyết (Preconditions)
* Khách hàng đã hoàn tất bước Xác thực OTP thành công (trạng thái phiên eKYC tạm thời đang hoạt động).
* Ứng dụng di động đã được khách hàng cấp quyền truy cập Camera của thiết bị.

#### 3.2.3. Luồng xử lý chính (Main Flow)
1. Hệ thống hiển thị màn hình hướng dẫn chụp mặt trước CCCD (Yêu cầu: đặt giấy tờ trong khung hình, chụp nơi đủ ánh sáng, không để bị mờ lóa, không bật flash).
2. Khách hàng đưa mặt trước CCCD vào trước camera.
3. Camera SDK tự động quét và đánh giá chất lượng ảnh chụp thời gian thực (Độ sáng, độ sắc nét, độ tương phản và góc chụp). Nếu đạt chuẩn, hệ thống tự động chụp ảnh mặt trước CCCD (hoặc khách hàng nhấn nút chụp khi hệ thống báo "Ảnh hợp lệ").
4. Hệ thống hiển thị ảnh chụp để khách hàng xác nhận. Khách hàng xác nhận ảnh rõ nét và bấm "Tiếp tục".
5. Hệ thống hiển thị màn hình hướng dẫn chụp mặt sau CCCD.
6. Khách hàng đưa mặt sau CCCD vào camera, hệ thống thực hiện tương tự như mặt trước và tự động chụp/xác nhận hình ảnh mặt sau.
7. Hệ thống chuyển 2 file ảnh mặt trước và mặt sau CCCD về Backend eKYC Gateway.
8. Backend gọi dịch vụ AI OCR để xử lý hình ảnh:
   * Trích xuất các trường thông tin: Số CCCD, Họ và tên, Ngày sinh, Giới tính, Quốc tịch, Quê quán, Địa chỉ thường trú, Ngày cấp, Nơi cấp, Hạn sử dụng.
   * Tự động cắt ảnh thẻ chân dung của khách hàng trên mặt trước CCCD và lưu trữ riêng.
9. Hệ thống điền tự động dữ liệu trích xuất được vào màn hình hiển thị thông tin cá nhân. Các trường thông tin cốt lõi (Số CCCD, Họ tên, Ngày sinh) sẽ bị khóa chế độ chỉnh sửa (Read-only). Các trường thông tin bổ sung (Địa chỉ liên hệ, nghề nghiệp, chức vụ) được hiển thị dưới dạng cho phép nhập/chỉnh sửa.
10. Khách hàng kiểm tra thông tin, bổ sung Địa chỉ liên lạc hiện tại, nghề nghiệp và nhấn "Xác nhận thông tin".
11. Hệ thống lưu trữ dữ liệu cá nhân trích xuất được vào trạng thái phiên eKYC và chuyển tiếp sang bước Xác thực khuôn mặt.

#### 3.2.4. Luồng rẽ nhánh / Thay thế (Alternative Flows)
* **3.2.4.1. Khách hàng sửa đổi thông tin không cốt lõi:**
  * Tại bước 10, nếu địa chỉ thường trú hoặc địa chỉ liên lạc bị thiếu chữ do lỗi OCR nhận diện dấu tiếng Việt, khách hàng có thể chọn vào ô nhập liệu tương ứng để chỉnh sửa thủ công.
  * Khi khách hàng bấm xác nhận, hệ thống lưu lại cả hai luồng dữ liệu: Thông tin gốc do OCR trích xuất và Thông tin do khách hàng đã chỉnh sửa thủ công để phục vụ công tác đối đối chiếu, kiểm toán sau này.

#### 3.2.5. Luồng ngoại lệ (Exception Flows)
* **3.2.5.1. Ảnh chụp chất lượng kém (Mờ, lóa, mất góc):**
  * Tại bước 3 hoặc bước 6, nếu hệ thống phân tích hình ảnh phát hiện ảnh chụp bị mờ (out of focus), lóa sáng nặng (flash reflection), bị mất góc hoặc mất biên của thẻ CCCD:
    * Hệ thống hiển thị cảnh báo lỗi chi tiết bằng tiếng Việt trên màn hình (Ví dụ: *"Ảnh chụp bị lóa sáng do ánh đèn. Vui lòng tắt flash và chụp ở nơi có ánh sáng dịu hơn"* hoặc *"Không nhận diện được đủ 4 góc của thẻ. Vui lòng đưa thẻ lại gần hơn và giữ yên tay"*).
    * Hệ thống hủy ảnh chụp lỗi và yêu cầu khách hàng thực hiện chụp lại từ bước bắt đầu của mặt giấy tờ đó.
* **3.2.5.2. Phát hiện ảnh chụp lại từ màn hình khác (Anti-spoofing):**
  * Tại bước 7, thuật toán phân tích hình ảnh phát hiện cấu trúc moiré, viền màn hình hoặc các đặc điểm chứng tỏ ảnh CCCD được chụp lại từ một màn hình thiết bị khác hoặc ảnh in photocopy màu:
    * Hệ thống từ chối ảnh chụp, ghi nhận lỗi "Giấy tờ giả mạo/chụp lại" vào nhật ký hệ thống.
    * Hiển thị thông báo: *"Giấy tờ tùy thân không hợp lệ. Quý khách vui lòng chụp trực tiếp từ giấy tờ gốc bản chính."* và yêu cầu thực hiện lại.
* **3.2.5.3. Phát hiện lỗi logic trên giấy tờ (Ví dụ: hết hạn sử dụng, dưới 18 tuổi):**
  * Tại bước 8, sau khi OCR trích xuất thông tin, hệ thống tự động kiểm tra logic nghiệp vụ:
    * **Giấy tờ hết hạn sử dụng (Quy tắc BR-02):** Nếu ngày Hạn sử dụng trên CCCD nhỏ hơn ngày hiện tại của hệ thống -> Báo lỗi: *"Giấy tờ tùy thân của Quý khách đã hết hạn sử dụng. Vui lòng sử dụng giấy tờ còn hạn."* và dừng luồng đăng ký.
    * **Dưới 18 tuổi (Quy tắc BR-01):** Nếu tính từ Ngày sinh trích xuất đến ngày hiện tại khách hàng chưa đủ 18 tuổi -> Báo lỗi: *"Rất tiếc, ABC Bank chỉ hỗ trợ mở tài khoản trực tuyến cho công dân từ đủ 18 tuổi trở lên."* và dừng luồng đăng ký.
    * **Số CCCD không hợp lệ:** Nếu số CCCD không có độ dài đúng 12 chữ số hoặc mã tỉnh/mã thế hệ không khớp theo quy tắc định dạng của Bộ Công An -> Báo lỗi: *"Không thể xác thực thông tin giấy tờ tùy thân. Vui lòng kiểm tra lại ảnh chụp hoặc liên hệ Hotline."* và yêu cầu chụp lại.

#### 3.2.6. Điều kiện sau khi thực hiện (Postconditions)
* Hình ảnh CCCD mặt trước/sau và ảnh chân dung cắt từ thẻ được tải lên hệ thống lưu trữ an toàn của ngân hàng dưới dạng mã hóa.
* Toàn bộ dữ liệu văn bản trích xuất được từ CCCD được chuẩn hóa và lưu trữ tạm trong phiên eKYC.

---

### 3.3. Phân hệ Xác thực khuôn mặt & Kiểm tra thực thể sống (Face Verification & Liveness Check)

#### 3.3.1. Mô tả (Description)
Phân hệ này thực hiện xác thực sinh trắc học khuôn mặt của khách hàng. Đầu tiên, hệ thống thực hiện kiểm tra thực thể sống (Liveness Check) để đảm bảo đối tượng đang thao tác trước camera là người thật thời gian thực. Sau đó, hệ thống thực hiện so khớp đặc điểm sinh trắc học khuôn mặt thực tế này với ảnh thẻ chân dung đã cắt từ CCCD ở bước trước đó để xác minh tính chính chủ.

#### 3.3.2. Điều kiện tiên quyết (Preconditions)
* Khách hàng đã hoàn thành phân hệ Tải ảnh Giấy tờ tùy thân & OCR và xác nhận thông tin cá nhân.
* Ứng dụng di động đã được khách hàng cấp quyền truy cập Camera trước của thiết bị.

#### 3.3.3. Luồng xử lý chính (Main Flow)
1. Hệ thống hiển thị giao diện hướng dẫn quét khuôn mặt (Yêu cầu: đưa khuôn mặt vào trong vòng tròn định vị, giữ khoảng cách 30-40cm, không đeo kính râm, mũ hoặc khẩu trang, chọn nơi đủ ánh sáng).
2. Khách hàng đưa khuôn mặt vào khung tròn hiển thị của camera trước.
3. Hệ thống bắt đầu quét và chỉ dẫn khách hàng thực hiện các cử động khuôn mặt ngẫu nhiên do thuật toán sinh ra (Ví dụ: *"Vui lòng quay mặt sang trái một góc nhỏ"*, *"Vui lòng chớp mắt"*, *"Vui lòng quay mặt sang phải"* hoặc quét 3D thụ động bằng cách tự động thay đổi cường độ sáng màn hình).
4. Hệ thống Liveness Check phân tích video/hình ảnh thời gian thực, phát hiện chuyển động cơ mặt, chiều sâu khuôn mặt và phản xạ ánh sáng để đảm bảo đây là người thật đang thao tác.
5. Sau khi xác nhận thực thể sống đạt yêu cầu (Genuine), hệ thống tự động ghi lại ảnh chân dung sinh trắc học sắc nét nhất của khách hàng.
6. Hệ thống eKYC Gateway gửi ảnh chân dung sinh trắc học này và ảnh chân dung cắt từ CCCD sang Hệ thống So khớp Khuôn mặt (Face Matching System).
7. Hệ thống Face Matching phân tích các điểm mốc sinh trắc học khuôn mặt, tính toán điểm số tương đồng (Confidence Score) và gửi trả về kết quả.
8. Điểm số tương đồng đạt mức **tối thiểu từ 85.0% trở lên** (Quy tắc BR-03): Hệ thống thông báo xác thực sinh trắc học thành công và chuyển sang bước Kiểm tra tuân thủ & Kích hoạt tài khoản.

#### 3.3.4. Luồng rẽ nhánh / Thay thế (Alternative Flows)
* Không có luồng thay thế cho bước này do đây là xác thực sinh trắc học nghiêm ngặt bắt buộc.

#### 3.3.5. Luồng ngoại lệ (Exception Flows)
* **3.3.5.1. Không vượt qua kiểm tra Liveness (Phát hiện giả mạo khuôn mặt):**
  * Tại bước 4, nếu hệ thống phát hiện hành vi giả mạo sinh trắc học (Sử dụng ảnh tĩnh in trên giấy, video phát lại trên điện thoại khác, đeo mặt nạ 3D hoặc sử dụng camera giả lập):
    * Hệ thống lập tức dừng luồng xác thực, ghi nhận mã lỗi "Spoofing Detected" vào nhật ký hệ thống kèm dữ liệu định danh phiên.
    * Hệ thống hiển thị thông báo lỗi chung: *"Xác thực khuôn mặt thất bại. Vui lòng thực hiện lại trực tiếp trước camera của thiết bị."* và yêu cầu thực hiện lại (tối đa 3 lần).
* **3.3.5.2. Điểm tương đồng khuôn mặt đạt dưới 85.0% (Không trùng khớp CCCD):**
  * Tại bước 8, nếu kết quả so khớp khuôn mặt giữa ảnh chụp Liveness và ảnh trên CCCD đạt điểm số dưới 85.0%:
    * Hệ thống ghi nhận lỗi "Face Matching Failed" và điểm số tương đồng cụ thể.
    * Ứng dụng hiển thị thông báo lỗi: *"Khuôn mặt của Quý khách không trùng khớp với ảnh trên giấy tờ tùy thân. Vui lòng đảm bảo chụp ở nơi đủ ánh sáng và không đeo phụ kiện che mặt."*
    * Hệ thống cho phép khách hàng thực hiện lại quy trình quét khuôn mặt (tối đa 3 lần thử).
* **3.3.5.3. Vượt quá số lần xác thực sinh trắc học thất bại (Quy tắc BR-07):**
  * Nếu tổng số lần xác thực sinh trắc học thất bại (bao gồm cả lỗi Liveness hoặc lỗi Face Matching dưới 85%) đạt **3 lần liên tiếp**:
    * Hệ thống dừng giao dịch eKYC trực tuyến, ghi nhận ID thiết bị và số điện thoại vào danh sách tạm khóa đăng ký.
    * Ứng dụng hiển thị thông báo: *"Vì lý do bảo mật, tài khoản đăng ký trực tuyến của Quý khách đã bị khóa tạm thời trong 24 giờ do thực hiện xác thực sinh trắc học thất bại nhiều lần. Vui lòng liên hệ Hotline 1900xxxx hoặc mang CCCD bản gốc ra chi nhánh ABC Bank gần nhất để được hỗ trợ."*

#### 3.3.6. Điều kiện sau khi thực hiện (Postconditions)
* Khuôn mặt của khách hàng được xác minh thành công là thực thể sống và chính chủ của giấy tờ tùy thân.
* Ảnh chân dung Liveness được lưu giữ an toàn kèm kết quả so khớp và điểm tin cậy trong phiên eKYC.

---

### 3.4. Phân hệ Kích hoạt tài khoản (Account Activation)

#### 3.4.1. Mô tả (Description)
Sau khi khách hàng hoàn thành định danh eKYC, hệ thống thực hiện kiểm tra các điều kiện an toàn, tuân thủ nghiệp vụ của ngân hàng (AML/PEP/Blacklist/Trùng lặp dữ liệu) một cách tự động. Nếu tất cả đều hợp lệ, hệ thống sẽ thực hiện gọi API sang Core Banking để tạo CIF, tạo số tài khoản thanh toán và cấp dịch vụ Ngân hàng số (Mobile Banking) đi kèm cho khách hàng tức thì.

#### 3.4.2. Điều kiện tiên quyết (Preconditions)
* Phiên eKYC của khách hàng đã hoàn tất thành công bước Xác thực khuôn mặt sinh trắc học và ảnh CCCD.
* Toàn bộ dữ liệu OCR, ảnh chụp giấy tờ, ảnh quét mặt đã được lưu trữ đầy đủ trong phiên giao dịch eKYC tạm thời.

#### 3.4.3. Luồng xử lý chính (Main Flow)
1. Hệ thống eKYC Gateway tự động thực hiện truy vấn thông tin khách hàng (Số CCCD, Họ tên, SĐT) sang hệ thống Quản lý Gian lận & Tuân thủ (Fraud & AML System) để thực hiện:
   * Đối chiếu với Danh sách đen (Blacklist) nội bộ của ABC Bank.
   * Đối chiếu với Danh sách cấm vận, phòng chống rửa tiền quốc tế và quốc gia (AML).
   * Đối chiếu với Danh sách những người có ảnh hưởng chính trị (PEP).
   * Kiểm tra xem Số CCCD này đã từng được liên kết với bất kỳ mã khách hàng (CIF) nào khác đang hoạt động tại ABC Bank chưa (Trùng lặp thông tin khách hàng - Quy tắc BR-05).
2. Khi kết quả phản hồi của hệ thống Fraud & AML trả về là "Hợp lệ" (Không nằm trong các danh sách cảnh báo rủi ro cao và không trùng lặp):
   * Hệ thống eKYC Gateway gọi API tạo CIF (mã khách hàng mới) sang hệ thống Core Banking gửi kèm thông tin cá nhân đã xác thực.
3. Core Banking khởi tạo mã CIF thành công và trả về mã kết quả thành công kèm số CIF mới.
4. Hệ thống eKYC Gateway tiếp tục gọi API tạo Tài khoản thanh toán trực tuyến trên Core Banking liên kết với CIF vừa tạo.
5. Core Banking tạo số tài khoản thanh toán ở trạng thái hoạt động (Active) thành công, trả về số tài khoản mới cho eKYC Gateway.
6. Hệ thống eKYC Gateway tự động thực hiện đăng ký dịch vụ Ngân hàng số (Mobile Banking) cho khách hàng với tên đăng nhập là Số điện thoại của khách hàng và tự động sinh mật khẩu tạm thời bảo mật.
7. Hệ thống gọi SMS Gateway gửi tin nhắn chứa thông tin số tài khoản mới mở và hướng dẫn kích hoạt dịch vụ, đồng thời gọi Mail Gateway gửi Email thông báo mở tài khoản thành công kèm thông tin chi tiết điều khoản sử dụng.
8. Ứng dụng di động hiển thị màn hình thông báo mở tài khoản thành công (Chúc mừng khách hàng kèm thông tin: Họ tên, Số tài khoản thanh toán vừa mở và hướng dẫn đăng nhập lần đầu).
9. Giao dịch eKYC kết thúc và chuyển trạng thái sang "Thành công hoàn toàn".

#### 3.4.4. Luồng rẽ nhánh / Thay thế (Alternative Flows)
* Không có luồng thay thế cho phân hệ kích hoạt do đây là luồng xử lý tự động bắt buộc của hệ thống.

#### 3.4.5. Luồng ngoại lệ (Exception Flows)
* **3.4.5.1. Khách hàng trùng lặp thông tin hoặc vi phạm quy tắc tuân thủ (AML/PEP/Blacklist):**
  * Tại bước 2, nếu hệ thống phát hiện số CCCD đã tồn tại CIF trên hệ thống, hoặc thông tin khách hàng trùng khớp với danh sách đen AML/PEP/Blacklist:
    * Hệ thống dừng quy trình mở tự động trực tuyến ngay lập tức.
    * Hệ thống lưu trữ hồ sơ đăng ký này vào trạng thái "Từ chối tự động - Chuyển hậu kiểm/quầy" kèm theo lý do vi phạm chi tiết.
    * Ứng dụng di động chỉ hiển thị thông báo chung mang tính an toàn bảo mật thông tin: *"Yêu cầu đăng ký mở tài khoản trực tuyến của Quý khách không thể xử lý tự động vào lúc này. Vui lòng mang theo Giấy tờ tùy thân bản chính đến chi nhánh/phòng giao dịch gần nhất của ABC Bank để được nhân viên hỗ trợ trực tiếp."*
* **3.4.5.2. Lỗi kết nối hệ thống Core Banking hoặc API lỗi:**
  * Tại bước 3 hoặc bước 5, nếu hệ thống Core Banking gặp sự cố không phản hồi API hoặc báo lỗi kết nối:
    * Hệ thống eKYC Gateway kích hoạt cơ chế Rollback tự động (hủy bỏ các thông tin tạm thời của phiên đăng ký hiện tại, không lưu trữ hồ sơ nửa vời để tránh rác dữ liệu sinh trắc học và thông tin cá nhân).
    * Ghi nhận log lỗi hệ thống kèm mã giao dịch eKYC.
    * Ứng dụng di động hiển thị thông báo: *"Hệ thống đang bận xử lý giao dịch. Quý khách vui lòng thực hiện lại sau ít phút hoặc liên hệ Tổng đài hỗ trợ 1900xxxx để được hỗ trợ kịp thời."*

#### 3.4.6. Điều kiện sau khi thực hiện (Postconditions)
* Mã CIF khách hàng mới và Số tài khoản thanh toán trực tuyến được khởi tạo chính thức trên Core Banking của ABC Bank.
* Tài khoản ở trạng thái hoạt động (Active) nhưng tự động áp dụng cấu hình hạn mức giao dịch eKYC trực tuyến (không quá 100.000.000 VND/tháng).
* Dịch vụ Ngân hàng số được đăng ký thành công và gửi thông tin đăng nhập tạm thời bảo mật đến khách hàng.

---

## 4. YÊU CẦU PHI CHỨC NĂNG (NON-FUNCTIONAL REQUIREMENTS)

Để đảm bảo hệ thống vận hành an toàn, ổn định và tuân thủ các quy định khắt khe của ngành ngân hàng, các yêu cầu phi chức năng được đặc tả chi tiết kèm theo tiêu chí nghiệm thu đo lường được dưới đây:

### 4.1. An ninh bảo mật (Security)
* **NFR-SEC-01 (Mã hóa dữ liệu truyền tải):** Toàn bộ dữ liệu trao đổi giữa thiết bị di động của khách hàng và eKYC Gateway, cũng như kết nối giữa các microservices nội bộ phải được truyền nhận qua giao thức HTTPS có mã hóa TLS 1.3 trở lên.
  * *Tiêu chí nghiệm thu:* Các công cụ kiểm thử bảo mật (như OWASP ZAP) không phát hiện bất kỳ kết nối nào sử dụng giao thức HTTP hoặc phiên bản TLS cũ (< 1.3).
* **NFR-SEC-02 (Mã hóa dữ liệu lưu trữ):** Toàn bộ thông tin định danh cá nhân nhạy cảm (PII) gồm Số CCCD, Họ tên, Ngày sinh, Địa chỉ thường trú và đặc biệt là tệp hình ảnh CCCD, ảnh sinh trắc học khuôn mặt phải được mã hóa khi lưu trữ trong cơ sở dữ liệu bằng thuật toán AES-256 (hoặc tương đương). Khóa mã hóa phải được quản lý thông qua hệ thống quản lý khóa HSM (Hardware Security Module).
  * *Tiêu chí nghiệm thu:* Dữ liệu thô khi truy vấn trực tiếp từ Database mà không qua tầng giải mã dịch vụ phải ở dạng chuỗi nhị phân/văn bản mã hóa hoàn toàn không thể đọc hiểu được.
* **NFR-SEC-03 (Chống tấn công trung gian & giả mạo thiết bị):** Mobile App phải tích hợp cơ chế SSL Pinning, Anti-tampering (chống dịch ngược/chỉnh sửa mã nguồn ứng dụng) và Anti-debugging để phát hiện các thiết bị đã bị Root/Jailbreak hoặc sử dụng camera giả lập (Virtual Camera).
  * *Tiêu chí nghiệm thu:* Ứng dụng tự động đóng lập tức và gửi cảnh báo về máy chủ nếu phát hiện đang chạy trên thiết bị đã bị Jailbreak/Root hoặc có tiến trình debug bên thứ ba can thiệp vào camera.

### 4.2. Hiệu năng (Performance)
* **NFR-PER-01 (Thời gian xử lý OCR):** Thời gian phản hồi của dịch vụ OCR từ khi backend nhận được ảnh chụp CCCD mặt trước/sau đến khi trả về kết quả trích xuất dạng văn bản phải $\le 2.0\text{ giây}$.
  * *Tiêu chí nghiệm thu:* Kiểm thử tải (Load Testing) với 100 yêu cầu OCR đồng thời ghi nhận thời gian phản hồi trung bình (Average Response Time) $\le 2.0\text{ giây}$ (ở mức phần trăm thứ 95 - 95th Percentile).
* **NFR-PER-02 (Thời gian xử lý sinh trắc học):** Tổng thời gian thực hiện Liveness Check và đối khớp Face Matching từ khi nhận được ảnh chân dung quét thực tế đến khi trả về điểm so khớp tương đồng phải $\le 3.0\text{ giây}$.
  * *Tiêu chí nghiệm thu:* Thực hiện Load Testing ghi nhận thời gian phản hồi trung bình xử lý sinh trắc học $\le 3.0\text{ giây}$ ở mức 95th Percentile.
* **NFR-PER-03 (Tổng thời gian eKYC đầu-cuối - End-to-End Latency):** Tính từ khi khách hàng nhấn nút "Hoàn tất đăng ký mở tài khoản" (sau khi quét mặt xong) đến khi ứng dụng hiển thị màn hình chúc mừng mở tài khoản thành công phải $\le 15.0\text{ giây}$ (bao gồm cả thời gian kiểm tra tuân thủ, gọi API tạo CIF/Tài khoản trên Core Banking và gửi SMS thông báo).
  * *Tiêu chí nghiệm thu:* Kiểm thử trong điều kiện mạng 4G tiêu chuẩn của Việt Nam, tổng thời gian trung bình hoàn thành luồng cuối $\le 15.0\text{ giây}$.

### 4.3. Độ khả dụng (Availability)
* **NFR-AVA-01 (Tỷ lệ Uptime của dịch vụ):** Hệ thống eKYC phải cam kết độ sẵn sàng hoạt động tối thiểu đạt **99.9%** trên cả năm (thời gian ngừng dịch vụ ngoài kế hoạch không quá 8.76 giờ/năm).
  * *Tiêu chí nghiệm thu:* Báo cáo uptime hằng tháng từ hệ thống giám sát hạ tầng (Prometheus/Grafana) đạt tỷ lệ khả dụng $\ge 99.9\%$.
* **NFR-AVA-02 (Lịch bảo trì hệ thống):** Hệ thống hoạt động liên tục 24/7/365. Các hoạt động nâng cấp, bảo trì hệ thống định kỳ chỉ được phép thực hiện vào khung giờ thấp điểm (từ 01:00 AM đến 03:00 AM) và phải hiển thị thông báo trên ứng dụng trước thời điểm bảo trì tối thiểu 24 giờ.
  * *Tiêu chí nghiệm thu:* Không có lịch dừng hệ thống vào khung giờ hành chính (08:00 AM - 10:00 PM).

### 4.4. Độ tin cậy (Reliability)
* **NFR-REL-01 (Tỷ lệ lỗi hệ thống - System Error Rate):** Tỷ lệ giao dịch eKYC bị lỗi hệ thống (không bao gồm các lỗi do khách hàng thao tác sai hoặc lỗi đường truyền mạng phía thiết bị người dùng) phải nhỏ hơn **0.1%** trên tổng số giao dịch mở tài khoản.
  * *Tiêu chí nghiệm thu:* Thống kê trong môi trường Production hằng tháng, số lượng giao dịch gặp lỗi hệ thống (mã lỗi HTTP 5xx từ API Gateway) chiếm tỷ lệ $< 0.1\%$.
* **NFR-REL-02 (Khả năng phục hồi sự cố):** 
  * Thời gian phục hồi hệ thống khi có sự cố nghiêm trọng (RTO) phải $\le 30\text{ phút}$.
  * Mục tiêu tổn thất dữ liệu tối đa (RPO) phải bằng 0 (Áp dụng cơ chế sao lưu dữ liệu giao dịch thời gian thực và đồng bộ dữ liệu giữa các máy chủ dự phòng - Active-Active Replication).
  * *Tiêu chí nghiệm thu:* Thực hiện kiểm thử diễn tập khắc phục thảm họa (Disaster Recovery Drill), thời gian chuyển đổi sang hệ thống dự phòng và khôi phục hoạt động bình thường dưới 30 phút mà không làm mất mát hoặc sai lệch bất kỳ bản ghi dữ liệu giao dịch nào.

### 4.5. Khả năng mở rộng (Scalability)
* **NFR-SCA-01 (Số lượng người dùng đồng thời - Concurrency):** Hệ thống eKYC phải đáp ứng tối thiểu **5.000 người dùng** thực hiện quy trình định danh đồng thời tại một thời điểm mà không bị nghẽn mạng hay treo ứng dụng.
  * *Tiêu chí nghiệm thu:* Thực hiện kiểm thử hiệu năng tải (Stress Testing) giả lập 5.000 người dùng đồng thời (Virtual Users) gửi yêu cầu thực hiện eKYC, hệ thống hoạt động ổn định và không phát sinh lỗi quá tải.
* **NFR-SCA-02 (Khả năng xử lý giao dịch - Throughput):** Tốc độ xử lý của hệ thống phải đạt tối thiểu **200 TPS** ở trạng thái tải bình thường và hạ tầng ứng dụng (Kubernetes/Cloud) phải có khả năng tự động co giãn (Auto-scaling) mở rộng quy mô tài nguyên (CPU, RAM) lên gấp 3 lần trong vòng 5 phút khi tải tăng đột biến.
  * *Tiêu chí nghiệm thu:* Khi kiểm thử tăng tốc độ tải từ 50 TPS lên 200 TPS, các pod dịch vụ trên Kubernetes tự động nhân bản (Scale out) để đáp ứng tải mà không cần can thiệp thủ công.

### 4.6. Quyền riêng tư (Privacy)
* **NFR-PRI-01 (Tuân thủ Nghị định 13/2023/NĐ-CP):** Ứng dụng bắt buộc phải hiển thị rõ ràng điều khoản thu thập, xử lý thông tin cá nhân và dữ liệu sinh trắc học và chỉ tiến hành eKYC khi khách hàng thực hiện hành động đồng ý một cách chủ động (tích chọn).
  * *Tiêu chí nghiệm thu:* Màn hình đồng ý điều khoản luôn xuất hiện đầu tiên trước khi kích hoạt camera hoặc chụp ảnh; có nhật ký ghi nhận thời điểm khách hàng bấm đồng ý tương ứng với SĐT/phiên đăng ký.
* **NFR-PRI-02 (Che dấu dữ liệu nhạy cảm - Data Masking):** Trên các giao diện hiển thị cho nhân viên hậu kiểm hoặc trong các báo cáo xuất ra từ hệ thống, các thông tin nhạy cảm như Số điện thoại, Số CCCD bắt buộc phải được che dấu một phần (Ví dụ: Số CCCD chỉ hiển thị 6 chữ số đầu và 3 chữ số cuối `037199***342`, Số điện thoại chỉ hiển thị 4 chữ số đầu và 3 chữ số cuối `0987***345`).
  * *Tiêu chí nghiệm thu:* Không hiển thị dữ liệu thô (plain-text) đầy đủ của SĐT và CCCD trên bất kỳ màn hình quản trị hoặc báo cáo định kỳ nào (trừ trường hợp người dùng quản trị có quyền đặc biệt được phê duyệt).

### 4.7. Nhật ký kiểm toán (Audit Logging)
* **NFR-AUD-01 (Ghi nhật ký chi tiết giao dịch):** Hệ thống phải ghi nhận đầy đủ tất cả các bước thao tác của người dùng và phản hồi của hệ thống bao gồm: IP truy cập, ID thiết bị (Device ID), Hệ điều hành thiết bị, Mã phiên giao dịch eKYC, Thời điểm bắt đầu/kết thúc giao dịch, Mã phản hồi và trạng thái của từng bước (OCR, Liveness, Face Matching, Core Banking).
  * *Tiêu chí nghiệm thu:* File log kiểm toán chứa đầy đủ các trường thông tin quy định cho mỗi giao dịch eKYC và có cấu trúc rõ ràng để dễ dàng phân tích (định dạng JSON).
* **NFR-AUD-02 (Thời gian lưu trữ và Tính toàn vẹn):** Log giao dịch eKYC và dữ liệu định danh phải được lưu trữ tối thiểu **05 năm** theo quy định của Luật Phòng chống rửa tiền. Hệ thống log phải được phân quyền nghiêm ngặt, thiết lập ở chế độ Chỉ đọc (Read-Only) đối với toàn bộ nhân viên vận hành, ngăn chặn mọi hành vi chỉnh sửa hoặc xóa log.
  * *Tiêu chí nghiệm thu:* Nhân viên vận hành hệ thống (kể cả quản trị viên hệ thống - System Admin) không có quyền thực hiện các câu lệnh UPDATE/DELETE hoặc xóa file log trên phân vùng lưu trữ nhật ký kiểm toán.

### 4.8. Tuân thủ (Compliance)
* **NFR-COM-01 (Tuân thủ Thông tư 16/2020/TT-NHNN):** Hệ thống tự động áp dụng hạn mức giao dịch trực tuyến cho các tài khoản mở bằng eKYC là tối đa 100.000.000 VND/tháng/khách hàng. Trường hợp nâng hạn mức bắt buộc phải yêu cầu xác thực trực tiếp tại quầy hoặc thông qua các kênh xác thực được cấp phép bổ sung.
  * *Tiêu chí nghiệm thu:* Kiểm thử hệ thống Core Banking chặn các giao dịch chuyển tiền ra ngoài nếu tổng giá trị giao dịch của tài khoản eKYC trong tháng hiện tại vượt quá 100.000.000 VND.

### 4.9. Khả năng tiếp cận & Tương thích (Accessibility & Compatibility)
* **NFR-ACS-01 (Hướng dẫn người dùng đa phương tiện):** Giao diện camera chụp ảnh CCCD và quét khuôn mặt phải có chỉ dẫn trực quan bằng cả văn bản tiếng Việt rõ ràng, hình ảnh mô phỏng động và âm thanh/giọng nói hướng dẫn (Ví dụ: *"Vui lòng đưa giấy tờ lại gần hơn"*, *"Vui lòng quay mặt sang phải"*).
  * *Tiêu chí nghiệm thu:* Kiểm thử trải nghiệm người dùng xác nhận có giọng nói hướng dẫn phát ra tương ứng với các trạng thái thao tác trên màn hình.
* **NFR-ACS-02 (Độ tương thích thiết bị):** Mobile App phải hoạt động ổn định trên ít nhất 95% các dòng điện thoại thông minh phổ biến tại Việt Nam chạy hệ điều hành iOS từ phiên bản 14.0 trở lên và Android từ phiên bản 9.0 trở lên.
  * *Tiêu chí nghiệm thu:* Kiểm thử độ tương thích (Compatibility Testing) thành công trên danh sách tối thiểu 20 thiết bị di động phổ biến của các hãng Apple, Samsung, Oppo, Xiaomi, Vivo.

### 4.10. Khả năng bảo trì (Maintainability)
* **NFR-MNT-01 (Kiến trúc Microservices):** Hệ thống eKYC phải được thiết kế và phát triển theo mô hình kiến trúc Microservices độc lập (Module Đăng ký, Module OCR, Module Sinh trắc học, Module kết nối Core Banking, Module Hậu kiểm). Mỗi dịch vụ có thể được nâng cấp, vá lỗi và triển khai độc lập mà không ảnh hưởng đến hoạt động của các dịch vụ khác.
  * *Tiêu chí nghiệm thu:* Có thể thực hiện CI/CD triển khai phiên bản mới của Module OCR mà không cần khởi động lại hoặc làm gián đoạn Module Đăng ký hay Module Sinh trắc học.
* **NFR-MNT-02 (Hệ thống Quản lý Quy tắc - Rules Engine):** Các tham số nghiệp vụ cốt lõi như Ngưỡng điểm so khớp sinh trắc học (mặc định $\ge 85.0\%$), số lần chụp ảnh/xác thực lỗi tối đa (mặc định 3 lần), thời gian hiệu lực mã OTP (mặc định 120 giây) phải được quản lý tập trung trên một Rules Engine. Hệ thống cho phép thay đổi các tham số này thông qua giao diện quản trị Admin Portal bởi người dùng được phân quyền mà không yêu cầu chỉnh sửa mã nguồn hoặc phát hành bản cập nhật ứng dụng Mobile App mới.
  * *Tiêu chí nghiệm thu:* Thay đổi ngưỡng điểm so khớp từ 85% lên 90% trên Admin Portal có hiệu lực lập tức đối với các giao dịch eKYC mới phát sinh mà không cần deploy lại code hay cập nhật ứng dụng trên App Store/Google Play.

---

## 5. SƠ ĐỒ THỊ GIÁC (VISUAL DIAGRAM)

### 5.1. Sơ đồ ca sử dụng (Use Case Diagram)
Dưới đây là sơ đồ ca sử dụng (Use Case Diagram) cho hệ thống eKYC mở tài khoản trực tuyến của ABC Bank. Sơ đồ mô tả các tác nhân chính và phụ tương tác với các chức năng cốt lõi của hệ thống eKYC.

```mermaid
graph LR
    %% Định nghĩa Actors
    subgraph Actors [Tác nhân Hệ thống]
        Customer((Khách hàng))
        OpsOfficer((Kiểm soát viên Hậu kiểm))
        
        OCRSystem[Hệ thống OCR]:::supportSystem
        LivenessSystem[Hệ thống Liveness]:::supportSystem
        MatchSystem[Hệ thống So khớp]:::supportSystem
        FraudSystem[Hệ thống Fraud/AML]:::supportSystem
        CoreSystem[Hệ thống Core Banking]:::supportSystem
    end

    %% Định nghĩa Use Cases
    subgraph eKYC_System [Hệ thống eKYC mở tài khoản trực tuyến]
        UC1((UC-01: Đăng ký & Xác thực OTP)):::usecase
        UC2((UC-02: Chụp ảnh & Trích xuất OCR)):::usecase
        UC3((UC-03: Xác thực Liveness Check)):::usecase
        UC4((UC-04: So khớp khuôn mặt AI)):::usecase
        UC5((UC-05: Kiểm tra tuân thủ & AML)):::usecase
        UC6((UC-06: Tự động mở CIF & Tài khoản)):::usecase
        UC7((UC-07: Đăng ký & Kích hoạt Ngân hàng số)):::usecase
        UC8((UC-08: Hậu kiểm hồ sơ eKYC)):::usecase
    end

    %% Tương tác của Khách hàng
    Customer --> UC1
    Customer --> UC2
    Customer --> UC3
    Customer --> UC6

    %% Tương tác của Kiểm soát viên
    OpsOfficer --> UC8

    %% Quan hệ giữa các Use Cases
    UC2 -.-> |include| UC4
    UC3 -.-> |include| UC4
    UC6 -.-> |include| UC5
    UC6 -.-> |include| UC7

    %% Kết nối hệ thống hỗ trợ (Supporting Systems)
    UC2 --> OCRSystem
    UC3 --> LivenessSystem
    UC4 --> MatchSystem
    UC5 --> FraudSystem
    UC6 --> CoreSystem
    UC7 --> CoreSystem

    %% Tùy chỉnh màu sắc (Styling)
    classDef usecase fill:#E0F2FE,stroke:#0284C7,stroke-width:2px,color:#0369A1;
    classDef supportSystem fill:#F3F4F6,stroke:#4B5563,stroke-width:2px,color:#111827;
    
    linkStyle default stroke:#0284C7,stroke-width:1.5px;
```

---
*Tài liệu Đặc tả Yêu cầu Phần mềm (SRS) này là tài sản bảo mật của ABC Bank. Nghiêm cấm sao chép, phân phối khi không được sự đồng ý bằng văn bản của Ban dự án.*
