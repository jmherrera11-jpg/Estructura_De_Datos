package model;

public class StackList {
	private StackNode cima;

	private StackNode top;

	public StackList() {
		top = null;
	}

	/*
	 * STACK OPERATIONS (LIFO) OPERATIONS THAT INSERT ELEMENTS INTO THE STACK
	 */
	public void pushStack(Object element) {
		StackNode newNode = new StackNode(element);
		newNode.setNext(top);
		top = newNode;
	}

	public boolean isEmpty() {
		return top == null;
	}

	public Object popStack() throws Exception {
		if (isEmpty()) {
			throw new Exception("Empty stack, cannot pop");
		}
		Object aux = top.getElement();
		top = top.getNext();
		return aux;
	}

    // Object type returns the element 
	public Object peekStack() throws Exception {
		if (isEmpty()) {
			throw new Exception("Empty stack, cannot read top");
		}
		return top.getElement();
	}

    // Node type returns the node that is at the top 
	public StackNode peekStackNode() {
		StackNode aux = top;
		if (!isEmpty()) {
			aux = top;
		}
		return aux;
	}
}
