package com.kursusmasak.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "pembayaran")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipe_pembayaran")
public abstract class Pembayaran {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String idPembayaran;
    
    private Double jumlah;

    // Getter/setter eksplisit agar tidak bergantung pada Lombok saat binding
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

    @Transient
    public String getTipePembayaranLabel() {
        if (this instanceof PembayaranCash) {
            return "CASH";
        }
        if (this instanceof PembayaranTransfer) {
            return "TRANSFER";
        }
        return "UNKNOWN";
    }

    @Transient
    public String getNoRekeningValue() {
        if (this instanceof PembayaranCash cash) {
            return cash.getNoRekening();
        }
        return null;
    }

    @Transient
    public Double getJumlahTunaiValue() {
        if (this instanceof PembayaranTransfer transfer) {
            return transfer.getJumlahTunai();
        }
        return null;
    }
}
