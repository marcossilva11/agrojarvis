package br.com.agrojarvis.domain.valueobject;

public class CondicaoClimatica {
    private Double temperaturaMedia;
    private Double chuvaMedia;

    public CondicaoClimatica(Double temperaturaMedia, Double chuvaMedia) {
        this.temperaturaMedia = temperaturaMedia;
        this.chuvaMedia = chuvaMedia;
    }

    public Double getTemperatudaMedia() {
        return temperaturaMedia;
    }

    public Double getChuvaMedia() {
        return chuvaMedia;
    }

    public boolean validarCondicoes(){
        return temperaturaMedia >=0 && chuvaMedia >=0;
    }

}
