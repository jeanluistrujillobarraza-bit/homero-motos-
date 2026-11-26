package com.moto.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import java.time.LocalDateTime;

@Document(collection = "payments")
public class Payment {
    @Id
    private String id;
    
    @Indexed
    private String financingPlanId;
    
    private LocalDateTime fechaPago;
    private Double valorPagado;
    private Integer numeroCuota;
    private String metodoPago; // EFECTIVO, TRANSFERENCIA, TARJETA, OTRO
    private String tipoPago = "CUOTA"; // CUOTA, ABONO_MORA, CUOTA_INICIAL
    private String observaciones;
    private String registradoPor;

    // Constructors
    public Payment() {}

    public Payment(String financingPlanId, LocalDateTime fechaPago, Double valorPagado, Integer numeroCuota, 
                   String metodoPago, String observaciones, String registradoPor) {
        this(financingPlanId, fechaPago, valorPagado, numeroCuota, metodoPago, observaciones, registradoPor, "CUOTA");
    }

    public Payment(String financingPlanId, LocalDateTime fechaPago, Double valorPagado, Integer numeroCuota, 
                   String metodoPago, String observaciones, String registradoPor, String tipoPago) {
        this.financingPlanId = financingPlanId;
        this.fechaPago = fechaPago;
        this.valorPagado = valorPagado;
        this.numeroCuota = numeroCuota;
        this.metodoPago = metodoPago;
        this.observaciones = observaciones;
        this.registradoPor = registradoPor;
        this.tipoPago = (tipoPago != null && !tipoPago.trim().isEmpty()) ? tipoPago : "CUOTA";
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFinancingPlanId() { return financingPlanId; }
    public void setFinancingPlanId(String financingPlanId) { this.financingPlanId = financingPlanId; }

    public LocalDateTime getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDateTime fechaPago) { this.fechaPago = fechaPago; }

    public String getFechaPagoFormatted() {
        if (fechaPago == null) return "-";
        return fechaPago.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss a", java.util.Locale.US));
    }

    public Double getValorPagado() { return valorPagado; }
    public void setValorPagado(Double valorPagado) { this.valorPagado = valorPagado; }

    public Integer getNumeroCuota() { return numeroCuota; }
    public void setNumeroCuota(Integer numeroCuota) { this.numeroCuota = numeroCuota; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public String getTipoPago() { 
        return (tipoPago != null && !tipoPago.trim().isEmpty()) ? tipoPago : "CUOTA"; 
    }
    public void setTipoPago(String tipoPago) { 
        this.tipoPago = tipoPago; 
    }

    public boolean isAbonoMora() {
        return "ABONO_MORA".equalsIgnoreCase(this.tipoPago);
    }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getRegistradoPor() { return registradoPor; }
    public void setRegistradoPor(String registradoPor) { this.registradoPor = registradoPor; }

    private String tenantId;

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }
}
