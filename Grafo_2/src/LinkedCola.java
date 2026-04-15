
public class LinkedCola <E> implements InterfaceQueue<E> {

   private Node<E> first;
    private Node<E> last;
    @Override
    public void add(E item) {
   
         Node<E> nuevo=new Node<>(item);
       
       if(isEmpty()){
        last=nuevo;
        first=nuevo;    
       }else{
       last.setNext(nuevo);
       last=nuevo;
       }
    }

    @Override
    public E peek() {
       
        if(isEmpty()){
        return null;
        }else{
        
        return first.getInfo();}
    }

    @Override
    public E poll() {
       if(isEmpty()){
        return null;
        }else{
        
            E aux=first.getInfo();
            first=first.getNext();
            if(first==null){
            last=null;
            }
             return aux;
        }
    }

    @Override
    public boolean isEmpty() {
   
        return first==null && last==null;
    }
    
}
