public class SistemaLogistica {
    public static void main(String[] args) {
        System.out.println(">>> INICIANDO SISTEMA DE RELATÓRIOS LOGÍSTICOS <<<\n");

        // Cenário 1: O gestor pediu um relatório diário
        // Instanciamos a fábrica específica, mas tratamos como a classe abstrata
        RelatorioFactory fabrica1 = new FabricaRelatorioDiario();
        fabrica1.processarRelatorio();

        // Cenário 2: O gestor pediu um relatório semanal
        RelatorioFactory fabrica2 = new FabricaRelatorioSemanal();
        fabrica2.processarRelatorio();
    }
}