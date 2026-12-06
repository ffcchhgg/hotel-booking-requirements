# 实验四 · 软件分析、测试与修复

本目录保存从实验三酒店预订系统继续开发的 Java 工程。修复涉及延迟退房计费、合法编号的输入范围和逐夜报价明细。源码与测试可从 [project](project/) 进入。

## 运行检查

在 Windows 上准备 JDK 21，进入本目录下的 `project`。抽查退房计费可以直接执行下列命令，共 14 项。

```powershell
.\mvnw.cmd -B -Dtest=LateFeeTest test
```

启动 Docker Desktop 后，运行完整测试。脚本使用独立测试库，执行 19 项单元测试和 52 项数据库集成测试。

```powershell
powershell -ExecutionPolicy Bypass -File scripts/test.ps1
```

五模块用例位于 [BookingIT.java](project/src/test/java/cn/edu/hotel/BookingIT.java)，方法名为 `customerBookingThroughReceptionAppearsInAdminStatistics`。它跟随同一笔两晚订单核对权限、报价、接单占房、入住和管理端统计。

GitHub 在推送和拉取请求时启动 PostgreSQL，用 JDK 21 执行同一套 Maven 检查。[工作流配置](../.github/workflows/ci.yml)
