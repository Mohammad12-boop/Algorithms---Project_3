package linkedList;

public class LinkedList<T extends Comparable<T>> {
	
	private Node<T> head;
	
	
	public LinkedList() {
		
		this.head=null;
	}
	
	public Node<T> getHead() {
		return head;
	}

	public void setHead(Node<T> head) {
		this.head = head;
	}

	public void insert(T data) {
		
		Node<T> newNode=new Node<>(data);
		
		if (find(data)==null) {
		
			if (head==null) {  // case 0
				
				head=newNode;
			}else {
				
				Node<T> prev=null;
				Node<T>  curr=head;
				for( ; curr!=null && curr.getData().compareTo(data)<0 ;
						prev=curr, curr=curr.getNext());
				
				if (prev==null) {  // case 1 : insert first
					
					newNode.setNext(head);
					head=newNode;
				}else if (curr==null) {  // case 3 : insert last
					
					prev.setNext(newNode);
				}else {  // case 2 : insert between
					
					newNode.setNext(curr);
					prev.setNext(newNode);  
				}
			}
		}
	}
	
	public void traverse() {
		
		Node<T> curr=head;
//		System.out.print("Head --> ");
		while(curr!=null) {
			
			System.out.print(" --> "+curr.getData());
			curr=curr.getNext();
		}
		System.out.print(" \n");
	}
	
	public String toString() {
		
		String s="";
		Node<T> curr=head;
//		System.out.print("Head --> ");
		while(curr!=null) {
			
			s+=" --> "+curr.getData();
			curr=curr.getNext();
		}
		s+=" \n";
		
		return s;
	}	
	
	
	public Node<T> find(T data) {
		
		if (head!=null) {
			
			Node<T> curr=head;
			while(curr!=null && curr.getData().compareTo(data)<=0) {
				
				if (curr.getData().compareTo(data)==0) {
					
					return curr;
				}
				curr=curr.getNext();
			}
		}
		return null;
	}
	
	public int length() {
		
		int count = 0;
		Node<T> curr = head;
		while (curr != null) {
			count++;
			curr = curr.getNext();
		}
		return count;
	}
	
	public Node<T> delete(T data){
		
		if (head!=null) {
			
			Node<T> prev=null;
			Node<T>curr=head;
			for ( ; curr!=null && curr.getData().compareTo(data)<0 ;
					prev=curr, curr=curr.getNext());
			
			if (curr!=null && curr.getData().compareTo(data)==0) {
				
				if (prev==null) {  // case 1 : delete first item
					
					head=curr.getNext();
				}else if(curr.getNext()==null) { // case 3 : delete last item
					
					prev.setNext(null);
				}else { // case 2 : delete between
					
					prev.setNext(curr.getNext());
				}
				return curr;
			}
		}
		return null;
	}
	
	public void reverseI() {
		
		Node <T> curr=head;
		Node<T> prev=null;
		Node<T> nextNode=curr.getNext();
		while (nextNode!=null ) { //Or curr!=null
			
			nextNode=curr.getNext();
			curr.setNext(prev);
			prev=curr;
			curr=nextNode;
		}
		head=prev;
	}

	public void reverseR() {
		
		head=reverseR(head);
	}
	
	private Node<T> reverseR(Node<T> nextNode) {
		
		if (nextNode ==null || nextNode.getNext()==null) {
			
			return nextNode;
		}
		
		Node<T> reversedList=reverseR(nextNode.getNext());
		nextNode.getNext().setNext(nextNode);
		nextNode.setNext(null);
		return reversedList;
		
	}
}
