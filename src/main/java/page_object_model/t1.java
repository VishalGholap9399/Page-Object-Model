package page_object_model;

public class t1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DriverManager.initDriver();
		DriverManager.getDriver().get("https://tenor.com/view/hii-guys-gif-25064920");
		DriverManager.quitDriver();

	}

}
