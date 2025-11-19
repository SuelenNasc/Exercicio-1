// Implementação do Relatório Diário
class RelatorioDiario implements Relatorio {
    @Override
    public void gerarCabecalho() {
        System.out.println("--- RELATÓRIO DIÁRIO ---");
    }

    @Override
    public void coletarDados() {
        System.out.println("Coletando dados das últimas 24 horas de operação logística...");
    }

    @Override
    public void formatar() {
        System.out.println("Formatando dados em tabela simplificada.");
    }
}

// Implementação do Relatório Semanal
class RelatorioSemanal implements Relatorio {
    @Override
    public void gerarCabecalho() {
        System.out.println("--- RELATÓRIO SEMANAL ---");
    }

    @Override
    public void coletarDados() {
        System.out.println("Consolidando dados dos últimos 7 dias e calculando KPIs...");
    }

    @Override
    public void formatar() {
        System.out.println("Formatando dados com gráficos de tendência.");
    }
}