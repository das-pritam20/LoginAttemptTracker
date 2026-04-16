/*
5. Login Attempt Tracker
A website limits login attempts to 3 tries.
If you implement the login() function with a local counter, will the restriction work? Why or why not?
How can a static variable help implement this feature correctly?
*/

class LoginAttemptTracker{
	static count = 3;
	String userName = "Pritam Das";
	String password = "Pritam@12321";
	public static void login(String uName, String pass){
		if(count<=0){
			Sysyem.out.println("No more Attempts Left for today...");
		}
		else{
			if(uName.equals(userName) && pass.equals(password)){
				System.out.println("Login Successful...");
			}
			else{
				count--;
				System.out.println("Invalid Cedentials! login again.");
				System.out.println(count + " Attempts left...");
			}
		}
	}

}