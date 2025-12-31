package poo;

public class Main {
    public static void main(String[] args) {
        iPhone meuIphone = new iPhone();

        meuIphone.selecionarMusica("Shape of You");
        meuIphone.tocar();
        meuIphone.pausar();

        meuIphone.ligar("123456789");
        meuIphone.atender();
        meuIphone.iniciarCorreioVoz();

        meuIphone.exibirPagina("www.example.com");
        meuIphone.adicionarNovaAba();
        meuIphone.atualizarPagina();
    }
}
