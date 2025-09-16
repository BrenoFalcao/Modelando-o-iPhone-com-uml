+----------------------------------+
|            ReprodutorMusical     |
+----------------------------------+
| + tocarMusica(): void            |
| + pausarMusica(): void           |
| + selecionarMusica(musica:String):void |
+----------------------------------+

+----------------------------------+
|          AparelhoTelefonico      |
+----------------------------------+
| + ligar(numero:String): void     |
| + atender(): void                |
| + iniciarCorreioVoz(): void      |
+----------------------------------+

+----------------------------------+
|         NavegadorInternet        |
+----------------------------------+
| + exibirPagina(url:String): void |
| + adicionarNovaAba(): void       |
| + atualizarPagina(): void        |
+----------------------------------+

            +-----------------------+
            |        iPhone         |
            +-----------------------+
            | - modelo: String      |
            | - ano: int            |
            +-----------------------+
            |                       |
            +-----------------------+
   implements ReprodutorMusical,
              AparelhoTelefonico,
              NavegadorInternet
