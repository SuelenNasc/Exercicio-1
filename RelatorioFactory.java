public abstract class RelatorioFactory {
    
    // O Factory Method que as subclasses DEVEM implementar
    protected abstract Relatorio criarRelatorio();

    // Método principal que usa o factory method.
    // Note que ele não sabe qual relatório específico está usando.
    public void processarRelatorio() {
        Relatorio relatorio = criarRelatorio();
        relatorio.gerarCabecalho();
        relatorio.coletarDados();
        relatorio.formatar();
        System.out.println("Relatório finalizado.\n");
    }
}