
static int findMiddle(Stack s) {

    if (s.isEmpty()) {
        System.out.println("Stack is Empty");
        return -1;
    }

    Node slow = s.top;
    Node fast = s.top;

    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    return slow.data;
}
