public class DoublyLinkedList {
    private DDL_Node head;
    private DDL_Node tail;
    
    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public boolean isEmpty() {
        // head es null
        return this.head == null;
    }

    // Insertar un nodo al final
    public void insertAtEnd(int data) {
        DDL_Node newNode = new DDL_Node(data);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void display() {
        if (isEmpty()) {
            System.out.print("lista esta vacia");
        }

        DDL_Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" <--> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    public void reverse() {
        if (isEmpty() || head == tail) {
            return;
        }

        DDL_Node current = head;
        DDL_Node temp = null;

        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }

        temp = head;
        head = tail;
        tail = temp;
    }

    public boolean deleteByValue(int data) {
        if (isEmpty()) {
            return false;
        }

        DDL_Node current = head;
        while (current != null && current.data != data) {
            current = current.next;
        }

        if (current == null) {
            return false; // no se encontró el valor
        }

        // Caso 1: eliminar head
        if (current == head) {
            head = current.next;
            if (head != null) {
                head.prev = null;
            } else {
                tail = null; // la lista quedó vacía
            }
        }
        // Caso 2: eliminar tail
        else if (current == tail) {
            tail = tail.prev;
            tail.next = null;
        }
        // Caso 3: eliminar nodo intermedio
        else {
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }

        return true;
    }

    public DDL_Node getHead() {
        return head;
    }

    public DDL_Node getTail() {
        return tail;
    }


}

