/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

import { CheckCircle2, FileCode2, FolderTree, GitBranch, Package, ShieldCheck } from 'lucide-react';

const MIXIN_TARGETS = [
  {
    mixin: 'TitleScreenMixin',
    target: 'TitleScreen#init (class_624.method_1044)',
    hook: '@Inject(HEAD)',
    role: 'Kích hoạt bản vá đúng 1 lần ngay trước khi màn hình chính dựng nút và đo độ rộng chữ.',
  },
  {
    mixin: 'MinecraftClientMixin',
    target: 'MinecraftClient#initializeGame (class_1600.method_2921)',
    hook: '@Inject(TAIL)',
    role: 'Điểm dự phòng nếu khởi chạy bỏ qua màn hình chính (ví dụ kết nối thẳng server qua tham số).',
  },
  {
    mixin: 'LanguageManagerMixin',
    target: 'LanguageManager#forcesUnicodeFont (class_1666.method_5938)',
    hook: '@Inject(RETURN)',
    role: 'Đảm bảo mã ngôn ngữ vi_VN (không phân biệt hoa thường) luôn được nhận diện là Unicode.',
  },
  {
    mixin: 'TextRendererAccessor',
    target: 'TextRenderer#readGlyphSizes (class_370.method_4942)',
    hook: '@Invoker',
    role: 'Đồng bộ lại bảng kích thước glyph Unicode (font/glyph_sizes.bin) sau khi bật cờ Unicode.',
  },
];

const REPO_TREE = `btw-vn-font-fix/
├── .github/workflows/build.yml
├── gradle/wrapper/
│   ├── gradle-wrapper.jar
│   └── gradle-wrapper.properties
├── src/main/
│   ├── java/com/btwvnfontfix/
│   │   ├── StartupFontFixer.java
│   │   └── mixin/
│   │       ├── LanguageManagerMixin.java
│   │       ├── MinecraftClientMixin.java
│   │       ├── TextRendererAccessor.java
│   │       └── TitleScreenMixin.java
│   └── resources/
│       ├── btw-vn-font-fix.mixins.json
│       └── fabric.mod.json
├── build.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── LICENSE
├── README.md
└── settings.gradle`;

export default function App() {
  return (
    <div className="min-h-screen bg-stone-950 text-stone-100 px-6 py-10">
      <div className="mx-auto max-w-4xl space-y-8">
        <header className="border-b border-stone-800 pb-6">
          <div className="flex items-center gap-3 text-emerald-400 text-sm font-medium mb-2">
            <Package className="w-4 h-4" />
            <span>Legacy Fabric 1.6.4 · Client-Side Only · Java 17–21</span>
          </div>
          <h1 className="text-3xl font-bold tracking-tight text-stone-50">
            BTW VN Font Fix
          </h1>
          <p className="mt-2 text-stone-400 leading-relaxed">
            Mod Mixin độc lập khắc phục lỗi hiển thị font tiếng Việt (Unicode) khi mới khởi động
            <span className="text-stone-200 font-medium"> Better Than Wolves: Community Edition 3.1.1</span>.
          </p>
        </header>

        <section className="grid grid-cols-1 md:grid-cols-3 gap-4">
          <div className="rounded-lg border border-stone-800 bg-stone-900/70 p-4">
            <div className="flex items-center gap-2 text-emerald-400 font-medium text-sm">
              <CheckCircle2 className="w-4 h-4" />
              <span>Đã biên dịch sạch lỗi</span>
            </div>
            <p className="mt-2 font-mono text-xs text-stone-300">
              build/libs/btw-vn-font-fix-1.0.0+1.6.4.jar
            </p>
          </div>

          <div className="rounded-lg border border-stone-800 bg-stone-900/70 p-4">
            <div className="flex items-center gap-2 text-amber-400 font-medium text-sm">
              <ShieldCheck className="w-4 h-4" />
              <span>Tương thích BTW CE 3.1.1</span>
            </div>
            <p className="mt-2 text-xs text-stone-300">
              Không dùng @Overwrite, không phụ thuộc legacy-fabric-api hay file JAR BTW cục bộ.
            </p>
          </div>

          <div className="rounded-lg border border-stone-800 bg-stone-900/70 p-4">
            <div className="flex items-center gap-2 text-sky-400 font-medium text-sm">
              <GitBranch className="w-4 h-4" />
              <span>GitHub Actions & Releases</span>
            </div>
            <p className="mt-2 text-xs text-stone-300">
              Tự động build Java 17, xuất Artifact và phát hành thẳng file .jar lên GitHub Releases.
            </p>
          </div>
        </section>

        <section className="space-y-3">
          <h2 className="flex items-center gap-2 text-lg font-semibold text-stone-100">
            <FileCode2 className="w-5 h-5 text-emerald-400" />
            <span>Các điểm can thiệp Mixin (Intermediary Gen 1)</span>
          </h2>
          <div className="overflow-hidden rounded-lg border border-stone-800">
            <table className="w-full text-left text-sm">
              <thead className="bg-stone-900 text-stone-400 text-xs uppercase">
                <tr>
                  <th className="px-4 py-3">Mixin</th>
                  <th className="px-4 py-3">Mục tiêu 1.6.4</th>
                  <th className="px-4 py-3">Kiểu chèn</th>
                  <th className="px-4 py-3">Vai trò</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-stone-800 bg-stone-950/60">
                {MIXIN_TARGETS.map((item) => (
                  <tr key={item.mixin}>
                    <td className="px-4 py-3 font-mono text-xs text-emerald-300">{item.mixin}</td>
                    <td className="px-4 py-3 font-mono text-xs text-stone-200">{item.target}</td>
                    <td className="px-4 py-3 font-mono text-xs text-amber-300">{item.hook}</td>
                    <td className="px-4 py-3 text-xs text-stone-300">{item.role}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </section>

        <section className="space-y-3">
          <h2 className="flex items-center gap-2 text-lg font-semibold text-stone-100">
            <FolderTree className="w-5 h-5 text-sky-400" />
            <span>Cấu trúc thư mục đẩy lên GitHub</span>
          </h2>
          <pre className="overflow-x-auto rounded-lg border border-stone-800 bg-stone-900/80 p-4 font-mono text-xs leading-relaxed text-stone-200">
            {REPO_TREE}
          </pre>
        </section>
      </div>
    </div>
  );
}
