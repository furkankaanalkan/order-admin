# Order Admin

A restaurant order management app for Android, written in Java. It was built as a data structures project: the linked list, queue and stack are implemented from scratch, without Java's `LinkedList`, `Stack` or `Queue`.

The app interface is in Turkish.

## Project Structure

### Source Code

```
app/src/main/java/com/example/order_admin/
├── linkedList/            Order, OrderNode, OrderList
├── queue/                 FoodRequest, FoodRequestNode, FoodQueue
├── stack/                 CompletedOrder classes
├── sortingAlgorithm/      RestaurantSystem
└── *.java                 Activities, adapters, Singleton
```

### Test Code

```
app/src/test/java/com/example/order_admin/
└── TaskConsoleTests.java  Test code
```

### Reports

```
docs/tasks/
├── task1.md               Linked List report
├── task2.md               Queue report
├── task3.md               Stack report
└── task4.md               Sorting report
```

## Features

- Add a new order (ID, customer name, table number, item count)
- View active orders, the kitchen queue and completed orders in separate tabs
- Send an order to the kitchen
- Finish the next order in the queue (FIFO), or finish a selected one directly
- Delete orders; deleted orders are kept in the history and marked as "Silindi"
- Search an order by ID
- Sort active orders by waiting time (oldest first)

## Android Concepts Used

| Concept | What it does in this app |
|---|---|
| Activity | One screen: `MainActivity`, `AddActivity`, `OrderDetailsActivity` |
| `onCreate` | Runs when a screen is created; loads the layout and prepares data |
| `onResume` | Runs when the screen comes to the front again; updates the counts and lists |
| XML layout | Defines how a screen looks (`res/layout/`) |
| View Binding | Gives access to the views in a layout from Java |
| `RecyclerView` | Shows a scrollable list of rows |
| Adapter | Connects a data structure to the `RecyclerView` |
| `ViewHolder` | Holds the views of one row so they can be reused |
| `onBindViewHolder` | Fills a row with the data at its position |
| `notifyDataSetChanged` | Tells the list that the data changed, so it redraws |
| `Intent` | Opens another screen and passes information to it |
| `onClick` | Connects a button to a Java method |
| `Toast` | A short message at the bottom of the screen |

## For Reviewers Without Android Studio

- **See the test results:** open [test-output.txt](test-output.txt). Nothing needs to be installed.
- **Try the app:** if an APK is attached on the repository's **Releases** page, download it on an Android phone (Android 7.0 or higher) and install it. The phone may ask you to allow installing from unknown sources.

## Getting Started

1. Clone the repository.
2. Open it in Android Studio.
3. Wait for the Gradle sync to finish.
4. Run the app on an emulator or a device (Android 7.0 / API 24 or higher).

The app starts with sample data. Data is kept in memory only, so it is lost when the app is closed.

## Test Scenarios

| Test | Scenario |
|---|---|
| `runTask1` | Add 5 orders, remove one, search one, print the list |
| `runTask2` | Add 8 requests, process 3, print the queue |
| `runTask3` | Add 5 records, pop 2, print the stack |
| `runTask4` | Full integration: add, process, print and sort |

To see the output, right-click the file in Android Studio and select **Run 'TaskConsoleTests'**.
