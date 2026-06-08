package Utils.Enums;

import java.io.Serializable;

public enum BrowserOption implements Serializable  {
	CHROME,EDGE;
	
	@Override
	public String toString() {
		switch (this) {
		case CHROME:
			return "chrome";
		case EDGE:
			return "edge";
		default:
			return "chrome";
		}
	}
	
}
