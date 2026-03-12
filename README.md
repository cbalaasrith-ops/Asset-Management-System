# Asset Management System

A console-based Java application that simulates an **asset trading platform**. Users can sign up or log in, then buy and sell assets (e.g. property) between each other, with wallet balances and password checks.

---

## Requirements

- **Java 17** (or compatible; project is configured for JavaSE-17 in Eclipse)
- No external libraries; standard Java only

---

## Project Structure

```
asset_management_system/
├── src/
│   ├── asset_management_system/
│   │   ├── Main.java          # Entry point and main menu flow
│   │   ├── database.java     # Predefined users and asset data
│   │   ├── data.java         # Interface for asset operations
│   │   ├── signup.java       # New user registration and wallet
│   │   ├── signup_sell.java  # Signup user with sell (wallet credit)
│   │   ├── disp.java         # (Runnable, unused) display/search
│   │   └── order.java        # (Runnable, unused) sort assets by value
│   └── login_management/
│       ├── login.java        # Abstract login base
│       └── loginn.java       # Concrete login and wallet checks
├── .classpath
├── .project
└── README.md
```

---

## How to Run

### From Eclipse

1. Import the project: **File → Import → Existing Projects into Workspace** and select this folder.
2. Ensure the project uses **JavaSE-17** (or adjust to your JDK).
3. Run **Main.java** (right-click → Run As → Java Application).

### From command line

```bash
# Compile (from project root)
javac -sourcepath src -d bin src/asset_management_system/*.java src/login_management/*.java

# Run
java -cp bin asset_management_system.Main
```

---

## Usage Overview

1. **Start** – Choose **signup (1)** or **login (2)**.
2. **Signup** – Enter name, password, wallet amount, then add assets (name and value; enter `0` for value to finish).
3. **Login** – Use one of the four predefined accounts (see below).
4. **Menu** – For both signup and login you get:
   - **1 – Buy** – List others’ assets, choose owner and asset number; seller confirms with password; your wallet is debited.
   - **2 – Sell** – List your assets, choose one to sell; other users are asked if they want to buy; on success your wallet is credited.
   - **3 – View assets** – List your current assets and values.
5. After each action you can press **1** to do more transactions, or anything else to exit.

---

## Predefined Users (for login)

| Account # | Name     | Password   |
|----------:|----------|------------|
| 1         | CHURNIKA | churi134   |
| 2         | HARSHA   | harsh113   |
| 3         | MINAKSHI | minu135    |
| 4         | ASRITH   | asr109     |

These are hardcoded in `database.java` for demo purposes.

---

## Features

- **4 predefined users** with names, passwords, wallet balances, and assets.
- **1 runtime signup user** per session (name, password, wallet, and list of assets).
- **Buy / sell** between users with wallet checks and optional “top up” if balance is insufficient.
- **Password confirmation** when selling an asset.
- **In-memory only** – no database or file storage; all data is lost when the program exits.

---

## Notes

- The classes `disp` and `order` implement `Runnable` but are **not used** in the main flow (possible future use for sorting/searching).
- Asset and value arrays are fixed size (e.g. 100 per user); the system does not persist data between runs.

---

## Before pushing to Git – checklist and issues

Below are things to fix or decide before pushing. **None of these have been changed in the code**; they are only reported for your awareness.

### Build / Git

- **No `.gitignore`** – Consider adding one so that build outputs and IDE metadata are not committed. Commonly ignored:
  - `bin/` (compiled `.class` files)
  - `.settings/` (Eclipse settings)
  - Optionally `.classpath` and `.project` if your team does not share them.
- **Stale `bin/`** – If you have an old `bin/` (e.g. from another JDK), delete it and rebuild. A clean compile from source works with Java 17.

### Bugs in the code (recommended to fix)

1. **`login.java` line 26** – Login uses `if (namee == name)`. That compares object references, not string content, so login by name may never succeed. It should use `namee != null && namee.equals(name)` (or `Objects.equals(namee, name)`).

2. **`Main.java` line 300 (login flow, after a successful buy)** – The code does `d[owner-1].no_of_assets += 1`. That increments the **seller’s** asset count; it should increment the **buyer’s** count: `d[g].no_of_assets += 1`. As written, the buyer’s new asset is stored at `d[g].no_of_assets` but that count is never increased, so the next asset could overwrite it, and the seller’s count is wrong.

3. **Typo** – “SUCCESSFULL” and “intrested” appear in messages; consider correcting to “SUCCESSFULLY” and “interested” for clarity.

### Security / design (for awareness only)

- **Hardcoded passwords** in `database.java` (and duplicated in `disp.java`) – Fine for a demo; in a real system these would come from a secure store and never be in source code.
- **`data.java` interface** – Declares `public String assets[]` and `public double values[]` with default initializers. In Java, interface fields are `public static final`, so all implementors share the same arrays; `database` uses its own instance fields instead. The interface design is misleading; consider removing these fields or refactoring.

### Optional

- If you ever add the large **`client.py`** (Eclipse Paho MQTT client) to this repo, consider adding `client.py` to `.gitignore` or documenting it as a third-party file, since it is not part of the Java asset management logic.
