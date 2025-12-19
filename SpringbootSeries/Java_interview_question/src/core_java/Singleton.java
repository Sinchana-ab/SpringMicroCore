package core_java;
/*- Logger: Only one logger instance to avoid inconsistent logging.
- Configuration Manager: One source of truth for app settings.
- Database Connection Pool: One pool manager to optimize resource usage.
- Thread Pool: One executor service managing threads.
- Cache Manager: One cache instance to avoid duplication.
*/
public class Singleton extends Thread {
	private static Singleton instance;
	//avoid the by default jvm creating objects
	private Singleton() {
	}
	
	public static synchronized Singleton getInstance () {
		//sharing only one instance over the project 
		if(instance == null) {
			instance = new Singleton();
		}
		
		return instance;
	}
	
	public void log(String message) {
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getId());
        System.out.println("LOG: " + message);
    }
	public static void main(String[] args) {
		Singleton.getInstance().log("the service a is called");
		Singleton.getInstance().log("the service B is called");
	}
}	


