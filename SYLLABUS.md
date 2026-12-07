# Syllabus coverage and viva guide

| Topic | Where to demonstrate |
|---|---|
| Java history and evolution, technology, OOP benefits and applications | Explain: Java originated at Sun Microsystems and was publicly introduced in 1995. JVM bytecode supports portability; the JDK compiles source, the JVM executes bytecode. OOP supports modularity, reuse and controlled access. These are theory topics, not executable features. |
| Simple Java programs, compilation and execution | Main.main, Build.bat, Run.bat, CourseDemo.main |
| Variables, primitive types, arrays, assignment, relational, unary, arithmetic, conditional and logical operators | CourseDemo.main; Helpdesk.seedUsers; report calculations |
| if/else, switch, for, while, do-while, enhanced for, jump statements | CourseDemo.main; Priority.hours; Helpdesk.search and queue |
| Class fundamentals, objects, methods, constructors, this | Ticket, User, Helpdesk, Main.Window |
| Garbage collection | CourseDemo releases a reference; JVM decides collection timing. |
| Method and constructor overloading | Helpdesk.search; Ticket constructors |
| Object parameters, argument passing, returning objects | Helpdesk.submit accepts User and returns Ticket; Java passes references by value. |
| Access control, static, final | Private User credentials, protected name, static route, final Student and identifiers |
| Nested and inner classes | Main.Window, CourseDemo.Counter and Formatter |
| String class, command-line arguments | Main.main data path argument, CourseDemo.main, Helpdesk.search |
| Inheritance, super, multilevel hierarchy | User -> Requester -> Student; User -> Staff -> Admin |
| Overriding, dynamic method dispatch | role, canManage, canSubmit; CourseDemo invokes role via User reference |
| Abstract classes and final with inheritance | User, Requester, final Student, final User.id |
| Interfaces, nested interfaces, interface variables, extending and implementing interfaces | Identified, Repository, Repository.Audit, TicketRepository.MAX_TITLE, TicketRepository extends Repository, MemoryRepository implements Repository |
| Packages and imports | campusassist package, java.util, java.io, javax.swing and others |
| Exception fundamentals, types, uncaught exceptions, try/catch, multiple catch, nested try, finally | ValidationException, IOException, Main.Window.run, Helpdesk.load/save, CourseDemo; an uncaught exception propagates to the thread handler, not deliberately triggered in the app. |
| throw, throws, built-in and custom exceptions | Helpdesk.route, submit, ValidationException, NumberFormatException |
| Multitasking, main thread, creating threads, thread life cycle | Main.main, Swing EDT, Helpdesk scheduled executor, CourseDemo NEW/start/join/TERMINATED |
| Autoboxing and annotations, retention | Helpdesk.report Map<String,Integer>, CourseDemo, @Override, @CourseTopic with RUNTIME retention |
| String handling, character extraction, comparison, modification | CourseDemo charAt/toCharArray/equalsIgnoreCase/replace; Helpdesk trim/replaceAll/contains/toLowerCase |
| Generics and wildcards | Repository<T>, MemoryRepository<T>, count(Collection<? extends Identified>), Main.selected |
| Collections: collection, set, ArrayList, LinkedList, list, queue, PriorityQueue, map | Helpdesk tickets, events, report, queue, users; CourseDemo explicitly uses each basic abstraction |
| File I/O | Helpdesk.save/load/backup/export, object streams, buffered writer and Files |
| Swing | Main.Window: JFrame, JPanel, JTable, dialogs, events, EDT |

## Viva quick answers
- Why abstract User? Shared identity and authentication behavior, with role-specific permissions supplied by subclasses.
- Why PriorityQueue? To process higher urgency first, then older requests at the same urgency.
- Why synchronization? The GUI and background scheduler share ticket data and file access.
- Why try-with-resources? To close streams even when errors occur.
- Why file I/O? The proposal specifies a standalone application without external database.
- Why generics? Compile-time type safety and reusable storage.
- Why SwingUtilities.invokeLater? Swing components should be created and updated on the event dispatch thread.
- Why custom exception? To distinguish domain validation failures from storage failures.
- Why encapsulation? To control access to state and expose operations with clear responsibilities.

Run `java -cp build campusassist.CourseDemo "IT request"` after Build.bat to demonstrate supplementary syllabus examples. Run `java -cp build campusassist.SelfTest` to demonstrate integration tests.

## Advanced Edition live integrations
- `LiveTicketRepository extends MemoryRepository<Ticket> implements TicketRepository`: collision checking in `Helpdesk.hasId` exercises generic repository implementation and interface extension.
- `Helpdesk.departmentReport`: wildcard `MemoryRepository.count(Collection<? extends Identified>)` counts visible tickets.
- `Helpdesk.ReportBuilder`: non-static inner class used by the Reports button; `Main.Window` remains a static nested class.
- `Repository.Audit`: live lambda implementation appends recent events via `Helpdesk.log` (in-memory, not a permanent audit log). Persistent ticket history is `Ticket.record`.
- `Main` Java concepts button uses runtime reflection to inspect `@CourseTopic` annotations on actual Helpdesk methods.
- `Accounts`: PBKDF2 password hashing, byte arrays, strings, map and Properties file I/O, exception handling; `Helpdesk` manages accounts, status, history, ratings and date reports.
- `Ticket.history` is a linked list; rating is an int, reset on reopening. `Helpdesk.dated` uses LocalDate and filtering.
- Some individual primitives/operators, do-while/while examples, explicit thread-state demonstration, nested exception example and garbage collection eligibility still appear in CourseDemo; theory remains theory. No artificial claim that every construct drives the ticket workflow.
