package Exercise1;

public class BrowserHistory {

    private Stack backStack;
    private Stack forwardStack;
    private String currentPage;

    public BrowserHistory() {
        backStack = new Stack();
        forwardStack = new Stack();
        currentPage = null;
    }

    // STEP 1: Implement visit(String url).
    public void visit(String url) {
        // 1. If currentPage is not null, push it onto backStack.
        if(currentPage!=null){
            backStack.push(currentPage);
        }
        // 2. Assign url to currentPage.
        currentPage=url;
        // 3. Clear forwardStack because visiting a new page creates a new navigation path.
        clearStack(forwardStack);
        // 4. Print the visited webpage. Ex: ("Visited: " + currentPage)
        System.out.println("Visited: " + currentPage);

    }

    // STEP 2: Implement goBack().
    public void goBack() {
        // 1. Check whether backStack is empty. İf empty, give a message as ("Cannot go back!") and return
        if(backStack.isEmpty()){
            System.out.println("Cannot go back!");
            return;
        }
        // 3. Push currentPage onto forwardStack.
        forwardStack.push(currentPage);
        // 4. Pop the previous webpage from backStack.
        // 5. Assign the popped webpage to currentPage.
        currentPage=backStack.pop();
        // 6. Print the current webpage. EX:("Went back to: " + currentPage)
        System.out.println("Went back to: " + currentPage);
    }

    // STEP 3: Implement goForward().
    public void goForward() {
        // 1. Check whether forwardStack is empty. If empty, print a message ("Cannot go forward!") and return.
        if(forwardStack.isEmpty()){
            System.out.println("Cannot go forward!");
            return;
        }
        // 3. Push currentPage onto backStack.
        backStack.push(currentPage);
        // 4. Pop a webpage from forwardStack.
        // 5. Assign it to currentPage.
        currentPage=forwardStack.pop();
        // 6. Print the current webpage. ("Went forward to: " + currentPage)
        System.out.println("Went forward to: " + currentPage);

    }

    // STEP 4: Display the current webpage.
    public void displayCurrentPage() {
        // If currentPage is null, print that no page is open.
        if(currentPage==null){
            System.out.println("No page is open");
            return;
        }
        // Otherwise, print the currentPage.
        System.out.println("Current Page: "+currentPage);

    }

    // STEP 5: ClearStack
    // Clear all elements from a stack.
    // Use pop() repeatedly until the stack becomes empty. (use while loop)
    // This method is needed when visiting a new webpage.

    private void clearStack(Stack stack) {
        while(!stack.isEmpty()){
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