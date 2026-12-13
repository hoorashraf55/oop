
package com.example.kotlinoopassignment.question1

class BankAccount(
    val accountID: String = "ACC-000",
    var balance: Double = 0.0
) {

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited $amount -> New balance: $balance")
        }
    }

    fun withdraw(amount: Double) {
        if (amount <= 0) {
            println("Error: Invalid withdrawal amount")
        } else if (balance >= amount) {
            balance -= amount
            println("Withdrew $amount -> New balance: $balance")
        } else {
            println("Error: Insufficient balance to withdraw $amount")
        }
    }

    override fun toString(): String {
        return "Account $accountID created with balance: ${balance.toInt()}"
    }
}

