# Asset Management System

Console-based Java application that simulates an asset trading platform. Users sign up or log in, then buy and sell assets between each other. Wallet balances are checked on each transaction; sellers confirm with a password. All data is held in memory for the duration of the session. No database or file storage is used.

---

## Requirements

- Java 17 or a compatible JDK
- No external libraries; only the Java standard library is used

---

## Project Structure

The source code lives under the `src/` directory. Package layout:

```
src/
├── asset_management_system/
│   ├── Main.java
│   ├── database.java
│   ├── data.java
│   ├── signup.java
│   ├── signup_sell.java
│   ├── disp.java
│   └── order.java
└── login_management/
    ├── login.java
    └── loginn.java
```

### Package: `asset_management_system`

| File | Description |
|------|-------------|
| **Main.java** | Entry point. Reads user input via `Scanner`, initializes four predefined users, and runs the main loop: signup vs login, then buy/sell/view menu. Handles both the signup path (one runtime user) and the login path (one of four predefined users). |
| **database.java** | Implements `data`. Holds one user’s name, password, account number, wallet balance, and arrays of asset names and values. Constructor `database(int i)` initializes four fixed users (indices 0–3) with hardcoded credentials and assets. Methods: `display()` (print user and assets), `confirm(int)` (seller agrees to sell and enters password), `sold(int)` (clear one asset slot), `check_p(String)` (password check), `ask(String)` (ask if this user wants to buy a given asset). |
| **data.java** | Interface declaring `display()` and `sold(int)`, and shared arrays for asset names and values. Implemented by `database`. |
| **signup.java** | New-user flow: prompts for name, password, and initial wallet amount; then `sign()` prompts for a list of assets (name and value; value `0` ends the list). Holds `asset[]`, `value[]`, `wallet_amount`. Methods: `display()`, `check(double)` (verify wallet can cover a purchase; if not, optional top-up via `insufficiant(double)`), `insufficiant(double)` (prompt to add funds). |
| **signup_sell.java** | Extends `signup`. Adds `add(double)` to credit the wallet when the signup user sells an asset. |
| **disp.java** | Extends `database` and implements `Runnable`. Contains `runn(double)`, `search(double)`, and `run()`. Not referenced from `Main`; intended for future display or search behaviour. |
| **order.java** | Extends `database` and implements `Runnable`. `run()` performs a bubble sort on `values[]`. Not referenced from `Main`; intended for future ordering of assets by value. |

### Package: `login_management`

| File | Description |
|------|-------------|
| **login.java** | Abstract class extending `database`. Stores `namee` and `pasword` from constructor `login(String name, String password)`. Method `check()` compares credentials to the parent `database` instance (used for login validation). |
| **loginn.java** | Concrete class extending `login`. Constructors: no-arg and `loginn(String name, String password)`. Methods: `check_h(int)` (print “logged in” and menu options), `check(double price, double wallet_balance)` (verify buyer can pay; uses same insufficient-funds flow as signup), `insufficiant(double)` (prompt to add funds). Exposes `wallet` for the current user’s balance. |

---

## Build and Run

Commands are run from the repository root (the directory that contains `src/`).

**Compile:**

```bash
javac -sourcepath src -d bin src/asset_management_system/*.java src/login_management/*.java
```

**Run:**

```bash
java -cp bin asset_management_system.Main
```

Output is written to standard output; input is read from standard input. If `bin/` already contains class files from a different JDK, remove `bin/` and recompile to avoid version mismatch errors.

**IDE:** Set the project source folder to `src`. Run the main class `asset_management_system.Main`.

---

## Application Flow

1. **Initial prompt**  
   The program prints `signup(1) or login(2)`. Input must be `1` or `2`; otherwise the prompt repeats.

2. **Signup path (`1`)**  
   - Prompts: name, password, initial wallet amount.  
   - Then: enter assets one by one (asset name, then value). Enter value `0` to stop.  
   - Then the main menu is shown repeatedly until the user stops.

3. **Login path (`2`)**  
   - Prompts: name, then password.  
   - The program looks up the name among the four predefined users and checks the password. If the combination is wrong, it asks again for name and password until a match is found.  
   - Then the main menu is shown repeatedly until the user stops.

4. **Main menu**  
   Each time the menu is shown:
   - `buy(1) ---- sell(2) ---- view_assets(3)`  
   - Input must be `1`, `2`, or `3`.

5. **Buy (`1`)**  
   - All relevant users’ assets are listed (name, acc_no, asset name, value, asset index).  
   - User enters **account number** of the seller (1–4 for predefined users).  
   - User enters **asset number** (index) to buy.  
   - The seller is asked whether they agree to sell; if yes, they enter their password.  
   - Buyer’s wallet is checked; if insufficient, they may add funds.  
   - On success, the asset moves to the buyer and the seller’s slot is cleared; buyer’s wallet is debited, and the new state is printed.

6. **Sell (`2`)**  
   - Current user’s assets are listed.  
   - User enters the **asset number** to sell.  
   - Other users are asked in turn whether they want to buy that asset.  
   - If a buyer agrees, the seller enters their password to confirm.  
   - Buyer’s wallet is checked; if insufficient, they may add funds.  
   - On success, the asset moves to the buyer and the seller’s wallet is credited; seller’s slot is cleared and the new state is printed.

7. **View assets (`3`)**  
   - Lists the current user’s assets (name, value, asset index).

8. **Continue or exit**  
   After each menu action the program asks to “press 1 for further transactions”. If the user enters `1`, the main menu is shown again; otherwise the program prints a closing message and exits.

---

## Predefined Users

The four predefined users are created in `database.java` (constructor `database(int i)` for `i = 0..3`). Credentials and account numbers:

| Account number | Name    | Password  |
|----------------|---------|-----------|
| 1              | CHURNIKA | churi134  |
| 2              | HARSHA   | harsh113  |
| 3              | MINAKSHI | minu135   |
| 4              | ASRITH   | asr109    |

Each has a wallet balance and a fixed set of assets (names and values). Account number is used when choosing “whose asset to buy” in the buy flow.

---

## Data and Persistence

- User and asset data exist only in memory (arrays in `database`, `signup`, and `loginn`).  
- Nothing is read from or written to disk.  
- When the process exits, all state is lost.  
- Asset and value arrays have fixed maximum sizes (e.g. 100 entries per user in `database`).

---

## Features Summary

- Four predefined users with name, password, account number, wallet balance, and asset list.  
- One signup user per run: name, password, wallet, and a user-defined list of assets.  
- Buy: transfer an asset from one user to another with wallet check and optional top-up; seller confirms with password.  
- Sell: current user offers one asset; first agreeing buyer (with sufficient funds) completes the transaction; seller wallet is credited.  
- View: list the current user’s assets and values.  
- No persistence; no external dependencies beyond the JDK.
