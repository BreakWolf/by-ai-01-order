# 給 AI 指令 




## Order

請依照 `../Entity_Order.yaml` 的描述，依據 `../01_Architecture.md` 的規定，把程式碼生成出來。
   1. Java Package: `OrderManagement`，放在 `src/java/ai01/src/main/java/idv/practice/` 裡，其餘的檔案格式如 `../01_Architecture.md` 的規定
   2. 對 service interface 進行實作，完成主要的業務邏輯，port 以介面的方式留白。
   3. 在 `src/java/ai01/src/test/` 列出相對應的單元測試，並且需要執行到結果是正確的。



## API
請在 `src/java/ai01/src/main/java/idv/practice/` 做一個 package `WebAPI`，用於站台啟動，提供 RESTful API 使用
   1. 用 SpringBoot 
   2. 需要有 controller，與 DI 設定
   3. 裝 swagger，與 `WebAPI` 同一個專案，與業務用的 package 分開。由 `WebAPI` 對外依賴