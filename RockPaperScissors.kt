import java.util.Locale.getDefault

fun main() {
    var tries = 3
    while (tries-- > 0) {
        println("Tries Left : "+(tries+1))
        val computerChoice = (1..3).random()
        print("Your choice (Rock(R), Paper(P), Scissor(S)) : ")
        var yourChoice = readln()
        yourChoice = yourChoice.lowercase(getDefault())
        output(choiceToInt(yourChoice), computerChoice)
        println()
    }
}

fun choiceToInt(yourChoice: String): Int {
    if (yourChoice == "rock" || yourChoice.startsWith("r"))
        return 1
    else if (yourChoice == "paper" || yourChoice.startsWith("p"))
        return 2
    else if (yourChoice == "scissor" || yourChoice.startsWith("s"))
        return 3
    return 0
}

fun intToChoice(choice: Int): String {
    if (choice == 1)
        return "Rock"
    if (choice == 2)
        return "Paper"
    return "Scissor"
}

fun output(yourChoice: Int, computerChoice: Int) {
    println("Your choice is: "+intToChoice(yourChoice))
    println("Computer choice is: "+intToChoice(computerChoice))

    if (yourChoice == computerChoice) {
        println("Tie")
        return
    }

    if ((yourChoice == 1 && computerChoice == 3) ||
        (yourChoice == 2 && computerChoice == 1) ||
        (yourChoice == 3 && computerChoice == 2)) {
        println("Your Won")
    }
    else
        println("Your Lose")
}