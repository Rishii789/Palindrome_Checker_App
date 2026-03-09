import java.util.*;

// ================= UC11: OOP Palindrome Service =================
class PalindromeChecker {

    public boolean checkPalindrome(String str) {

        String normalized = str.replaceAll("\\s+", "").toLowerCase();
        char[] arr = normalized.toCharArray();

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            if (arr[start] != arr[end]) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }
}

// ================= UC12 Strategy Pattern =================
interface PalindromeStrategy {
    boolean isPalindrome(String str);
}

class StackStrategy implements PalindromeStrategy {

    public boolean isPalindrome(String str) {

        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) {
            stack.push(c);
        }

        for (char c : str.toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }

        return true;
    }
}

class DequeStrategy implements PalindromeStrategy {

    public boolean isPalindrome(String str) {

        Deque<Character> deque = new LinkedList<>();

        for (char c : str.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {

            char front = deque.removeFirst();
            char rear = deque.removeLast();

            if (front != rear) {
                return false;
            }
        }

        return true;
    }
}

// ================= MAIN APPLICATION =================
public class UseCase13PalindromeCheckerApp {

    // Node for UC8 Linked List
    static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    // ================= UC1 =================
    public static Boolean PalindromeChecker1(String str) {

        int j = str.length() - 1;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }

            j--;
        }

        return true;
    }

    // ================= UC2 =================
    public static Boolean PalindromeChecker2(String str) {

        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed = reversed + str.charAt(i);
        }

        return str.equals(reversed);
    }

    // ================= UC3 =================
    public static Boolean PalindromeChecker3(String str) {

        char[] arr = str.toCharArray();

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {

            if (arr[start] != arr[end]) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    // ================= UC4 =================
    public static Boolean PalindromeChecker4(String str) {

        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) {
            stack.push(c);
        }

        for (char c : str.toCharArray()) {

            if (c != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    // ================= UC5 =================
    public static Boolean PalindromeChecker5(String str) {

        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) {

            queue.add(c);
            stack.push(c);
        }

        while (!queue.isEmpty()) {

            if (queue.remove() != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    // ================= UC6 =================
    public static Boolean PalindromeChecker6(String str) {

        Deque<Character> deque = new LinkedList<>();

        for (char c : str.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {

            char front = deque.removeFirst();
            char rear = deque.removeLast();

            if (front != rear) {
                return false;
            }
        }

        return true;
    }

    // ================= UC8 Linked List =================
    public static Boolean PalindromeChecker8(String str) {

        if (str.length() == 0)
            return true;

        Node head = new Node(str.charAt(0));
        Node temp = head;

        for (int i = 1; i < str.length(); i++) {
            temp.next = new Node(str.charAt(i));
            temp = temp.next;
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        Node prev = null;
        Node curr = slow;

        while (curr != null) {

            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node first = head;
        Node second = prev;

        while (second != null) {

            if (first.data != second.data)
                return false;

            first = first.next;
            second = second.next;
        }

        return true;
    }

    // ================= UC9 Recursion =================
    public static Boolean PalindromeChecker9(String str, int start, int end) {

        if (start >= end)
            return true;

        if (str.charAt(start) != str.charAt(end))
            return false;

        return PalindromeChecker9(str, start + 1, end - 1);
    }

    // ================= UC10 Ignore Case & Spaces =================
    public static Boolean PalindromeChecker10(String str) {

        String normalized = str.replaceAll("\\s+", "").toLowerCase();

        int start = 0;
        int end = normalized.length() - 1;

        while (start < end) {

            if (normalized.charAt(start) != normalized.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    // ================= UC13 Performance Comparison =================
    public static void comparePerformance(String str) {

        System.out.println("\n===== UC13 Performance Comparison =====");

        long start, end;

        start = System.nanoTime();
        PalindromeChecker1(str);
        end = System.nanoTime();
        System.out.println("Two Pointer Method: " + (end - start) + " ns");

        start = System.nanoTime();
        PalindromeChecker2(str);
        end = System.nanoTime();
        System.out.println("Reverse String Method: " + (end - start) + " ns");

        start = System.nanoTime();
        PalindromeChecker4(str);
        end = System.nanoTime();
        System.out.println("Stack Method: " + (end - start) + " ns");

        start = System.nanoTime();
        PalindromeChecker6(str);
        end = System.nanoTime();
        System.out.println("Deque Method: " + (end - start) + " ns");

        start = System.nanoTime();
        PalindromeChecker9(str, 0, str.length() - 1);
        end = System.nanoTime();
        System.out.println("Recursion Method: " + (end - start) + " ns");
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        System.out.println("Welcome to the Palindrome Checker Management System");
        System.out.println("Version: 1.0");
        System.out.println("System initialized successfully");

        Scanner sc = new Scanner(System.in);

        System.out.println("Input text :");
        String str = sc.nextLine();

        System.out.println("UC1: " + PalindromeChecker1(str));
        System.out.println("UC2: " + PalindromeChecker2(str));
        System.out.println("UC3: " + PalindromeChecker3(str));
        System.out.println("UC4: " + PalindromeChecker4(str));
        System.out.println("UC5: " + PalindromeChecker5(str));
        System.out.println("UC6: " + PalindromeChecker6(str));
        System.out.println("UC8: " + PalindromeChecker8(str));
        System.out.println("UC9: " + PalindromeChecker9(str, 0, str.length() - 1));
        System.out.println("UC10: " + PalindromeChecker10(str));

        // UC11
        PalindromeChecker service = new PalindromeChecker();
        System.out.println("UC11: " + service.checkPalindrome(str));

        // UC12 Strategy
        System.out.println("\nChoose Strategy:");
        System.out.println("1. Stack Strategy");
        System.out.println("2. Deque Strategy");

        int choice = sc.nextInt();

        PalindromeStrategy strategy;

        if (choice == 1) {
            strategy = new StackStrategy();
        } else {
            strategy = new DequeStrategy();
        }

        System.out.println("UC12 Strategy Result: " + strategy.isPalindrome(str));

        // UC13 Performance
        comparePerformance(str);

        sc.close();
    }
}