# Lab 06 – RESTful API & Retrofit (FakeStoreAPI)

- **Sinh viên:** Vũ Nguyễn Đức Trí – MSSV: 2500115657
- **Lớp:** CNTT – VLSC
- **Môn:** Phát triển Ứng dụng Di động Tích hợp AI

## Chức năng
- Kết nối tới API công khai [FakeStoreAPI](https://fakestoreapi.com/products) lấy danh sách sản phẩm và hiển thị lên `RecyclerView` (`CardView` + ảnh tải bằng Coil).
- Xử lý trạng thái giao diện (UI State): hiển thị `ProgressBar` khi đang tải dữ liệu và hiển thị màn hình cảnh báo lỗi kèm nút **Thử lại** khi mất mạng / lỗi kết nối.
- **Bài tập mở rộng (`DetailActivity`):** Khi nhấn vào một sản phẩm trong danh sách, truyền `product.id` sang `DetailActivity` và gọi endpoint `@GET("products/{id}")` (với `@Path("id")`) để hiển thị ảnh, danh mục, giá, đánh giá (`rating.rate`, `rating.count`) và mô tả chi tiết (`description`).

## Kiến trúc & Công nghệ
- **Ngôn ngữ:** Kotlin (Android SDK 37, minSdk 24, ViewBinding, Edge-to-Edge).
- **Kiến trúc MVVM + Coroutines:**
  `ApiService (Retrofit)` → `ProductRepository (Dispatchers.IO)` → `ViewModel (LiveData)` → `MainActivity` / `DetailActivity`.
- **Thư viện:** Retrofit `2.11.0`, Gson Converter, OkHttp Logging Interceptor `4.12.0`, Kotlin Coroutines `1.9.0`, Lifecycle ViewModel/LiveData `2.8.7`, RecyclerView `1.4.0`, Coil `2.7.0`.

## Minh chứng chạy ứng dụng (Screenshots / GIF)
> Lưu ý: Mở ứng dụng trên Emulator/thiết bị thật và chụp màn hình (hoặc quay GIF) các trạng thái sau để bổ sung minh chứng vào thư mục `docs/` và nhúng lại vào mục này:
> 1. **Danh sách sản phẩm** tải thành công từ FakeStoreAPI (kèm Logcat `OkHttp`).
> 2. **Trạng thái đang tải** (`ProgressBar` xoay khi mạng chậm).
> 3. **Trạng thái mất kết nối mạng** (hiển thị thông báo lỗi và nút `Thử lại`).
> 4. **Màn hình chi tiết sản phẩm (`DetailActivity`)** hiển thị `description` và `rating`.

## Hướng dẫn chạy
1. Clone repo:
   ```bash
   git clone https://github.com/DucTri-2007/Lab6_Retrofit_API_VuNguyenDucTri_2500115657.git
   ```
2. Mở dự án bằng Android Studio → Sync Gradle → Run app trên Emulator hoặc thiết bị Android có kết nối Internet.
3. Hoặc kiểm tra build và unit test bằng Gradle:
   ```powershell
   .\gradlew.bat assembleDebug testDebugUnitTest
   ```
