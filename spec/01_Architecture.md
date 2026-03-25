# Architecture

本專案採用 Clean Architecture 來分別存放各類不同的檔案檔案，定義如下:

```
-- {Domain}             // 業務領域的命名，如 OrderManagement (訂單管理), GuestManagement (客戶管理)... 等 
    |-- entities            // 該業務領域會用到的 entities, enums
    |-- application         // 定義 use case 的內外規格 (只關心介面)
        |-- services            // use case 的 interface 規格
        |-- queries             // 對外提供的 query 規格
        |-- ports               // 外層介接的街口
    |-- applicationImpl     // 實作 use cases (與 application 對應)
        |-- services            
        |-- queries             
        |-- ports               
    |-- Other           // 各種 helper, 特定物件的複雜處理... 等
-- Common               // 共用區，各個業務領域都會用到的部分，內部分類
```

## 程式分類原則
### `entities`
1. 類別名稱用單數名詞
2. 屬性用單數名詞命名，確定為多數才用複數名詞
3. 類別和屬性要標註解，包括用途或使用方式
4.  `enum` 要把每個項目的註解寫清楚

### `application`
1. `application` 裡的類別都是介面，需要寫清楚註解
2. `service`的命名為 `{OOXX}Service`, `{OOXX}` 的部分用 目標受詞 的格式
  - 如: `OrderService`，針對處理 Order 這個 entity 的 method 都在裡面，避免產生碎碎的 class
    - 如: `OrderService` 裡面應該會有 `createOrder()`, `payOrder()`, `cancelOrder()`
3. `service` 的 method 都回傳 Result<T>
    ```
        interface Result<T> {}

        class Success<T> implements Result<T> {
            private final T data;

            public Success(T data) {
                this.data = data;
            }

            public T getData() {
                return data;
            }
        }

        class Failure<T> implements Result<T> {
            private final String message;

            public Failure(String message) {
                this.message = message;
            }

            public String getMessage() {
                return message;
            }
        }
    ```
4. `query`的命名為 `{OOXX}Query`，原則同 `service`
    - 輸出多筆的時候，動詞用 `Find`，單筆用 `Get`
    - 查詢同一種 entity，可放在同一個 `Query`，用不同的 method 來區分
      - method name 可用 `FindBy{OOXX}` 來隔開
    - 如果找不到，多筆的格式就回傳 `List<T>`，單筆格式回傳 `Optional<T>`
5. `ports`的命名為 `{OOXX}Port`，`{OOXX}` 的部分要把動詞和受詞都寫出來
   - 如果 port 的目的端不是資料庫，需要在名稱上明確指出是哪裡
     - 如: `FindEmployeesFromFTPPort();`

### `applicationImpl`
1.  `applicationImpl` 裡面的 `service`, `ports` 的實作，取名為 `{OOXX}ServiceImpl`, `{OOXX}PortImpl` 即可
2.  `ServiceImpl` 的部分，如果有輸入參數，執行前一定要有 `valid(參數)` 的 method
   - `valid()` 裡面不要偷做 assign，僅處理 pure validation，不可使用 port
   - 驗證錯誤就 return Result.Failure<>
     - message 格式為: {ServiceName} 驗證錯誤: {錯誤原因}
   - 如果有 Business Validation ，可使用 port，不可包在 valid() 中
3. `ServiceImpl` 中，外接 port 的部分都要用 try..catch.. 包起來
    - catch 之後就 return Result.Failure<>
      - message 格式為: {ServiceName} 介接 {PortName} 錯誤: {錯誤原因}