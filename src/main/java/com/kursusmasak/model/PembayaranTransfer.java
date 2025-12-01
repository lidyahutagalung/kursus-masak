package com.kursusmasak.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorValue("TRANSFER")
public class PembayaranTransfer extends Pembayaran {
    private Double jumlahTunai;

    public Double getJumlahTunai() {
        return jumlahTunai;
    }

    public void setJumlahTunai(Double jumlahTunai) {
        this.jumlahTunai = jumlahTunai;
    }
}
