# Java Core and OOP

Core Java fundamentals, object-oriented design patterns, custom exceptions, data structures, multithreading, file I/O, and Swing desktop utilities built while learning Java basics alongside MDU B.Tech OOP labs.

## Repository Structure

| Module | Concepts Covered | Key Files |
|---|---|---|
| `01-java-basics` | Loops, recursion, `StringBuilder`, arrays, matrix transpose | [`ControlFlowAndLoops.java`](01-java-basics/ControlFlowAndLoops.java), [`StringAndArrayOps.java`](01-java-basics/StringAndArrayOps.java) |
| `02-oop-and-design` | Interfaces, runtime polymorphism (`com.lab.payment`), custom checked exceptions, JavaBeans bound/vetoable events | [`PaymentDemo.java`](02-oop-and-design/PaymentDemo.java), [`BankAccount.java`](02-oop-and-design/BankAccount.java), [`StudentBean.java`](02-oop-and-design/StudentBean.java) |
| `03-data-structures-and-concurrency` | Fixed-capacity stack, circular queue wraparound, synchronized `BoundedBuffer` wait/notifyAll, stream file I/O | [`ArrayStack.java`](03-data-structures-and-concurrency/ArrayStack.java), [`CircularQueue.java`](03-data-structures-and-concurrency/CircularQueue.java), [`BoundedBuffer.java`](03-data-structures-and-concurrency/BoundedBuffer.java) |
| `04-swing-desktop-apps` | GUI calculator, mini rich-text editor, anti-aliased `Graphics2D` analog clock | [`ScientificCalculator.java`](04-swing-desktop-apps/ScientificCalculator.java), [`MiniWord.java`](04-swing-desktop-apps/MiniWord.java), [`AnalogClockPanel.java`](04-swing-desktop-apps/AnalogClockPanel.java) |
| `tests` | Zero-dependency unit check runner for all core modules | [`CoreTestRunner.java`](tests/CoreTestRunner.java) |

## OOP Hierarchy & Concurrency Flow

```mermaid
classDiagram
    class Payment {
        <<interface>>
        +double FEE_PERCENT
        +totalAmount(double) double
        +pay(double) void
        +modeName() String
    }
    Payment <|.. UpiPayment
    Payment <|.. CardPayment
    Payment <|.. CashPayment
```

```mermaid
sequenceDiagram
    participant Producer
    participant BoundedBuffer
    participant Consumer
    Producer->>BoundedBuffer: put(item) [waits while full]
    BoundedBuffer-->>Consumer: notifyAll()
    Consumer->>BoundedBuffer: take() [waits while empty]
    BoundedBuffer-->>Producer: notifyAll()
```

## Compile and Verify

Every push compiles on JDK 17 via [`.github/workflows/java-ci.yml`](.github/workflows/java-ci.yml), and the source stays compatible with JDK 8+.

```bash
mkdir -p build/core build/swing
javac -encoding UTF-8 -Xlint:unchecked -d build/core \
  01-java-basics/*.java \
  02-oop-and-design/com/lab/payment/*.java \
  02-oop-and-design/*.java \
  03-data-structures-and-concurrency/*.java \
  tests/CoreTestRunner.java

java -cp build/core CoreTestRunner

javac -encoding UTF-8 -Xlint:unchecked -d build/swing 04-swing-desktop-apps/*.java
```

## Author

Built and maintained by **Hammad Rizvi** ([hammadrizvi.tech](https://hammadrizvi.tech/) | [Hammadrizvi346@gmail.com](mailto:Hammadrizvi346@gmail.com)).
