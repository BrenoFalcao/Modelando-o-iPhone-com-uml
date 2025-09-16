public class Main {
  public static void main(String[] args) {
    iPhone iphone2007 = new iPhone("iPhone 2G", 2007);

    iphone2007.tocarMusica();
    iphone2007.selecionarMusica("Hey Jude");
    iphone2007.pausarMusica();

    iphone2007.ligar("1234-5678");
    iphone2007.atender();
    iphone2007.iniciarCorreioVoz();

    iphone2007.exibirPagina("www.apple.com");
    iphone2007.adicionarNovaAba();
    iphone2007.atualizarPagina();
  }
}
