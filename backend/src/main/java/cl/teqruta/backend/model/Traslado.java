package cl.teqruta.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Entidad JPA: cada objeto es una fila de la tabla "traslados".
 * El id NO se autogenera: lo asigna la app (el id de Room) y el servidor lo respeta.
 */
@Entity
@Table(name = "traslados")
public class Traslado {

    @Id
    private Long id;

    @NotNull(message = "El vehiculoId es obligatorio")
    private Integer vehiculoId;

    @NotBlank(message = "El destino es obligatorio")
    private String destino;

    @NotNull(message = "El kmInicio es obligatorio")
    private Double kmInicio;

    private Double kmFin;
    private Double latitudInicio;
    private Double longitudInicio;
    private String timestampInicio;
    private String timestampFin;

    @Column(length = 500)
    private String observaciones;

    // Suma de los peajes del viaje (la app envía el total ya calculado)
    private Double totalPeajes;

    public Traslado() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(Integer vehiculoId) { this.vehiculoId = vehiculoId; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public Double getKmInicio() { return kmInicio; }
    public void setKmInicio(Double kmInicio) { this.kmInicio = kmInicio; }

    public Double getKmFin() { return kmFin; }
    public void setKmFin(Double kmFin) { this.kmFin = kmFin; }

    public Double getLatitudInicio() { return latitudInicio; }
    public void setLatitudInicio(Double latitudInicio) { this.latitudInicio = latitudInicio; }

    public Double getLongitudInicio() { return longitudInicio; }
    public void setLongitudInicio(Double longitudInicio) { this.longitudInicio = longitudInicio; }

    public String getTimestampInicio() { return timestampInicio; }
    public void setTimestampInicio(String timestampInicio) { this.timestampInicio = timestampInicio; }

    public String getTimestampFin() { return timestampFin; }
    public void setTimestampFin(String timestampFin) { this.timestampFin = timestampFin; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public Double getTotalPeajes() { return totalPeajes; }
    public void setTotalPeajes(Double totalPeajes) { this.totalPeajes = totalPeajes; }
}
