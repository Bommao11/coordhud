CÁCH BUILD (Minecraft 1.21.11, Fabric)
1. Cài JDK 21 và Gradle 9.2+ (hoặc mở thư mục này bằng IntelliJ IDEA, nó tự lo Gradle).
2. Chạy:  gradle build
3. File mod: build/libs/coordhud-1.2.0.jar
4. Bỏ vào thư mục mods. Cần Fabric Loader 0.18+ và Fabric API cho 1.21.11.

Nếu Gradle báo không tìm thấy yarn 1.21.11+build.4, vào https://fabricmc.net/develop
chọn 1.21.11 rồi chép số yarn_mappings mới nhất vào gradle.properties.
