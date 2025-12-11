public class PedidoPouso {
    private String numeroVoo;
    private String companhiaAerea;
    private String tipoAeronave;
    private boolean emergencia;


    public void preencher (String numeroVoo, String companhiaAerea, String tipoAeronave, boolean emergencia) {
        this.numeroVoo = numeroVoo;
        this.companhiaAerea = companhiaAerea;
        this.tipoAeronave = tipoAeronave;
        this.emergencia = emergencia;
    }

    public String getNumeroVoo() {
        return numeroVoo;
    }

    public void setNumeroVoo(String numeroVoo) {
        this.numeroVoo = numeroVoo;
    }

    public String getCompanhiaAerea() {
        return companhiaAerea;
    }

    public void setCompanhiaAerea(String companhiaAerea) {
        this.companhiaAerea = companhiaAerea;
    }

    public String getTipoAeronave() {
        return tipoAeronave;
    }

    public void setTipoAeronave(String tipoAeronave) {
        this.tipoAeronave = tipoAeronave;
    }

    public boolean isEmergencia() {
        return emergencia;
    }

    public void setEmergencia(boolean emergencia) {
        this.emergencia = emergencia;
    }
}
