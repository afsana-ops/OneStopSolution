# CampusAssist 3.0 — Professional UI/UX Edition
BUBT Department of CSE | Standalone Core Java + Swing helpdesk, JDK 17+ target, no dependencies.


## Launch

CampusAssist 3.0 is a standalone, cross-platform Java
application with no external dependencies.

### Prerequisites

- JDK 17 or JDK 21
- Graphical desktop environment
- Writable project directory

Open a terminal in the project root directory.

### Build the Application

```bash
java Build.java
```

This compiles the source code and generates CampusAssist.jar.

### Run the Application

```bash
java Launcher.java
```

Alternatively:

```bash
java -jar CampusAssist.jar
```

To specify a custom data directory:

```bash
java Launcher.java "custom-data"
```

### Run Automated Tests

```bash
java TestRunner.java
```

GUI tests require a graphical desktop environment.
The proposal test waits for a scheduled backup.

The build, launch and test utilities are implemented entirely
in Java and do not require Batch or Shell scripts.

## First-run accounts
| Username | Password | Role |
|---|---|---|
| student | student123 | Student |
| faculty | faculty123 | Faculty |
| it | staff123 | IT support |
| accounts | staff123 | Accounts support |
| academic | staff123 | Academic support |
| library | staff123 | Library support |
| office | staff123 | Administration support |
| admin | admin123 | Administrator |

Use Change password after signing in; changed passwords persist. Demo accounts are seeded only if accounts.properties is absent. Admin can create accounts, edit display names and activate/deactivate other accounts. A support account is assigned to one of the five predefined departments. No self-service registration, account deletion or dynamic department creation is implemented.

## Workflow
1. Student/faculty: New request, enter title/description/category/priority/type. Category determines department automatically. Select a row to View ticket, see history, and Comment.
2. Assigned support or admin: Priority queue, select row, Update status to IN_PROGRESS or RESOLVED, enter solution. Requester cannot update staff status.
3. Requester: Feedback or Rate service (1–5) on resolved ticket; Reopen if needed. Reopening resets rating and deadline. Comments are visible to authorized ticket participants, not private messages.
4. All roles: search and apply department/priority/status filters, Reports for department counts, Date report for inclusive creation date range (local timezone), Notifications for current overdue/resolved tickets, Java concepts for runtime annotation inspection. Date report replaces table rows; Apply or Refresh restores normal filters. Export CSV exports all role-visible tickets, not only displayed rows.
5. Admin: User management; Backup now; Restore tickets (confirm before replacing live ticket data). Restore only tickets, not accounts. A pre-restore ticket copy is saved. Notifications are a current snapshot, not a read/unread inbox or push alerts. No automatic urgency prediction/escalation; priority remains selected by requester. Dashboard summary totals apply to all visible records.

## Data & compatibility
Local data folder contains tickets.dat, tickets-backup.dat (latest scheduled backup every 30 seconds), accounts.properties (salted PBKDF2 hashes), and campusassist.lock. The monitor runs every 10 seconds. Keep backups of the whole data directory separately. Close the old version and copy its data directory into this version if migrating; retain the old copy. Existing serialized Ticket fields retain serialVersionUID 1; old tickets have no new history/rating until updated. Native Windows and JDK 17 runtime are not independently tested; compiled under OpenJDK 21 using --release 17. GUI tests use Linux virtual displays. Fixed local departments, no network/multi-user server, no encryption of ticket contents or protection against an OS user with write access to the data folder. Use synthetic demo data only.
The Java-based build, launcher and test utilities replace
the original Batch and Shell scripts. Previous regression
test results apply to the application before this utility
conversion. The new utilities require separate verification.

## Sources
Main.java: UI and entry point. Model.java: OOP, role hierarchy, ticket, repositories, annotation. Helpdesk.java: validation, business logic, synchronization, file persistence and background tasks. Accounts.java: local account persistence and salted password verification. CourseDemo.java: supplementary constructs. SelfTest, ProposalTest, GuiTest, LifecycleGuiTest, UpgradeTest and UpgradeGuiTest: executable tests. SYLLABUS.md maps topics. GUIDEBOOK.pdf contains the updated user and technical guide. TEST_RESULTS.txt contains actual final-run output.

Build.java: Cross-platform Java compilation and JAR packaging.
Launcher.java: Platform-independent application execution
with optional data-directory arguments.
TestRunner.java: Sequential execution of all seven existing
automated test programs with failure detection.

## Version 3.0 interface
The login uses a split branding panel, password visibility toggle, inline login errors, and a separate demo-account help dialog. Narrow initial windows use a single-column login. Dashboard metrics, navigation, ticket table and action buttons use a consistent palette; horizontal strips retain access on small displays. The original service and account logic and storage format are unchanged. The included screenshots were captured from the running application on Linux. All 142 previous regression checks were rerun successfully on OpenJDK 21 with Java 17 compilation target. Native Windows and Java 17 execution were not tested. The login does not include the official university logo, asynchronous loading or automatic resize-based switching of the sidebar; it selects its layout when opening the screen. The existing plain Swing dialogs and textual reports remain, styled by the shared theme. See GUIDEBOOK.pdf for the new visual walkthrough and retained technical reference.


## Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Core Java |
| Java Version | JDK 17+ |
| User Interface | Java Swing |
| Architecture | Object-Oriented Programming |
| Data Persistence | Java Serialization and Properties |
| Authentication | PBKDF2 Password Hashing |
| Build System | Java Compiler and JAR Tool |
| Application Launcher | Cross-platform Java Utility |
| Automated Testing | Java Test Runner |
| Platform Support | Windows, Linux and macOS (design target) |
| External Dependencies | None |

The application source code, build utility, launcher and
automated test runner are implemented entirely in Java.
