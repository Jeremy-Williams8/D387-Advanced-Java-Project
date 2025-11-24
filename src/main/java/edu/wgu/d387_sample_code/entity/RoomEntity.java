package edu.wgu.d387_sample_code.entity;

import com.sun.istack.NotNull;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;


@Entity
@Table(name = "Room")
public class RoomEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotNull
    private Integer roomNumber;

    @NotNull
    private String price;

    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
    private List<ReservationEntity> reservationEntityList;

    @Transient
    private String priceUSD;

    @Transient
    private String priceCAD;

    @Transient
    private String priceEUR;

    public RoomEntity() {
    }

    public RoomEntity(Integer roomNumber, String price) {
        this.roomNumber = roomNumber;
        this.price = price;
        calculateCurrencyPrices();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
        calculateCurrencyPrices();
    }

    public List<ReservationEntity> getReservationEntityList() {
        return reservationEntityList;
    }

    public void setReservationEntityList(List<ReservationEntity> reservationEntityList) {
        this.reservationEntityList = reservationEntityList;
    }

    public void addReservationEntity(ReservationEntity reservationEntity) {
        if (null == reservationEntityList)
            reservationEntityList = new ArrayList<>();

        reservationEntityList.add(reservationEntity);
    }

    private void calculateCurrencyPrices() {
        if (price != null && !price.isEmpty()) {
            try {
                String cleanPrice = price.replaceAll("[^\\d.]", "");
                double basePrice = Double.parseDouble(cleanPrice);

                this.priceUSD = String.format("$%.2f", basePrice);
                this.priceCAD = String.format("C$%.2f", basePrice * 1.35);
                this.priceEUR = String.format("€%.2f", basePrice * 0.85);
            } catch (NumberFormatException e) {
                this.priceUSD = price;
                this.priceCAD = price;
                this.priceEUR = price;
            }
        }
    }

    public String getPriceUSD() {
        if (priceUSD == null) {
            calculateCurrencyPrices();
        }
        return priceUSD;
    }

    public String getPriceCAD() {
        if (priceCAD == null) {
            calculateCurrencyPrices();
        }
        return priceCAD;
    }

    public String getPriceEUR() {
        if (priceEUR == null) {
            calculateCurrencyPrices();
        }
        return priceEUR;
    }
}