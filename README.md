# Lab 06 – RESTful API & Retrofit (FakeStoreAPI)

- **Sinh viên:** Vũ Nguyễn Đức Trí – MSSV: 2500115657
- **Lớp:** CNTT – VLSC
- **Môn:** Phát triển Ứng dụng Di động Tích hợp AI

## Chức năng
- Kết nối tới API công khai [FakeStoreAPI](https://fakestoreapi.com/products) lấy danh sách sản phẩm và hiển thị lên `RecyclerView` (`CardView` + ảnh tải bằng Coil).
- Xử lý trạng thái giao diện (UI State): hiển thị `ProgressBar` khi đang tải dữ liệu và hiển thị màn hình cảnh báo lỗi (`tvError`) kèm nút **Thử lại** (`btnRetry`) khi mất mạng / lỗi kết nối.
- **Bài tập mở rộng (`DetailActivity`):** Khi bấm vào một sản phẩm trong `RecyclerView`, truyền `product.id` sang `DetailActivity` và gọi endpoint `@GET("products/{id}")` (với `@Path("id")`) để hiển thị ảnh, danh mục, giá, đánh giá (`rating.rate`, `rating.count`) và mô tả chi tiết (`description`).

## Kiến trúc & Công nghệ
- **Ngôn ngữ:** Kotlin (minSdk 24, ViewBinding, Edge-to-Edge).
- **Kiến trúc MVVM + Coroutines:**
  `ApiService (Retrofit)` → `ProductRepository (Dispatchers.IO)` → `ProductViewModel` / `ProductDetailViewModel (LiveData)` → `MainActivity` / `DetailActivity`.
- **Thư viện:** Retrofit `2.11.0`, Gson Converter, OkHttp Logging Interceptor `4.12.0`, Kotlin Coroutines `1.9.0`, Lifecycle ViewModel/LiveData `2.8.7`, RecyclerView `1.4.0`, Coil `2.7.0`.

## Minh chứng chạy ứng dụng (Screenshots)
### Danh sách sản phẩm (`MainActivity`)
![Danh sách sản phẩm FakeStoreAPI](docs/screen_product_list.png)

### Chi tiết sản phẩm (`DetailActivity` – Bài tập mở rộng)
![Chi tiết sản phẩm FakeStoreAPI](docs/screen_product_detail.png)

## Hướng dẫn chạy
1. Clone repo:
   ```bash
   git clone https://github.com/DucTri-2007/Lab6_Retrofit_API_VuNguyenDucTri_2500115657.git
   ```
2. Mở dự án bằng Android Studio → Sync Gradle → Run app trên Emulator hoặc thiết bị Android có kết nối Internet.
3. Hoặc build APK debug bằng Gradle:
   ```powershell
   .\gradlew.bat assembleDebug
   ```
