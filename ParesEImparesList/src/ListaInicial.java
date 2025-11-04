public class ListaInicial {
    private Node head;

    public void addI (int data){
        Node newNode = new Node(data);
        if (head == null){
            head = newNode;
            return;
        }
        Node current = head;

        while (current.next != null){
            current = current.next;
        }

        current.next = newNode;
    }

    public boolean contains (int data){
        Node current = head;
        while (current != null){
            if (current.data == data){
                return true;
            } else {
                current = current.next;
            }
        }
        return false;
    }

    public void removeI (int data){
        if (head == null) return;
        if (head.data == data){
            head= head.next;
        }
        Node current = head;
        while (current.next != null && current.data != data){
            current = current.next;
        }
        current.next = current.next.next;
    } 

    public void printListI (){
        if (head == null){
            System.out.println("Lista vacia");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;        
        }
        System.out.println("null");
    }

    public static void evaluacion(ListaInicial original) {
        ListaInicial pares = new ListaInicial();
        ListaInicial impares = new ListaInicial();

        Node current = original.head;

        while (current != null) {
            if (current.data % 2 == 0) {
                pares.addI(current.data);
            } else {
                impares.addI(current.data);
            }
            current = current.next;
        }

        System.out.println("Lista original:");
        original.printListI();

        System.out.println("\nLista de pares:");
        pares.printListI();

        System.out.println("\nLista de impares:");
        impares.printListI();
    }
}
