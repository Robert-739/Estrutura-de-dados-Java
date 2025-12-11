//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ListaEncadeada lista = new ListaEncadeada();

        System.out.println("Lista está vazia: "+lista.isEmpty());

        lista.addFirst(1,"Robert");
        lista.addFirst(2,"Rober");
        lista.addFirst(3,"Robt");
        lista.addFirst(4,"Rert");
        lista.addFirst(5,"Rrt");

        lista.removeFirst();

        lista.remove(3);

        System.out.println("Lista está vazia: "+lista.isEmpty());

        System.out.println(lista);
        
    }
}