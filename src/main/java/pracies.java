import java.time.LocalDate;
import java.time.LocalTime;

public class pracies {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 LocalDate currentDate = LocalDate.now();
		 LocalDate currentMin = LocalDate.MIN;
		 LocalTime currentTime = LocalTime.now();
//		System.out.println(currentTime.getMinute()+currentTime.getSecond());
		 String curtentime = currentTime.toString();
		 System.out.println(curtentime);
//		 System.out.println(currentDate);
	
	}

}
