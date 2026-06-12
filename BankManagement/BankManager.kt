package BankManagement

fun main() {
    // listOf -> for immutable list
    // mutableListOf  -> for mutable list
    var bank = Bank(mutableListOf())
    val accOne = BankAccount(1,"Kotlin", bank);
//    println(accOne)
    accOne.deposit(12_000.toDouble())
    accOne.withdraw(2_000.toDouble())

    var accTwo = BankAccount(2,"Java", bank);
    accTwo.deposit(15_000.toDouble())
    accTwo.deposit(17_000.toDouble())
//    println(accOne)

//    for (account in bank.accounts)
//        println(account)

    for (index in 0 until bank.noOfAccounts)
        println(bank.accounts[index])
}

data class Bank(
    var accounts : MutableList<BankAccount>,
    var noOfAccounts : Int = accounts.size
)

class BankAccount(
    val accountNumber: Int,
    val accountHolderName: String,
    var bank : Bank,
    var balance: Double = 0.0
) {
    init {
        bank.accounts.add(this)
        bank.noOfAccounts++;
    }

    fun deposit(amount : Double) {
        if (amount > 0)
            balance += amount
        else
            println("Must be greater than 0.")
    }

    fun withdraw(amount : Double) {
        if (amount in 1.toDouble()..balance.toDouble())
            balance -= amount
        else
            println("Insufficient balance")
    }

    override fun toString() : String {
        return "$accountHolderName@$accountNumber@$balance"
    }
}