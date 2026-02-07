# Forward Test 项目

## 项目简介

这是一个Spring Boot演示项目，主要用于展示Spring MVC中**Forward转发**的数据传递方式。通过该项目，你可以学习如何在请求转发过程中传递和接收数据。

## 项目功能

该项目演示了三种在Forward转发中传递数据的方式：

1. **基本属性传递** - 通过 `request.setAttribute()` 传递简单的字符串和数值
2. **对象传递** - 传递自定义对象（UserInfo）
3. **集合传递** - 传递List集合数据

## 技术栈

- **Java 8+**
- **Spring Boot 2.7.18**
- **Spring Web MVC**
- **Thymeleaf** - 模板引擎
- **Gradle** - 项目构建工具

## 项目结构

```
demo1/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── Demo1Application.java          # Spring Boot主应用程序
│   │   │   └── controller/
│   │   │       └── ForwardController.java     # Forward演示控制器
│   │   └── resources/
│   │       ├── application.properties         # 应用配置文件
│   │       └── templates/
│   │           └── result.html                # 结果展示页面
│   └── test/
│       └── java/com/example/demo/
│           └── Demo1ApplicationTests.java     # 单元测试
├── build.gradle                               # Gradle构建配置
├── gradlew                                    # Gradle包装脚本
└── README.md                                  # 项目说明文档
```

## 快速开始

### 前置要求

- JDK 8 或更高版本
- Gradle（或使用项目自带的gradlew）

### 构建项目

```bash
# 使用Gradle构建
./gradlew build

# 或者使用gradle命令
gradle build
```

### 运行项目

```bash
# 使用Gradle运行
./gradlew bootRun

# 或者运行生成的JAR文件
java -jar build/libs/demo1-0.0.1-SNAPSHOT.jar
```

应用启动后，默认运行在 `http://localhost:8080`

## API 文档

### 1. Forward测试端点

**请求URL：** `/forward-test`

**请求方法：** GET

**请求参数：**

| 参数名 | 类型 | 必需 | 默认值 | 说明 |
|--------|------|------|--------|------|
| name | String | 否 | 访客 | 用户名称 |
| age | Integer | 否 | 18 | 用户年龄 |

**请求示例：**

```
http://localhost:8080/forward-test?name=张三&age=25
```

**功能说明：**

- 接收请求参数（name、age）
- 通过 `request.setAttribute()` 设置多种类型的数据
- 使用Forward转发到 `/show-data` 端点
- 数据在转发过程中保留在同一个Request对象中

### 2. 数据展示端点

**请求URL：** `/show-data`

**请求方法：** GET

**功能说明：**

- 接收Forward转发过来的数据
- 从Request对象中提取所有属性
- 将数据传递给Thymeleaf模板进行渲染
- 返回HTML页面展示所有接收到的数据

**返回数据：**

页面会展示以下信息：
- 用户名称（userName）
- 用户年龄（userAge）
- 数据来源（source）
- 用户信息对象（userInfo）
  - 姓名
  - 年龄
  - 城市
- 爱好列表（hobbies）
- 当前时间戳

## 核心代码说明

### ForwardController.java

**forwardTest() 方法：**
- 入口方法，接收URL参数
- 演示三种数据传递方式
- 使用 `return "forward:/show-data"` 进行转发

**showData() 方法：**
- 目标方法，接收转发的数据
- 从Request对象中获取所有属性
- 将数据添加到Model中供模板使用

### result.html

Thymeleaf模板文件，用于展示Forward转发后的数据。

## 使用场景

Forward转发适用于以下场景：

1. **数据验证** - 验证失败后转发回表单页面，保留用户输入
2. **请求处理链** - 多个处理器协作处理同一个请求
3. **内部跳转** - 在服务器内部进行页面跳转，不改变URL
4. **数据共享** - 在同一个Request周期内共享数据

## Forward vs Redirect

| 特性 | Forward | Redirect |
|------|---------|----------|
| 服务器行为 | 服务器内部转发 | 服务器返回重定向指令 |
| 客户端URL | 不改变 | 改变 |
| Request对象 | 保留 | 新建 |
| 性能 | 更高效 | 需要额外请求 |
| 数据传递 | 可通过Request属性传递 | 需要通过URL参数或Session |

## 测试

运行单元测试：

```bash
./gradlew test
```

## 常见问题

**Q: Forward和Redirect有什么区别？**

A: Forward是服务器内部转发，客户端URL不变，Request对象保留；Redirect是服务器返回重定向指令，客户端发起新请求，URL改变。

**Q: 如何在Forward中传递复杂对象？**

A: 使用 `request.setAttribute()` 方法将对象存储在Request中，转发后在目标方法中通过 `request.getAttribute()` 获取。

**Q: Forward转发后，原来的URL参数还能获取吗？**

A: 可以。Forward转发保留原Request对象，所以URL参数仍然可以通过 `@RequestParam` 或 `request.getParameter()` 获取。

## 许可证

MIT License

## 作者

Demo Project

## 更新日志

### v0.0.1 (2026-02-07)
- 初始版本
- 实现Forward转发演示功能
- 支持三种数据传递方式
