package model;

import java.time.LocalDate;

/**
 * CupRecord - Veritabanı kayıt nesnesi
 * Her kayıt: fincan sayısı ve tarih içerir
 */
public class CupRecord {

    private int id;
    private int cupsCount;
    private LocalDate date;

    /**
     * Constructor (veritabanından okurken kullanılır)
     */
    public CupRecord(int id, int cupsCount, LocalDate date) {
        this.id = id;
        this.cupsCount = cupsCount;
        this.date = date;
    }

    /**
     * Constructor (yeni kayıt oluştururken)
     */
    public CupRecord(int cupsCount, LocalDate date) {
        this.cupsCount = cupsCount;
        this.date = date;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCupsCount() {
        return cupsCount;
    }

    public void setCupsCount(int cupsCount) {
        this.cupsCount = cupsCount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "CupRecord{" +
                "id=" + id +
                ", cupsCount=" + cupsCount +
                ", date=" + date +
                '}';
    }
}