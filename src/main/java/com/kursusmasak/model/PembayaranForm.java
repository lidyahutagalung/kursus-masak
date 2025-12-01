package com.kursusmasak.model;

/**
 * DTO sederhana untuk binding form Pembayaran.
 */
public class PembayaranForm {
    private Long id;
    private String idPembayaran;
    private Double jumlah;
    private String tipe; // CASH atau TRANSFER
    private String noRekening;
    private Double jumlahTunai;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdPembayaran() {
        return idPembayaran;
    }

    public void setIdPembayaran(String idPembayaran) {
        this.idPembayaran = idPembayaran;
    }

    public Double getJumlah() {
        return jumlah;
    }

    public void setJumlah(Double jumlah) {
        this.jumlah = jumlah;
    }

    public String getTipe() {
        return tipe;
    }

    public void setTipe(String tipe) {
        this.tipe = tipe;
    }

    public String getNoRekening() {
        return noRekening;
    }

    public void setNoRekening(String noRekening) {
        this.noRekening = noRekening;
    }

    public Double getJumlahTunai() {
        return jumlahTunai;
    }

    public void setJumlahTunai(Double jumlahTunai) {
        this.jumlahTunai = jumlahTunai;
    }

    public static PembayaranForm fromEntity(Pembayaran pembayaran) {
        PembayaranForm form = new PembayaranForm();
        form.setId(pembayaran.getId());
        form.setIdPembayaran(pembayaran.getIdPembayaran());
        form.setJumlah(pembayaran.getJumlah());
        form.setTipe(pembayaran.getTipePembayaranLabel());
        if (pembayaran instanceof PembayaranCash cash) {
            form.setNoRekening(cash.getNoRekening());
        } else if (pembayaran instanceof PembayaranTransfer transfer) {
            form.setJumlahTunai(transfer.getJumlahTunai());
        }
        return form;
    }

    public Pembayaran toEntity() {
        String tipeNormalized = tipe != null ? tipe.toUpperCase() : "";
        Pembayaran pembayaran;
        if ("TRANSFER".equals(tipeNormalized)) {
            PembayaranTransfer transfer = new PembayaranTransfer();
            transfer.setJumlahTunai(jumlahTunai);
            pembayaran = transfer;
        } else {
            PembayaranCash cash = new PembayaranCash();
            cash.setNoRekening(noRekening);
            pembayaran = cash;
        }
        pembayaran.setId(id);
        pembayaran.setIdPembayaran(idPembayaran);
        pembayaran.setJumlah(jumlah);
        return pembayaran;
    }

    public void applyToEntity(Pembayaran target) {
        target.setIdPembayaran(idPembayaran);
        target.setJumlah(jumlah);
        if (target instanceof PembayaranCash cash) {
            cash.setNoRekening(noRekening);
        } else if (target instanceof PembayaranTransfer transfer) {
            transfer.setJumlahTunai(jumlahTunai);
        }
    }
}
