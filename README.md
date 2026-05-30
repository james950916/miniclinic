# MiniClinic 迷你診所掛號系統

## 專案介紹
MiniClinic 是一個以 Spring Boot 打造的社區診所平台，包含醫師登入、今日掛號管理、病患與醫師資料查詢、健康檢查與統計摘要 API。

## 線上 Demo 網址
* Render 部署網址：請填入你自己的公開網址，例如 `https://miniclinic-你的帳號.onrender.com`

## GitHub Repository
* 公開 repository URL：`https://github.com/james950916/miniclinic`

## 技術棧
* 後端：Java 17、Spring Boot、Spring Data JPA、Hibernate
* 前端：Thymeleaf、HTML、CSS、JavaScript Fetch API
* 資料庫：SQLite（dev profile）、PostgreSQL（prod profile）
* 部署：Docker multi-stage build、Render Web Service

## 本機執行步驟
1. 安裝 Java 17 與 Maven。
2. 在專案根目錄執行 `mvn spring-boot:run`。
3. 預設使用 `dev` profile，資料庫會連到本機的 `miniclinic.db`。
4. 打開瀏覽器前往 `http://localhost:8080`。

## Render 部署步驟
1. 在 Render 建立 PostgreSQL 資料庫。
2. 在 Render 建立 Web Service，連接本 GitHub repository。
3. Build Command 使用 `./mvnw clean package -DskipTests`，Start Command 使用 `java -jar target/*.jar`。
4. 設定環境變數：
	* `SPRING_PROFILES_ACTIVE=prod`
	* `DATABASE_URL`（Render PostgreSQL 提供）
	* `SPRING_DATASOURCE_USERNAME`（Render PostgreSQL 提供）
	* `SPRING_DATASOURCE_PASSWORD`（Render PostgreSQL 提供）
5. 部署完成後測試：`/api/health`、`/api/doctors`、`/api/stats`。

## 預設帳密
* 醫師帳號：`D001`
* 醫師密碼：`pass1234`

## 部署重點
* `dev` profile 使用 SQLite，對應 `src/main/resources/data.sql`。
* `prod` profile 使用 PostgreSQL，對應 `src/main/resources/data-prod.sql`。
* Render 需要設定 `SPRING_PROFILES_ACTIVE=prod`、`DATABASE_URL`、`SPRING_DATASOURCE_USERNAME`、`SPRING_DATASOURCE_PASSWORD`。