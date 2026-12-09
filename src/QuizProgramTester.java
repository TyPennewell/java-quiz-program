import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class QuizProgramTester {
	
	public void askQuestion(Scanner kb)
	{
		
	}

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub

			Scanner kb = new Scanner(System.in);
			Scanner filein = new Scanner(new File("QuizQuestions.txt"));
			System.out.println("Welcome to Ty's Super Awesome Quiz!");
			System.out.println("You Are About To Answer 3 Different Types of Questions.");
			System.out.println("What is Your Name?");
			String name = kb.nextLine();
			System.out.println("Good Luck " + name + "! Get Ready----> ");
			System.out.println(" ");
			
			//first line of the file is how many questions there are 
			int count = filein.nextInt();
			Question[] quiz = new Question[count];
			
			//reads each question, type, text, answer, points
			for(int i = 0; i <count; i++)
			{
				int type = filein.nextInt();
				filein.nextLine();   //skips the rest of the type line
				String text = filein.nextLine();  //first line of the question
			
				if(type == 1) //true/false
				{
					text = text + " " + filein.nextLine(); //adds the questions second line
					boolean answer = filein.nextBoolean(); //reads the next word in the file / answer
					int points = filein.nextInt();  //reads the next number (the points for said question)
					quiz[i] = new TFQuestion(points, 0, text, answer); //builds a true false question using the constructor. points is 0 because no answer yet
				}   // quiz[i] stores it in spot i of the array
				else if(type == 2)  //multi Choice
				{    // no nextChar()
					text = text + " " + filein.nextLine(); //adds the questions second line
					char answer = filein.next().charAt(0); //reads the next word (b) as string, takes the first letter which turns b int char 'b'
					int points = filein.nextInt();
					quiz[i] = new MCQuestion(points, 0, text, answer);
				}
				else    //fill in the blank  // only one line so nothing extra
				{
					String answer = filein.next(); //reads the answer word (constructor) and keeps it as a string
					int points = filein.nextInt();
					quiz[i] = new FBQuestion(points, 0, text, answer);
				}
				
			}
			filein.close();
			
			//randomizing order
			for(int i = 0; i < quiz.length;i++)
			{
				int r = (int)(Math.random()*quiz.length);
				Question temp = quiz[i];
				quiz[i] = quiz[r];
				quiz[r] = temp;
			}
			
			//asks every question, shows each score, and adds up the totals
			int totalEarned = 0; 
			int totalPoints = 0;
	
			//asks every question and shows the right score after each one
			for(int i = 0; i <quiz.length; i++)
			{
				quiz[i].askQuestion(kb);
				quiz[i].print();
				System.out.println();
				
			}
			
			System.out.println("------ Results for " + name + " ------");
			//after all the questions are answered this shows the results and adds them all up
			for(int i = 0; i < quiz.length; i++)
			{
				System.out.println(quiz[i]);
				totalEarned = totalEarned + quiz[i].getEarned();
				totalPoints = totalPoints + quiz[i].getPoints();
			}
			System.out.println("Final Score: " +totalEarned + "/" + totalPoints);
			
		}
		
	}

