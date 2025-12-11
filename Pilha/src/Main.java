//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Pilha pilha = new Pilha();
        Cliente c1 = new Cliente();
        c1.preencher(101,"João","89");

        boolean empty = pilha.isEmpty();
        System.out.println("A pilha esta: " + empty);

        pilha.push(c1);

        empty = pilha.isEmpty();
        System.out.println("A pilha esta: " + empty);

        Cliente cPop = pilha.pop();
        System.out.println("Cliente removido codigo: " + cPop.getCodigo());





    }
}