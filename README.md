# 井字遊戲 BDD 測試練習專案

## 專案簡介

這是一個用於學習和練習 **BDD（行為驅動開發）測試情境撰寫**的專案。專案基於經典的井字遊戲（Tic-Tac-Toe），提供完整的需求規格和測試範例，讓學習者能夠練習將業務需求轉換為 BDD 測試情境。

### 為什麼選擇井字遊戲？

井字遊戲是一個簡單且廣為人知的遊戲，讓學習者能夠**專注於掌握 BDD 測試撰寫技巧**，而不會被複雜的業務邏輯分散注意力。專案採用繁體中文撰寫測試情境，便於華語學習者理解，同時也示範了 BDD 如何作為共同語言促進開發團隊、測試人員和業務人員之間的溝通。

### 井字遊戲規則

兩位玩家（X 和 O）輪流在 3x3 的棋盤上放置標記，最先在橫排、豎排或對角線上連成一條線的玩家獲勝。如果棋盤填滿且無人獲勝，則為平局。

---

## 學習目標

通過本專案，你將能夠：

1. 理解 BDD 測試的基本概念和 Gherkin 語法
2. 學習如何將業務需求轉換為可執行的測試情境
3. 掌握使用 Given-When-Then 模式描述系統行為
4. 練習撰寫清晰、可維護的測試場景
5. 了解如何使用 Rule 和 Example 組織測試情境

---

## 專案結構

```
tic-tac-toe/
├── README.md                       # 專案說明（本檔案）
├── requirement.md                  # 需求規格文件
├── pom.xml                        # Maven 配置
├── spec/
│   └── features/                  # BDD 測試情境（.feature 檔案）
│       ├── FR1-遊戲初始化.feature
│       ├── FR2-佔據格子.feature
│       ├── FR3-橫排獲勝.feature
│       ├── FR4-豎排獲勝.feature
│       ├── FR5-對角線獲勝.feature
│       ├── FR6-平局檢測.feature
│       └── FR7-遊戲結束後操作限制.feature
└── src/
    ├── main/java/com/tictactoe/   # 遊戲邏輯實作
    │   ├── Board.java
    │   ├── Game.java
    │   ├── Player.java
    │   ├── WinConditionChecker.java
    │   └── gui/TicTacToeGUI.java
    └── test/
        ├── java/com/tictactoe/
        │   ├── BoardTest.java           # 單元測試
        │   ├── GameTest.java
        │   ├── WinConditionCheckerTest.java
        │   ├── RunCucumberTest.java     # Cucumber 執行器
        │   └── steps/                   # BDD 步驟定義
        │       ├── GameSteps.java
        │       ├── WinConditionSteps.java
        │       └── E2ESteps.java
        └── resources/features/          # 測試用 Feature 檔案
            ├── FR1-FR7.feature (同 spec/)
            └── E2E-完整遊戲流程.feature
```

---

## 測試類型說明

本專案包含兩種測試類型：

### 1. JUnit 單元測試（可直接執行）

- **特徵**: 包含 `@Test` 註解，可在 IDE 中右鍵直接執行
- **檔案位置**: `src/test/java/com/tictactoe/`
- **測試檔案**:
  - `GameTest.java` - 遊戲邏輯測試（11 個測試）
  - `BoardTest.java` - 棋盤狀態測試（9 個測試）
  - `WinConditionCheckerTest.java` - 勝利條件測試（9 個測試）

### 2. Cucumber BDD 測試（需透過執行器）

- **特徵**: 使用 Gherkin 語法編寫，需要透過 `RunCucumberTest.java` 執行
- **檔案位置**:
  - Feature 檔案: `src/test/resources/features/`
  - Step Definitions: `src/test/java/com/tictactoe/steps/`
- **執行器**: `RunCucumberTest.java`

**重要**: Step Definitions 檔案（如 `GameSteps.java`）不能直接執行，必須透過 `RunCucumberTest.java` 執行。

