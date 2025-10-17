public class DoubleLinkedList {
    Nodo head;
    public void add (int data){
        Nodo newNodo= new Nodo(data);
        if (head==null) {
            head = newNodo;
               return;
        }
         
        
        Nodo current=head;
        while (current.next!=null) {//hasta que el siguiente tenga ligado algo  ya que si es nukll no se va a seguir 
            current=current.next;
        }
        current.next=newNodo;//guarda el nuevo nodo
        newNodo.previo=current;//en el nuevo noda guarda la referencia del anterior
    }

    public void remove(int data){
        if(head==null) return;//si la lista esta vacia aqui termina

        if (head.data==data) {
            head=head.next;//es como si estuviaeras eliminando la cabecera
            if (head != null) head.previo = null; 
        return;
        }
        Nodo current=head;
        while (current.next!=null && current.next.data!=data) {
            current=current.next;
        }
        if (current.next!=null) {
            Nodo nodoBorar = current.next;
            current.next=nodoBorar.next;
            if (nodoBorar.next != null) {
            nodoBorar.next.previo = current;
        }
            
        }
    }
        

    //imprimir
    public void printForward(){
        //esto no es muy necesario (El is)
        if(head==null){
            System.out.println("La lista esta vacia");
            return;
        }

        Nodo current= head;
        while (current!=null) {
            System.out.println(current.data);
            current=current.next;
        }
        System.out.println("null");
    }
    public void printBacward(){
        if(head==null){
            System.out.println("La lista esta vacia");
            return;
        }
        Nodo current= head;
        while (current.next!=null) {
            current=current.next;//esto nos va a llevar a la ultima posicion 
        }
        while (current!=null) {
            System.out.println(current.data);
            current=current.previo;
            
        }
        
    }
}
