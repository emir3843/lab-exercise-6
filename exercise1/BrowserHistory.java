/**
 * BrowserHistory.java
 *
 * Your Name:        Emir Böke
 * Your Student ID:  240446601
 * Your Date:        24.11.2026
 */

public class BrowserHistory {

    private Stack backStack;
    private Stack forwardStack;
    private String currentPage;

    public BrowserHistory() {
        backStack = new Stack();
        forwardStack = new Stack();
        currentPage = null;
    }

    // STEP 1: visit(String url)
    public void visit(String url) {
        if (currentPage != null) {
            backStack.push(currentPage);
        }
        currentPage = url;
        clearStack(forwardStack);
        System.out.println("Visited: " + currentPage);
    }

    // STEP 2: goBack()
    public void goBack() {
        if (backStack.isEmpty()) {
            System.out.println("Cannot go back!");
            return;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        System.out.println("Went back to: " + currentPage);
    }

    // STEP 3: goForward()
    public void goForward() {
        if (forwardStack.isEmpty()) {
            System.out.println("Cannot go forward!");
            return;
        }
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        System.out.println("Went forward to: " + currentPage);
    }

    // STEP 4: Display the current webpage.
    public void displayCurrentPage() {
        if (currentPage == null) {
            System.out.println("No page is open.");
        } else {
            System.out.println("Current page: " + currentPage);
        }
    }

    // STEP 5: Clear all elements from a stack.
    private void clearStack(Stack stack) {
        while (!stack.isEmpty()) {
            stack.pop();
        }
    }

    public void displayHistory() {
        System.out.println("\n========== BROWSER HISTORY ==========");

        System.out.println("Current page: " + currentPage);

        System.out.print("Back stack (top -> bottom): ");
        backStack.display();

        System.out.print("Forward stack (top -> bottom): ");
        forwardStack.display();

        System.out.println("=====================================");

    }
}
