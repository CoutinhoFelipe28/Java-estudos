package fundamentos.produtos;

public class Main {
    static void main(String[]args) {
        Produtos produto1 = new Produtos("Notebook", 3500);
        Produtos produto2 = new Produtos("Mouse", 120);
        System.out.println("O " + produto1.getNome() + " custa R$" + produto1.getPreco());
        System.out.println("O " + produto2.getNome()+ " custa R$" + produto2.getPreco());

        produto1.setNome("Notebook Lenovo");
        produto1.setPreco(4000);
        produto2.setNome("Mouse Razer");
        produto2.setPreco(150);

        System.out.println("Preços atualizados do " + produto1.getNome()
                + " por apenas R$" + produto1.getPreco());
        System.out.println("Preços atualizados do " + produto2.getNome()
                + " por apenas R$" + produto2.getPreco());
    }
}
