public class PacoteCaixaSurpresa extends AssinaturaDecorator {
    public PacoteCaixaSurpresa(Assinatura assinatura) {
        super(assinatura);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " + [Pacote 3: Caixa surpresa com produtos]";
    }

    @Override
    public double getPreco() {
        return super.getPreco() + 29.99;
    }
}