package Low;

//Implement double-ended (deque) queue that stores string

class Deque {
	
	private int size;
	private Node head,tail;
	
	public Deque() {
		this.size = 0;
		this.head = null;
		this.tail = null;
	}
	
	static class Node {
		String val;
		Node pre;
		Node post;
		
		public Node(String val) {
			this.val = val;
		}
		public Node() {}	
	}

	public boolean isEmpty() {
		return size==0;
	}
	
	public int getSize() {
		return size;
	}
	
	public void insertFront(String val) {
		Node newNode = new Node(val);
		if(isEmpty()) {
			head = newNode;
			tail = newNode;
		}
		else {
			newNode.post = head;
			head.pre = newNode;
			head = newNode;
		}
		size++;
	}
	
	public void insertLast(String val) {
		Node newNode = new Node(val);
		if(isEmpty()) {
			head = newNode;
			tail = newNode;
		}
		else {
			newNode.pre = tail;
			tail.post = newNode;
			tail = newNode;
		}
		size++;
	}
	
	public String removeFront() {
		if(isEmpty()) {
			return "DEQUE_BLANK";
		}
		else {
			Node temp = head;
			if(head == tail) {
				head = null;
				tail = null;
			}
			else {
				head = head.post;
				head.pre = null;
			}
			size--;
			return temp.val;
		}
	}
	
	public String removeLast() {
		if(isEmpty()) {
			return "DEQUE_BLANK";
		}
		else {
			Node temp = tail;
			if(head == tail) {
				head = null;
				tail = null;
			}
			else {
				tail = tail.pre;
				tail.post = null;
			}
			size--;
			return temp.val;
		}
	}
	
	public String peekFront() {
		if(isEmpty()) {
			return "DEQUE_BLANK";
		}
		else return head.val;
	}
	
	public String peekLast() {
		if(isEmpty()) {
			return "DEQUE_BLANK";
		}
		else return tail.val;
	}
	

	public static void main(String args[]) {
		Deque deque = new Deque();
		deque.insertFront("30");
		deque.insertFront("20");
		deque.insertFront("10");
		System.out.println(deque.getSize());
		System.out.println(deque.peekFront());
		System.out.println(deque.peekLast());
		System.out.println(deque.removeFront());
		System.out.println(deque.removeLast());
		System.out.println(deque.removeFront());
		System.out.println(deque.removeLast());
	}

}