package utilities;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;

public class Timely_Reports_Struture {

	public static void main(String[] args) {
		// Get the current date
		LocalDate currentDate = LocalDate.now();

		// Create directories for year, month, and date
		createReportDirectories(currentDate.getYear(), currentDate.getMonthValue(), currentDate.getDayOfMonth());
	}

	public static void createReportDirectories(int year, int month, int day) {
		try {
			// Create directories for year, month, and date
			Path yearPath = Paths.get("Reports", String.valueOf(year));
			Path monthPath = yearPath.resolve(String.format("%02d", month));
			Path dayPath = monthPath.resolve(String.format("%02d", day));

			Files.createDirectories(dayPath);

//			System.out.println("Report directories created successfully.");
//			System.out.println("Year: " + yearPath);
//			System.out.println("Month: " + monthPath);
//			System.out.println("Day: " + dayPath);
		} catch (Exception e) {
			System.err.println("Error creating report directories: " + e.getMessage());
		}
	}
}
