// Fábrica que cria apenas Relatórios Diários
class FabricaRelatorioDiario extends RelatorioFactory {
    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}

// Fábrica que cria apenas Relatórios Semanais
class FabricaRelatorioSemanal extends RelatorioFactory {
    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioSemanal();
    }
}