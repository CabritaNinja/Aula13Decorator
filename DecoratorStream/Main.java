public class Main {
    public static void main(String[] args) {
        // Cenário 1: Cliente quer apenas a assinatura base
        Assinatura cliente1 = new AssinaturaBase();
        imprimirResumo("Cliente 1 (Apenas Base)", cliente1);

        // Cenário 2: Cliente quer a base + Vários Dispositivos + Frete Grátis
        Assinatura cliente2 = new PacoteFreteGratis(
                                new PacoteVariosDispositivos(
                                    new AssinaturaBase()));
        imprimirResumo("Cliente 2 (Base + MultiTelas + Frete)", cliente2);

        // Cenário 3: Cliente VIP (Pega quase tudo)
        Assinatura cliente3 = new PacoteCartaoPlatinum(
                                new PacoteCashBack(
                                    new PacoteCaixaSurpresa(
                                        new AssinaturaBase())));
        imprimirResumo("Cliente 3 (Base + Caixa + CashBack + Platinum)", cliente3);
    }

    private static void imprimirResumo(String titulo, Assinatura assinatura) {
        System.out.println("=== " + titulo + " ===");
        System.out.println("Itens: " + assinatura.getDescricao());
        System.out.printf("Total mensal: R$ %.2f\n\n", assinatura.getPreco());
    }
}