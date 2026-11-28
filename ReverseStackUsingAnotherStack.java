
static Stack reverseStack(Stack s) {

    Stack temp = new Stack();

    while (!s.isEmpty()) {
        temp.push(s.pop());
    }

    return temp;
}
