package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Date;

public class JavaUtility {

	public String getSystemDateAndTime() {
		Date d=new Date();
		String currentDateAndTime=d.toString().replace(" ", "").replace(":", "");
		return currentDateAndTime;
	}
}
