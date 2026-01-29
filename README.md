# Lab1 – JUnit Unit Testing

## How to run tests

**In Eclipse**

1. Import the project: File -> Import -> Existing Projects into Workspace (or Archive File if using Lab1.zip).
2. Run all tests: Right-click project -> Run As -> JUnit Test.
3. Run a single test class: Right-click the test class (e.g. `FibonacciTest.java`) -> Run As -> JUnit Test.

**From command line (with JUnit on classpath)**

Compile `src` and `test`, then run with a JUnit 4 runner (e.g. `org.junit.runner.JUnitCore`). Ensure JUnit 4 and Hamcrest JARs are on the classpath.

## Verification checklist

1. **a_Introductory**
   - `FibonacciTest`: passes after fixing the recursive `+1` bug in `Fibonacci.java`.
   - `PointTest`, `LineTest`, `Vector2DTest`, `QuadrilateralTest`: pass after fixing `Vector2D` (dotProduct `v.x` -> `v.y`, isOrthogonalTo `== -1` -> `== 0`), `PointTest` assertions (testSub expected values, testAdd `res2.y`), and `Quadrilateral.isSquare` (l1 vs l2).

2. **b_Money**
   - `CurrencyTest`, `MoneyTest`: pass after implementing `Currency` and `Money` and filling in test methods.
   - `BankTest`, `AccountTest`: pass after fixing `Bank` (openAccount put, deposit/withdraw conditions and withdraw call, same-bank transfer `toaccount`) and `Account` (single `tp.tick()` per tick).

## Bugs fixed (with comments in code)

| Location | Bug | Fix |
|----------|-----|-----|
| `Fibonacci.java` | `fib(n)` added `+1` in default case | Removed `+1`; use `fib(n-1)+fib(n-2)` only. |
| `Vector2D.java` | `dotProduct` used `v.x` for second term | Use `v.y`: `(x*v.x)+(y*v.y)`. |
| `Vector2D.java` | `isOrthogonalTo` checked `== -1` | Orthogonal means dot product 0; use `== 0`. |
| `PointTest.java` | testAdd asserted `res2.x` for 12 | Assert `res2.y == 12`. |
| `PointTest.java` | testSub used add expected values | Use sub expected values: (10,39), (17,6). Added `@Test`. |
| `Quadrilateral.java` | `isSquare` compared l1 to l3 | Compare adjacent sides: l1 to l2. |
| `Bank.java` | `openAccount` never added account | `put(accountid, new Account(accountid, currency))`. |
| `Bank.java` | `deposit` threw when account existed | Throw when account does *not* exist (`!containsKey`). |
| `Bank.java` | `withdraw` called `deposit` | Call `account.withdraw(money)`. |
| `Bank.java` | Same-bank `transfer` used `fromaccount` as toaccount | Pass `toaccount` as third argument. |
| `Account.java` | `tick()` called `tp.tick()` twice | Call `tp.tick()` once per time unit. |
