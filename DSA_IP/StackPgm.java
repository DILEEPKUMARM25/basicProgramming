package DSA_IP;


import java.util.Stack;

class WebHistory {
	Stack<String> backwardstack, forwardstack;
	String currentPage;

	public WebHistory() {
		backwardstack = new Stack<String>();
		forwardstack = new Stack<String>();
		currentPage = "Home Page";
	}

	public void addPage(String newPage) {
		backwardstack.push(currentPage);
		currentPage = newPage;
		forwardstack.clear();
	}  

	public void previousPage() {
		if (!backwardstack.isEmpty()) {
			forwardstack.push(currentPage);
			currentPage = backwardstack.pop();
		}
	}

	public void nextPage() {
		if (!forwardstack.isEmpty()) {
			backwardstack.push(currentPage);
			currentPage = forwardstack.pop();
		}
	}

	public void webHistory() {
		for (String pages : backwardstack) {
			System.out.println(pages);
		}
	}

	public String getCurrentPage() {
		backwardstack.push(currentPage);
		return "Current Page :" + currentPage;
	}
}

public class StackPgm {

	public static void main(String[] args) {
		WebHistory web = new WebHistory();
		web.addPage("Amazon");
		web.addPage("Amazon Home Page");
		web.previousPage();
		web.addPage("HeadPhones");
//		web.addPage("boAt");
//		web.previousPage();
//		web.previousPage();
//		
//		web.previousPage();
//		web.nextPage();
		System.out.println(web.getCurrentPage());
//		web.addPage("Amazon web");
//		System.out.println(web.getCurrentPage());
		web.webHistory();

	}

}
