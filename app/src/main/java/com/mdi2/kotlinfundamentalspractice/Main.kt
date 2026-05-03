package com.mdi2.kotlinfundamentalspractice

fun main(){
    println("======== Challenge 1 =========")
    val myCountry: String = "USA"
    var currentCourse : String = "MDI2"
    println("My country is $myCountry")
    println("I am currently enrolled in $currentCourse")

    val birthYear: Int = 1990
    var favoriteFood: String = "Pizza"
    println("My birthyear is $birthYear")
    println("My favorite food is $favoriteFood")
    favoriteFood = "Sushi"
    println("I changed my mind my new favorite food is $favoriteFood")
    println("===== end of Challenge 1 =====\n")

    println("======== Challenge 2 =========")
    val name: String = "Tom"
    val age: Int = 36
    val student: Boolean = true
    val height: Double = 66.00
    val mobileApps: List<String> = listOf("Discord","Chrome","Youtube")
    println("My name is $name")
    println("My age is $age")
    println("It is $student that I am a student")
    println("My height in inches is $height")
    println("My 3 favorite mobile apps are: $mobileApps")
    println("===== end of Challenge 2 =====\n")

    println("======== Challenge 3 =========")
    val mySchool: String="SDGKU - MDI2"
    val location: String="San Diego,CA"
    val show: String="Gen V"
    val whatILikeToDo: String="tv shows"
    println("I am current enrolled in $mySchool. I live in $location. I like to watch $whatILikeToDo. The current show that I am watching is $show.")
    println("===== end of Challenge 3 =====\n")

    println("======== Challenge 4 =========")
    val number: Int = -5
    println("Is this number:$number positive? ${number>0}")
    print("print out the numbers 1-10: ")
    for(i in 1..10){
        print(i)
        if(i!=10) {
            print(", ")
        }
    }
    print("\n")
    val subjects: List<String> = listOf("Math","English","Science","P.E.")
    print("These are the subject that we provide: ")
    for(subject in subjects){
        print(subject)
        if(subject!=subjects.last()){print(", ")}else{print("\n")}
    }
    println("===== end of Challenge 4 =====\n")

    println("======== Challenge 5 =========")
    val gpa: Double = 2.5
    print("GPA is $gpa: ")
    when {
        gpa in 3.5..4.0 -> print("A -> ${gpaPassOrFail(gpa)}\n")
        gpa in 3.0..3.49 -> print("B -> ${gpaPassOrFail(gpa)}\n")
        gpa in 2.5..2.99 -> print("C -> ${gpaPassOrFail(gpa)}\n")
        gpa in 2.0..2.49 -> print("D -> ${gpaPassOrFail(gpa)}\n")
        else -> println("F")
    }
    println("===== end of Challenge 5 =====\n")

    println("======== Challenge 6 ========")
    print("Enter the product price: ")
    val productPrice = readLine()!!.toDouble()

    print("Enter quantity: ")
    val numberOfItems = readLine()!!.toInt()

    val totalCost = productPrice * numberOfItems

    if (totalCost > 100) {
        println("Total Cost is over $100: Discount applied!")
    } else {
        println("Total Cost is under $100: No discount applied.")
    }
    println()
    println("Product price: $$productPrice")
    println("Quantity: $numberOfItems")
    println("Total cost: $$totalCost")
    println("===== end of Challenge 6 =====")

}
fun gpaPassOrFail(gpa: Double): String{
    if(gpa >= 2.0){
        return "Pass"
    }else {
        return "Fail"
    }
}