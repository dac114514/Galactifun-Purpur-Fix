# Galactifun 星际航行汉化版

这是 Galactifun 的简体中文兼容构建。它为 Slimefun 加入星系、恒星系、行星、卫星、火箭、宇航服以及相关机器和生物。

本仓库在官方归档版本基础上维护，包含 Purpur 26.1.2 无世界时钟兼容修复，以及完整的玩家界面、物品、菜单、提示和默认配置汉化。

内部物品 ID、命令参数、世界文件夹名和持久化数据标识均保持不变，可兼容已有服务器数据。

## 文档

- [玩家 Wiki](docs/PLAYER_WIKI.md)：入门发展、完整配方、星球探索、密封基地、宇航服、火箭、星门与生物图鉴。
- [完整 Wiki](docs/WIKI.md)：同时包含安装、配置、管理员命令、数据备份与故障排查。

## 下载

打开仓库的 [GitHub Actions](../../actions/workflows/gradle.yml)，选择最新一次成功构建，在页面底部下载 `Galactifun-<提交哈希>` 构件，其中包含 `galactifun.jar`。

## 构建

每次推送到仓库后，GitHub Actions 会在 JDK 17 环境中运行测试并生成 Shadow JAR。本仓库不使用官方 Blob Builds 发布密钥。

## 上游项目

原项目：[Slimefun-Addon-Community/Galactifun](https://github.com/Slimefun-Addon-Community/Galactifun)
