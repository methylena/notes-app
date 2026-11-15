import service.NoteService
import model.Note
import utils.readNextInt
import io.github.oshai.kotlinlogging.KotlinLogging

val noteService = NoteService()

fun mainMenu(): Int {
    print(""" 
         > ----------------------------------
         > |        NOTE KEEPER APP         |
         > ----------------------------------
         > | NOTE MENU                      |
         > |   1) Add a note                |
         > |   2) List all notes            |
         > |   3) Update a note             |
         > |   4) Delete a note             |
         > ----------------------------------
         > |   0) Exit                      |
         > ----------------------------------
         > """.trimMargin(">"))
    return readNextInt("==>> ")
}


fun runMenu (){
    var input : Int
    do {
        input = mainMenu()
        when(input) {
            1 ->addNote()
            2 ->listNotes()
            3 -> updateNote()
            4 -> deleteNote()
            0 -> println("Exiting App ")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}


fun listNotes() {
    println(noteService.getNotes())
}
private val logger = KotlinLogging.logger {}

fun main(){
    logger.info { "Notes App Started" }
    runMenu()
    logger.info { "Notes App Exiting" }

}
fun readNextBoolean(prompt: String = ""): Boolean {
    print(prompt)
    return when (readlnOrNull()?.lowercase()) {
        "y", "yes", "true" -> true
        else -> false
    }
}
fun addNote(){
    val title = readNextLine("Title: ")
    val body = readNextLine("Body: ")
    val priority = readNextInt("Priority (1-5): ")
    val category = readNextLine("Category: ")
    val isArchived = readNextBoolean("IsArchived: ")

    noteService.addNote(
        Note(0, title, body, priority, category, isArchived)
    )

    println("Note added")
}

fun deleteNote() {
    print("Enter ID to delete: ")
    val id = readln().toInt()

    if (noteService.deleteNote(id)) {
        println("Deleted")
    } else {
        println("Not found")
    }
}

fun updateNote() {
    print("Enter ID to update: ")
    val id = readln().toInt()

    val title = readNextLine("Title: ")
    val body = readNextLine("Body: ")
    val priority = readNextInt("Priority (1-5): ")
    val category = readNextLine("Category: ")
    val isArchived = readNextBoolean("IsArchived: ")

    val updated = Note(id, title, body, priority, category, isArchived)

    if (noteService.updateNote(id, updated)) {
        println("Updated")
    } else {
        println("Not found")
    }
}


fun readNextLine(prompt: String = ""): String {
    print(prompt)
    return readln()
}

fun readNextChar(prompt: String = ""): Char {
    while (true) {
        print(prompt)
        val input = readln().trim()

        if (input.length == 1) {
            return input[0]
        }

        println("Please enter exactly one character.")
    }
}






