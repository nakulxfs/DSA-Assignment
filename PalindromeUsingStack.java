
static boolean isPalindrome(String str) {

    Stack s = new Stack();

    for (int i = 0; i < str.length(); i++) {
        s.push(str.charAt(i));
    }

    String reverse = "";

    while (!s.isEmpty()) {
        reverse = reverse + (char)s.pop();
    }

    return str.equals(reverse);
}
