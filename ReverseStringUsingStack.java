
static String reverseString(String str) {

    Stack s = new Stack();

    for (int i = 0; i < str.length(); i++) {
        s.push(str.charAt(i));
    }

    String result = "";

    while (!s.isEmpty()) {
        result = result + (char)s.pop();
    }

    return result;
}
