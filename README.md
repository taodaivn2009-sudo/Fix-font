# BTW VN Font Fix (Legacy Fabric 1.6.4)

Mod vá lỗi độc lập phía **Client (`client-side only`)** dành cho **Minecraft 1.6.4 + Legacy Fabric Loader 0.20.1 + Better Than Wolves: Community Edition (BTW CE) 3.1.1** kèm addon dịch tiếng Việt (**BTW Translations**).

## Lỗi được khắc phục

Trong Minecraft 1.6.4 / BTW CE 3.1.1, hàm `MinecraftClient.initializeGame()` kiểm tra điều kiện cũ `MinecraftClient.class.getResource("/lang/" + language + ".lang") != null` trước khi bật cờ Unicode cho `TextRenderer`. Vì file ngôn ngữ 1.6.4 nằm trong `assets/.../lang/vi_VN.lang` (resource pack / addon), điều kiện trên trả về `null` và bỏ qua `setUnicode(...)`, khiến chữ tiếng Việt bị lỗi font mỗi lần mở game cho đến khi người chơi mở `GuiLanguage` bấm chọn lại **Tiếng Việt**.

Mod này tự động đồng bộ lại cờ Unicode/Bidi và bảng kích thước ký tự của `TextRenderer` **đúng 1 lần duy nhất lúc khởi động**, đồng thời đảm bảo `LanguageManager.forcesUnicodeFont()` luôn trả về `true` cho `vi_VN`.

## Cài đặt

1. Tải file `.jar` đã biên dịch từ mục **Releases** (hoặc **Actions -> Artifacts -> `btw-vn-font-fix-1.6.4`**).
2. Chép vào thư mục `mods/` cùng với `btw-fabric-3.1.1.jar` và addon dịch tiếng Việt.
3. Chỉ cần cài phía Client; có thể vào server BTW CE 3.1.1 gốc bình thường.

## Tự biên dịch cục bộ

```bash
chmod +x gradlew
./gradlew build --no-daemon
```

File thành phẩm nằm tại `build/libs/btw-vn-font-fix-1.0.0+1.6.4.jar`.
