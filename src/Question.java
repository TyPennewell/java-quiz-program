import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File; 

public class Question {

	int questionPoints,pointsEarned;
	
	String questionText;
	
	public Question()
	{
		questionPoints = 0;
		pointsEarned = 0;
		questionText = "N/A";
		
	}
	
	public Question(int p, int e, String t)
	{
		questionPoints = p;
		pointsEarned = e;
		questionText = t;
	}
	
	public int getPoints()
	{
		return questionPoints;
	}
	
	public int getEarned()
	{
		return pointsEarned;
		
	}
	
	public String toString()
	{
		return pointsEarned + "/" + questionPoints;
	}
	
	public void askQuestion(Scanner kb)
	{
		
	}
	public void print()
	{
		System.out.println("Score: " + toString());
		System.out.println();
	}
	
}

//The challenges that I faced when making this code was figuring out the types for each different kind of question. At first I didn't even
//Realize that I needed to take that into account and thought I was just going to have it print the questions and then have the user enter
//an correct or incorrect answer from it and then it would say correct or incorrect. But instead I figured out I needed to take this into account
// and so I had to make an if/else if/else to make it so that it would differentiate between the 3 different types of questions and then 
//according adjust to the question and have the user either pick a letter, fill in the blank, or type in true or false
//This was much more difficult then I thought and I had to adjust each different type to its said boolean, char, or string

//I also faced input mismatch exception in some cases the quizquestion.txt questions would take up 2 lines but the code would only read one line for
//the question. For the first question it only read the first half of the sentence then the nextBoolean() would try to read the next word (the). 
// instead of the true answer which was false. It ended up crashing a few times and really made me mad. 

//The reason for making separate subclasses is because the subclasses keep the coder from writing the same code 3 times over. The parts every question
//shares go into (Question) once, and each subclass only adds what makes it different: its type of answer and how it checks said answer.

//sources I used https://www.geeksforgeeks.org/java/online-quiz-system-in-java/ and Claude for understanding the topics more in depth.
