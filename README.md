# DCIT 201 Assignment 1

**Name:** Boansi Prince Agyei
**Student ID:** 22444954
**Repository:** https://github.com/King-Falcon/dcit201-assignment1-java-22444954

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Ama Mensah (024****567): GHS 1650.00
John Mensah (055****543): GHS 300.00
Transactions: 3
Balance: GHS 1650.0
```

### README Question Answer
The class has no setBalance().If we included this method, someone could change the wallet balance to any amount without depositing money. There is no getPin() because this would expose confidential information and make it easier for unauthorized people to access the wallet. This is possible because of encapsulation, which protects sensitive data from unauthorized access or modification. If it was public, any class could directly change it without following the wallet's rules

## AI use
At each point of writing a code, I used AI to cross check whether what is written is either on point or needs some correction before i look through to push it to my repository