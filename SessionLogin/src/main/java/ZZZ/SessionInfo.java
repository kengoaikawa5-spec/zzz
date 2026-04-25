package ZZZ;

import java.io.Serializable;

public class SessionInfo implements Serializable {
	
	private String sessionusername;
	private String sessiontime;

	public void setSessionusername(String sessionusername) {
		
		this.sessionusername = sessionusername;
		
	}
	
	public String getSessionusername() {
		
		return this.sessionusername;
		
	}
	
   public void setSessiontime(String sessiontime) {
		
		this.sessiontime = sessiontime;
		
	}
	
	public String getSessiontime() {
		
		return this.sessiontime;
	
	}
	
	
}

