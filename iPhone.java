public class iPhone implements AparelhoTelefonico, ReprodutorMusical, NavegadorInternet {
  private String modelo;
  private int ano;

  public iPhone(String modelo, int ano) {
    this.modelo = modelo;
    this.ano = ano;
  }

  // Métodos ReprodutorMusical
  @Override
  public void tocarMusica() {
    System.out.println("Tocando música no iPhone");
  }

  @Override
  public void pausarMusica() {
    System.out.println("Música pausada no iPhone");
  }

  @Override
  public void selecionarMusica(String musica) {
    System.out.println("Selecionando música: " + musica);
  }

  // Métodos AparelhoTelefonico
  @Override
  public void ligar(String numero) {
    System.out.println("Ligando para " + numero);
  }

  @Override
  public void atender() {
    System.out.println("Atendendo a chamada");
  }

  @Override
  public void iniciarCorreioVoz() {
    System.out.println("Iniciando correio de voz");
  }

  // Métodos NavegadorInternet
  @Override
  public void exibirPagina(String url) {
    System.out.println("Exibindo página: " + url);
  }

  @Override
  public void adicionarNovaAba() {
    System.out.println("Adicionando nova aba no navegador");
  }

  @Override
  public void atualizarPagina() {
    System.out.println("Atualizando página atual");
  }
}