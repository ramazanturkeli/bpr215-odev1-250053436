public class BrowserHistory {
    private LinkedStack<String> backStack;
    private LinkedStack<String> forwardStack;
    private String currentPage;

    public BrowserHistory(String homePage) {
        validateUrl(homePage);
        this.backStack = new LinkedStack<>();
        this.forwardStack = new LinkedStack<>();
        this.currentPage = homePage;
    }

    private void validateUrl(String url) {
        if (url == null || !url.startsWith("https://")) {
            throw new IllegalArgumentException("Gecersiz adres: URL https:// ile baslamalidir.");
        }
    }

    public void visit(String url) {
        validateUrl(url);
        backStack.push(currentPage);
        forwardStack.clear();
        currentPage = url;
    }

    public boolean back() {
        if (backStack.isEmpty()) {
            return false;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        return true;
    }

    public boolean forward() {
        if (forwardStack.isEmpty()) {
            return false;
        }
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        return true;
    }

    public void printState() {
        System.out.println("Su an: " + currentPage + " | Geri: " + backStack + " | Ileri: " + forwardStack);
    }
}