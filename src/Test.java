import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;


//Given time series data in format like= User -> Time -> Mood
/*
*	Abhishek 1 Happy
*  Ankit 2 Happy	
*	Aditya 1 Sad
*	Amrish 4 Happy
*
*	define setter and getter method to set and get the user.
*	set(String user, int time, String mood);
*	get(String user, int time);
*
*	If we are able to find the user's entry with mood in that specific time return it.
*  else find the last entry for that user and if that have time less than asked time, return from that entry.
*  else return Not-Found
*  Note- Format to return - Name time mood.
* 
* */

/*Solution
 * We can transform it like below-
 * Amrish -> [1-> Happy, 2-> Happy, 4->Sad]
 * Aditya -> [1-> Sad]
 * */

public class Test {

	public static void main(String[] args) {
		setMood("Amrish", 1, "Happy");
		setMood("Amrish", 2, "Happy");
		setMood("Aditya", 1, "Happy");
		setMood("Amrish", 3, "Sad");
		setMood("Raj", 2, "Sad");
		
		
		System.out.println(getMood("Amrish", 1)); //"Amrish", 1, "Happy"
		System.out.println(getMood("Raj", 1));// 'NA
		System.out.println(getMood("Raj", 3));
		System.out.println(getMood("Hitesh", 1));//NA

	}

	public static Map<String, LinkedList<Mood>> moodMap = new HashMap<String, LinkedList<Mood>>();
	
	public static void setMood(String name, int time, String mood) {
		if(!moodMap.containsKey(name)) {
			moodMap.put(name, new LinkedList<Mood>());
		}
		moodMap.get(name).add(new Mood(time, mood));
		
	}
	
	public static String getMood(String name, int time) {
		if(moodMap.containsKey(name)) {
			Mood m = moodMap.get(name).stream().filter(i -> i.time== time).findFirst().orElse(moodMap.get(name).getLast());
			if(m.time <= time)
				return name+" "+m.time+" "+m.mood;
			else return "Not found"; 
			
		}
		else return "Not Found";
	}
}
class Mood{
	int time;
	String mood;
	
	Mood(int time, String mood) {
		this.time = time;
		this.mood = mood;
	}
	
}
