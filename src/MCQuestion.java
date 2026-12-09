import java.util.Scanner;

public class MCQuestion extends Question {

	char multiChoice;
	
	public MCQuestion()
	{
		super();
		multiChoice = '_';
	}
	
	public MCQuestion(int p, int e, String t, char mc)
	{
		super(p,e,t);
		multiChoice = mc;
	}
	
	public void askQuestion(Scanner kb)
	{
		System.out.print(questionText + " ");
		char answer = kb.next().toUpperCase().charAt(0);
		
		if( answer == Character.toUpperCase(multiChoice))
		{
			pointsEarned = questionPoints;
			System.out.println("Correct!");
			
		}
		else
		{
			pointsEarned = 0;
			System.out.println("Incorrect! The answer was " + multiChoice);
		}
	}
}