---

## 如何執行測試

### 方法 1: 在 IDE 中執行（推薦）

#### IntelliJ IDEA
```
1. File → Open → 選擇專案目錄
2. 等待 Maven 下載依賴
3. 執行測試：
   - 單元測試：右鍵點擊 GameTest.java → Run
   - Cucumber 測試：右鍵點擊 RunCucumberTest.java → Run
   - 所有測試：右鍵點擊 src/test/java → Run 'All Tests'
```

#### Eclipse
```
1. File → Import → Existing Maven Projects
2. 選擇專案目錄
3. 右鍵點擊測試類別 → Run As → JUnit Test
```

#### VS Code
```
1. 安裝 "Extension Pack for Java" 和 "Maven for Java"
2. 在左側 Testing 面板中執行測試
```

### 方法 2: 使用 Maven 命令列

```bash
# 執行所有測試
mvn test

# 只執行單元測試
mvn test -Dtest=GameTest,BoardTest,WinConditionCheckerTest

# 只執行 Cucumber 測試
mvn test -Dtest=RunCucumberTest

# 清理並重新測試
mvn clean test
```

---

## BDD 測試基礎

### 什麼是 BDD？

BDD（Behavior-Driven Development）是一種軟體開發方法，強調通過具體範例來描述系統行為，讓開發團隊、測試人員和業務人員能夠使用共同語言溝通。

### Gherkin 語法

BDD 測試通常使用 Gherkin 語言撰寫，包含以下關鍵字：

- **Feature**: 描述功能特性
- **Rule**: 描述業務規則
- **Example/Scenario**: 具體的測試場景
- **Given**: 初始條件（前置狀態）
- **When**: 執行動作（觸發事件）
- **Then**: 預期結果（驗證狀態）
- **And**: 補充說明

### 範例

```gherkin
Feature: FR1 - 遊戲初始化
  作為系統
  我需要能夠初始化一場新的井字遊戲

  Rule: 新遊戲必須有空白棋盤和隨機先手玩家

    Scenario: 成功初始化遊戲
      Given 系統已啟動
      When 使用者請求開始新遊戲
      Then 遊戲應創建一個 3x3 的空白棋盤
      And 當前玩家應被隨機設定為 X 或 O
      And 遊戲狀態應為「進行中」
```

---

## 如何開始練習

### 步驟 1：閱讀需求文件

首先閱讀 `requirement.md`，了解井字遊戲的完整業務規則。

### 步驟 2：練習撰寫測試情境

你可以選擇以下練習方式：

1. **新增測試案例**：在現有 Feature 檔案中新增更多 Scenario
2. **新增功能特性**：根據新需求創建新的 .feature 檔案
3. **實作程式碼**：根據測試情境實作遊戲邏輯（TDD 方式）

### 步驟 3：驗證測試情境品質

好的 BDD 測試情境應該具備：

- **可讀性**：非技術人員也能理解
- **獨立性**：每個測試場景互不依賴
- **完整性**：涵蓋正常流程和異常情況
- **可維護性**：易於修改和擴展
- **明確性**：Given-When-Then 結構清晰

---

## 進階練習

1. **邊界條件測試**：思考並撰寫邊界情況的測試（例如：已結束的遊戲、無效輸入等）
   - 參考：`FR2-佔據格子.feature`（無效位置測試）
   - 參考：`FR7-遊戲結束後操作限制.feature`

2. **錯誤處理**：添加錯誤情境的測試（例如：非當前玩家嘗試佔據格子）
   - 參考：`FR2-佔據格子.feature`（錯誤訊息驗證）

3. **整合測試**：撰寫完整遊戲流程的端對端測試
   - 參考：`E2E-完整遊戲流程.feature`（7 個完整場景）

4. **資料表驅動**：使用 Scenario Outline 和 Examples 表格簡化重複測試
   - 參考：`FR2-佔據格子.feature`、`FR3-橫排獲勝.feature`

