import java.util.Scanner;

public class TFQuestion extends Question {

	boolean trueFalse;
	
	public TFQuestion()
	{
		super();
		trueFalse = false;
	}
	
	public TFQuestion(int p, int e, String t, boolean tf)
	{
		super(p,e,t);
		trueFalse = tf;
	}
	public void askQuestion(Scanner kb)
	{
		System.out.print(questionText+ " ");
		
			while(!kb.hasNextBoolean())
			{
				System.out.print("Please type in either true or false!");
				kb.next();
			}
		boolean answer = kb.nextBoolean();
		
		if(answer == trueFalse)
		{
			pointsEarned = questionPoints;
			System.out.println("Correct!");
		}
		else
		{
			pointsEarned = 0;
			System.out.println("Incorrect! The answer was " + trueFalse);
		}
		
		
	}
	
	

	
	
}
