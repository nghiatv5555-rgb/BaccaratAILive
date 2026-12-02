# BACCARAT AI LIVE — Android native (Kotlin + Jetpack Compose)

## Trạng thái: ĐỢT 1 (mã nguồn hoàn tất, chưa build trong môi trường của Claude)

Môi trường làm việc của Claude bị chặn truy cập Google Maven, Maven Central, Gradle và Android SDK,
nên không chạy được `assembleDebug` tại chỗ. Hãy build bằng một trong hai cách dưới đây.

### Cách A — GitHub Actions (không cần cài gì trên máy)
1. Tạo repo GitHub mới (private), đẩy toàn bộ thư mục này lên.
2. Vào tab **Actions** → workflow **Build debug APK** chạy tự động (hoặc bấm *Run workflow*).
3. Khi chạy xong (~5–8 phút), mở lần chạy đó → mục **Artifacts** → tải `BaccaratAILive-debug-apk`.
4. Giải nén, được file `app-debug.apk`.

### Cách B — Android Studio
1. Android Studio (bản 2025.1 trở lên) → **Open** → chọn thư mục `BaccaratAILive`.
2. Chờ Gradle sync (tự tải AGP 8.12, Kotlin 2.2, SDK 36).
3. **Build → Build App Bundle(s)/APK(s) → Build APK(s)**.
4. APK nằm ở `app/build/outputs/apk/debug/app-debug.apk`.
   Dòng lệnh: `./gradlew assembleDebug`.

### Cài lên điện thoại
1. Chép `app-debug.apk` vào điện thoại (Zalo/Drive/cáp USB).
2. Mở file → cho phép **Cài ứng dụng không rõ nguồn** cho trình quản lý file đó.
3. Cài đặt → mở **Baccarat AI Live**.
   Hoặc qua USB: `adb install -r app-debug.apk`.

## Phạm vi Đợt 1
| Hạng mục | Trạng thái |
|---|---|
| Dự án Android native (Kotlin, Compose, Material 3, MVVM) | ✅ |
| Home: logo, trạng thái hệ thống, START LIVE, FLOATING WINDOW, HISTORY, SETTINGS | ✅ |
| Trạng thái camera / overlay / thông báo — đọc thật từ hệ thống, tự cập nhật khi quay lại app | ✅ |
| Nút cấp quyền camera, overlay, thông báo đúng thời điểm | ✅ |
| Điều hướng Home → Live / History / Settings | ✅ |
| Settings lưu thật: số bộ bài (1/2/4/6/8), FPS, hành vi khi đóng cửa sổ nổi | ✅ |
| History: trạng thái trống thật (không dữ liệu giả) | ✅ |
| MediaProjection, Foreground Service, cửa sổ nổi | ⏳ Đợt 2 |
| CameraX, OpenCV, nhận diện | ⏳ Đợt 3–4 |
| Luật Baccarat, Shoe, xác suất, Room | ⏳ Đợt 5 |

## Cấu trúc
```
app/src/main/java/com/baccaratai/live/
├── MainActivity.kt
├── core/permissions/PermissionChecker.kt     # đọc quyền thật, intent tới cài đặt hệ thống
├── data/settings/SettingsRepository.kt       # lưu cài đặt (SharedPreferences)
└── ui/
    ├── theme/Theme.kt                        # Dark Mode, màu Banker/Player/Tie, vàng gold
    ├── components/Components.kt              # Logo vẽ bằng Canvas, StatusRow, SectionCard
    ├── navigation/AppNavHost.kt
    ├── home/HomeScreen.kt + HomeViewModel.kt
    ├── live/LiveScreen.kt                    # quy trình + hướng dẫn START LIVE
    ├── history/HistoryScreen.kt
    └── settings/SettingsScreen.kt
```

## Thông số
- applicationId (debug): `com.baccaratai.live.debug`
- minSdk 26 (Android 8.0), targetSdk 35, compileSdk 36
- AGP 8.12.0 · Kotlin 2.2.0 · Gradle 8.14.3 · Compose BOM 2025.06.01 · JDK 17

## Danh sách kiểm tra cho người dùng (trước khi sang Đợt 2)
- [ ] Cài được APK, mở ra thấy trang chủ tối, logo vàng, nút START LIVE lớn.
- [ ] Bấm CẤP QUYỀN cạnh Overlay → mở đúng màn hình cài đặt → bật → quay lại thấy “Đã cấp quyền”.
- [ ] Cấp quyền Camera và Thông báo → trạng thái đổi sang xanh.
- [ ] START LIVE / HISTORY / SETTINGS mở đúng màn hình, nút quay lại hoạt động.
- [ ] Đổi số bộ bài trong Settings → thoát app → mở lại vẫn giữ lựa chọn.