---

## 常見問題

### Q1: IDE 無法識別測試類別？

**解決方式**：
1. 確認已安裝 JDK 17+
2. 在 IDE 中重新載入 Maven 專案：
   - IntelliJ: 右鍵 `pom.xml` → Maven → Reload Project
   - Eclipse: 右鍵專案 → Maven → Update Project
   - VS Code: Ctrl+Shift+P → Java: Clean Java Language Server Workspace

### Q2: 出現 "Cannot resolve symbol 'Given'" 錯誤？

**原因**: Maven 依賴未下載或 IDE 未識別

**解決方式**：
```bash
# 方法 1: 使用 Maven 命令
mvn clean install -DskipTests

# 方法 2: 在 IDE 中
# IntelliJ: File → Invalidate Caches / Restart
# Eclipse: Project → Clean
```

### Q3: Cucumber 測試無法執行？

**檢查清單**：
1. 確認 `RunCucumberTest.java` 存在於 `src/test/java/com/tictactoe/`
2. 確認 `.feature` 檔案在 `src/test/resources/features/`
3. 執行 `RunCucumberTest.java` 而非 `GameSteps.java`

### Q4: 為什麼 GameSteps.java 無法執行？

**說明**: `GameSteps.java` 是 Step Definitions（步驟定義），不是測試本身。

**正確做法**: 執行 `RunCucumberTest.java`，它會自動使用 Step Definitions。

### Q5: Maven 命令找不到？

**安裝 Maven**：
- Windows: 下載 [Maven](https://maven.apache.org/download.cgi) 或使用 `choco install maven`
- Mac: `brew install maven`
- Linux: `sudo apt install maven`

**驗證安裝**：
```bash
mvn -version
```

---

## 測試覆蓋範圍

本專案包含完整的測試覆蓋：

### JUnit 單元測試（29 個測試）
- GameTest - 11 個測試
- BoardTest - 9 個測試
- WinConditionCheckerTest - 9 個測試

### Cucumber BDD 測試（27 個場景）
- FR1: 遊戲初始化（2 個場景）
- FR2: 佔據格子（4 個場景）
- FR3: 橫排獲勝（2 個場景）
- FR4: 豎排獲勝（2 個場景）
- FR5: 對角線獲勝（3 個場景）
- FR6: 平局檢測（4 個場景）
- FR7: 遊戲結束後操作限制（3 個場景）
- E2E: 完整遊戲流程（7 個場景）

**總計**: 56+ 個測試

---

## 技術堆疊

- **Java**: 17
- **建置工具**: Maven
- **測試框架**:
  - JUnit 5.10.0（單元測試）
  - Cucumber 7.14.0（BDD 測試）
- **GUI**: Java Swing

---

## 參考資源

- [Cucumber 官方文件](https://cucumber.io/docs/gherkin/)
- [BDD 最佳實踐](https://cucumber.io/docs/bdd/)
- [Gherkin 語法參考](https://cucumber.io/docs/gherkin/reference/)

---

## 開發流程建議

本專案適合使用 **TDD/BDD** 開發流程：

1. 閱讀需求 → 撰寫 BDD 測試情境
2. 執行測試 → 測試失敗（紅燈）
3. 撰寫程式碼 → 讓測試通過（綠燈）
4. 重構程式碼 → 保持測試通過
5. 重複以上步驟

---

## 專案特色

- ✅ 完整的 BDD 測試範例（繁體中文 Gherkin）
- ✅ 單元測試 + 整合測試 + E2E 測試
- ✅ 遵循 BDD 最佳實踐（Rule、Background、Scenario Outline）
- ✅ 完整的遊戲邏輯實作
- ✅ GUI 介面實作
- ✅ 可立即執行的測試框架

---

## 授權

本專案為教學用途專案。

## 貢獻

歡迎提出問題和改進建議！
