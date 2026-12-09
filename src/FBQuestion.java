import java.util.Scanner;

public class FBQuestion extends Question{

	String fillBlank;
	
	public FBQuestion()
	{
		super();
		fillBlank = "N/A";
	}
	
	public FBQuestion(int p, int e, String t, String fb)
	{
		super(p,e,t);
		fillBlank = fb;
	}
	public void askQuestion(Scanner kb)
	{
		System.out.print(questionText + " ");
		String answer = kb.next();
		
		if(answer.equalsIgnoreCase(fillBlank))
		{
			pointsEarned = questionPoints;
			System.out.println("Correct!");
		}
		else
		{
			pointsEarned = 0;
			System.out.println("Incorrect! The answer was " + fillBlank);
		}
	}
}
