public class DoublyLinkedListTest {

    public static void testListaVacia() {
        System.out.println("\n[TEST 1] Lista vacía");
        DoublyLinkedList list = new DoublyLinkedList();
        System.out.println("¿Lista vacía? " + list.isEmpty());
        assert list.isEmpty();
    }

    public static void testInsertarEnListaVacia() {
        System.out.println("\n[TEST 2] Insertar en lista vacía");
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtEnd(10);
        System.out.print("Contenido de la lista: ");
        list.display();
        assert !list.isEmpty();
    }

    public static void testListaUnSoloElemento() {
        System.out.println("\n[TEST 3] Lista con un solo elemento");
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtEnd(5);
        System.out.print("Contenido de la lista: ");
        list.display();
        assert !list.isEmpty();
    }

    public static void testEliminarHead() {
        System.out.println("\n[TEST 4] Eliminar head");
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        System.out.print("Antes de eliminar: ");
        list.display();
        list.deleteByValue(10);
        System.out.print("Después de eliminar head: ");
        list.display();
        assert list.getHead().data == 20;
    }

    public static void testEliminarTail() {
        System.out.println("\n[TEST 5] Eliminar tail");
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        System.out.print("Antes de eliminar: ");
        list.display();
        list.deleteByValue(20);
        System.out.print("Después de eliminar tail: ");
        list.display();
        assert list.getTail().data == 10;
    }

    public static void testEliminarElementoIntermedio() {
        System.out.println("\n[TEST 6] Eliminar elemento intermedio");
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        System.out.print("Antes de eliminar: ");
        list.display();
        list.deleteByValue(20);
        System.out.print("Después de eliminar 20: ");
        list.display();
        assert list.getHead().next.data == 30;
    }

    public static void testEliminarUnicoElemento() {
        System.out.println("\n[TEST 7] Eliminar único elemento");
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtEnd(10);
        System.out.print("Antes de eliminar: ");
        list.display();
        list.deleteByValue(10);
        System.out.println("Después de eliminar:");
        list.display();
        assert list.isEmpty();
    }

    public static void testInvertirListaVacia() {
        System.out.println("\n[TEST 8] Invertir lista vacía");
        DoublyLinkedList list = new DoublyLinkedList();
        list.reverse();
        System.out.println("Lista después de invertir:");
        list.display();
        assert list.isEmpty();
    }

    public static void testInvertirListaUnElemento() {
        System.out.println("\n[TEST 9] Invertir lista con un elemento");
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtEnd(10);
        System.out.print("Antes: ");
        list.display();
        list.reverse();
        System.out.print("Después: ");
        list.display();
        assert list.getHead().data == 10;
    }

    public static void testInvertirListaCompleta() {
        System.out.println("\n[TEST 10] Invertir lista completa");
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtEnd(1);
        list.insertAtEnd(2);
        list.insertAtEnd(3);
        System.out.print("Lista original: ");
        list.display();
        list.reverse();
        System.out.print("Lista invertida: ");
        list.display();
        assert list.getHead().data == 3;
    }

    public static void runAllTests() {
        System.out.println("=== INICIO DE PRUEBAS ===");
        testListaVacia();
        testInsertarEnListaVacia();
        testListaUnSoloElemento();
        testEliminarHead();
        testEliminarTail();
        testEliminarElementoIntermedio();
        testEliminarUnicoElemento();
        testInvertirListaVacia();
        testInvertirListaUnElemento();
        testInvertirListaCompleta();
        System.out.println("\n Todas las pruebas finalizaron correctamente");
    }
}
