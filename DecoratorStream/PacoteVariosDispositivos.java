public class PacoteVariosDispositivos extends AssinaturaDecorator {
    public PacoteVariosDispositivos(Assinatura assinatura) {
        super(assinatura);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " + [Pacote 1: Vários dispositivos]";
    }

    @Override
    public double getPreco() {
        return super.getPreco() + 19.99;
    }
}