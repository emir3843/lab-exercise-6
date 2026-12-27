/**
 * BrowserDemo.java
 *
 * Your Name:        Emir Böke
 * Your Student ID:  240446601
 * Your Date:        24.11.2026
 */

public class BrowserDemo {
    public static void main(String[] args) {

        BrowserHistory browser = new BrowserHistory();

        // STEP 1: Visit webpages.
        browser.visit("google.com");
        browser.visit("youtube.com");
        browser.goBack();

        browser.visit("Facebook.com");
        browser.goBack();

        // STEP 3: Go forward once.
        browser.goForward();

        // STEP 4: Visit a new webpage.
        browser.visit("stackoverflow.com");

        // STEP 5: Display the current webpage.
        browser.displayCurrentPage();

        // STEP 6: Display the complete browser history.
        browser.displayHistory();
    }
}

/*
 * ===================== D. ANALYSIS =====================
 *
 * 1. Current page after each operation:
 *
 *    Operation               Current page
 *    Initial state           null (no page is open)
 *    Visit Google            google.com
 *    Visit YouTube           youtube.com
 *    Go back                 google.com
 *    Visit Facebook          Facebook.com
 *    Go back                 google.com
 *    Go forward              Facebook.com
 *    Visit StackOverflow     stackoverflow.com
 *
 * 2. What happens to the forward stack when a new page is visited?
 *    It is cleared (all elements are popped). Visiting a new page creates a new
 *    navigation path, so the old "forward" pages are no longer reachable.
 *    Example: after "Go back" to google.com, youtube.com is in the forward stack;
 *    visiting Facebook.com removes youtube.com from it.
 *
 * 3. Why are stacks appropriate for this problem?
 *    Browser navigation works in LIFO (Last In, First Out) order: the last page
 *    we left is the first page we return to with Back (and the same for Forward).
 *    A stack gives exactly this behaviour, and push/pop/peek all run in O(1).
 *
 * 4. Time complexity:
 *
 *    Method        Time Complexity    Explanation
 *    push()        O(1)               A new node is created and linked to top; no traversal.
 *    pop()         O(1)               Only the top reference is moved to top.next.
 *    peek()        O(1)               Only top.data is returned.
 *    visit()       O(n) (worst case)  push is O(1), but clearStack pops every element of the
 *                                     forward stack; if it has n pages this takes O(n).
 *                                     (O(1) when the forward stack is empty.)
 *    goBack()      O(1)               One push + one pop, both O(1).
 *    goForward()   O(1)               One push + one pop, both O(1).
 */
