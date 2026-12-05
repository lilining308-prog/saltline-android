# 盐线行动 · SALTLINE（安卓版）

《盐线行动》单文件 FPS 网页游戏的 Android 安装包工程：**轻量 WebView 内核封装**
（无 Electron 等重框架），全中文界面，虚拟摇杆 + 蓝牙手柄适配。

- 下载：见本仓库 [Releases](../../releases)（`盐线行动-安卓版.apk`）
- 姊妹仓库：**[盐线行动 · 网页版](https://github.com/lilining308-prog/saltline-web)**（游戏本体源码与玩法说明）
- 授权：MIT（见 [LICENSE](LICENSE)）

## 安装

下载 `盐线行动-安卓版.apk` 传到手机安装即可（需允许"安装未知来源应用"）。

## 操作（触屏 / 手柄）

- **左半屏拖动** = 虚拟摇杆移动；**右半屏拖动** = 视角
- 屏幕按钮：射击 / 换弹 / 跳跃 / 切枪
- **点击左侧武器名字即可切换枪械**（6 把枪点名切换）
- 蓝牙手柄可直接游玩
- 画质三档动态自适应，流畅度优先

## 工程结构

```
app/src/main/assets/game.html   游戏本体（与网页版仓库同源，随 APK 内嵌离线运行）
app/src/main/java/com/saltline/game/MainActivity.java   WebView 壳（横屏沉浸式 + 触控适配）
app/src/main/res/               图标与中文应用名
```

## 自行构建

```
gradlew :app:assembleRelease
```

- 依赖：Android SDK 34、Java 17（Gradle Wrapper 已内置）
- **签名密钥不随仓库分发**：`app/saltline.jks` 已被 .gitignore 排除；
  自行生成密钥并配置，或直接使用 `assembleDebug`

## 授权

MIT License，Copyright (c) 2026 铁盾工作室 (Tiedun Studio)。
游戏本体（game.html）同样以 MIT 发布，详见其文件末尾的许可与按键说明注释。
