# ATM System - State Design Pattern Implementation

This project implements an ATM (Automated Teller Machine) system using the State Design Pattern to manage different states and eliminate complex nested if-else statements.

## Design Pattern Used
**State Pattern** - Allows an object to alter its behavior when its internal state changes. The object will appear to change its class.

## Project Structure
```
ATM/
├── models/
│   ├── Account.java          # Account entity with balance operations
│   ├── ATMCard.java          # ATM card entity
│   └── TransactionType.java  # Enum for transaction types
├── states/
│   ├── ATMState.java         # State interface (now includes displayOptions)
│   ├── IdleState.java        # Initial state - waiting for card (shows card options)
│   ├── CardInsertedState.java# Card inserted - waiting for PIN (shows PIN options)
│   ├── PinValidatedState.java# PIN validated - showing transaction menu
│   └── TransactionState.java # Processing transaction amount input
├── ATMContext.java           # Main ATM context managing states
├── ATMDemo.java              # Demo application
└── README.md                 # This file
```

## UML Class Diagram

```
                    ┌─────────────────┐
                    │   ATMContext    │
                    ├─────────────────┤
                    │ - currentState  │
                    │ - currentCard   │
                    │ - currentAccount│
                    │ - accountDB     │
                    │ - wrongPinAtt   │
                    │ - selectedTxn   │
                    ├─────────────────┤
                    │ + insertCard()  │
                    │ + enterPin()    │
                    │ + selectTrans() │
                    │ + enterAmount() │
                    │ + ejectCard()   │
                    │ + cancelTrans() │
                    │ + getState()    │
                    │ + setState()    │
                    └─────────────────┘
                            │
                            │ uses
                            ▼
                    ┌─────────────────┐
                    │  <<interface>>  │
                    │    ATMState     │
                    ├─────────────────┤
                    │ + insertCard()  │
                    │ + enterPin()    │
                    │ + selectTrans() │
                    │ + enterAmount() │
                    │ + ejectCard()   │
                    │ + cancelTrans() │
                    │ + displayOpts() │
                    └─────────────────┘
                            ▲
                            │ implements
              ┌─────────────┼─────────────┐
              │             │             │
    ┌─────────────┐ ┌──────────────┐ ┌─────────────────┐
    │  IdleState  │ │CardInserted  │ │ PinValidated    │
    │             │ │   State      │ │    State        │
    └─────────────┘ └──────────────┘ └─────────────────┘
                            │
                            │
                    ┌──────────────┐
                    │Transaction   │
                    │   State      │
                    └──────────────┘

    ┌─────────────────┐         ┌─────────────────┐
    │    Account      │         │    ATMCard      │
    ├─────────────────┤         ├─────────────────┤
    │ - accountNumber │         │ - cardNumber    │
    │ - pin           │         │ - accountNumber │
    │ - balance       │         │ - isBlocked     │
    ├─────────────────┤         ├─────────────────┤
    │ + validatePin() │         │ + blockCard()   │
    │ + withdraw()    │         │ + isBlocked()   │
    │ + deposit()     │         └─────────────────┘
    │ + getBalance()  │
    └─────────────────┘

    ┌─────────────────┐
    │ TransactionType │
    ├─────────────────┤
    │ BALANCE         │
    │ WITHDRAW        │
    │ DEPOSIT         │
    └─────────────────┘
```

## How the State Pattern is Used
- **ATMContext** holds the current `ATMState` and delegates all user-driven actions to it. Each state encapsulates its own behavior for those actions.
- Each state class implements state-specific behavior and transitions:
  - **IdleState**: Accepts a card and transitions to `CardInsertedState`.
  - **CardInsertedState**: Validates PIN and transitions to `PinValidatedState` or ejects/blocks.
  - **PinValidatedState**: Presents a transaction menu; for balance it prints immediately and ejects, for withdraw/deposit it transitions to `TransactionState` for amount input.
  - **TransactionState**: Processes the amount and completes the transaction before ejecting the card back to `IdleState`.
- The `ATMState` interface now includes `displayOptions()`, so UI menus are provided by each state, eliminating centralized conditionals.

## Running the Demo
1. Compile and run `ATMDemo`.
2. Use the displayed options. Test cards are already provided in `ATMDemo`.

## Notes on Differences from the Original
- Removed centralized menu switches in `ATMDemo` and moved per-state menus into states via `displayOptions()`.
- Introduced `TransactionType` enum (for future extensibility), while keeping the public API stable.
- Clearer state transitions and single-responsibility per class, reducing nested conditionals.
