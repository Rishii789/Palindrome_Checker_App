import java.util.*;

public class UseCase10PalindromeCheckerApp {

    // Node class for Linked List (UC8)
    static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Boolean PalindromeChecker(String str) {
        int j = str.length() - 1;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(j))
                return false;
            j--;
        }
        return true;
    }

    public static Boolean PalindromeChecker2(String str) {
        String reversedText = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversedText = reversedText + str.charAt(i);
        }
        return str.equals(reversedText);
    }

    public static Boolean PalindromeChecker3(String str1) {

        char[] str = str1.toCharArray();

        int start = 0;
        int end = str.length - 1;

        while (start < end) {
            if (str[start] != str[end]) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }

    public static Boolean PalindromeChecker4(String str) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    public static Boolean PalindromeChecker5(String str) {
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            queue.add(ch);
            stack.push(ch);
        }

        while (!queue.isEmpty()) {
            if (queue.remove() != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    public static Boolean PalindromeChecker6(String str) {
        Deque<Character> deque = new LinkedList<>();

        for (int i = 0; i < str.length(); i++) {
            deque.addLast(str.charAt(i));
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

    // UC8 Linked List Palindrome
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

    // UC9 Recursive Palindrome
    public static Boolean PalindromeChecker9(String str, int start, int end) {

        if (start >= end)
            return true;

        if (str.charAt(start) != str.charAt(end))
            return false;

        return PalindromeChecker9(str, start + 1, end - 1);
    }

    // UC10 Case-Insensitive & Space Ignored Palindrome
    public static Boolean PalindromeChecker10(String str) {

        // Normalize string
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

    public static void main(String[] args) {

        System.out.println("Welcome to the Palindrome Checker Management System");
        System.out.println("Version: 1.0");
        System.out.println("System initialized successfully");

        Scanner sc = new Scanner(System.in);

        System.out.println("Input text :");
        String str = sc.nextLine();

        System.out.println(PalindromeChecker(str));
        System.out.println(PalindromeChecker2(str));
        System.out.println(PalindromeChecker3(str));
        System.out.println(PalindromeChecker4(str));
        System.out.println(PalindromeChecker5(str));
        System.out.println(PalindromeChecker6(str));
        System.out.println(PalindromeChecker8(str));
        System.out.println(PalindromeChecker9(str, 0, str.length() - 1));
        System.out.println(PalindromeChecker10(str));

        sc.close();
    }
}