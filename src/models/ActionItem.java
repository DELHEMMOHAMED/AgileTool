package models;

import java.time.LocalDate;

public class ActionItem {

    private String quoi;
    private String qui;
    private LocalDate quand;

    public ActionItem(String quoi, String qui, LocalDate quand) {
        this.quoi = quoi;
        this.qui = qui;
        this.quand = quand;
    }

    public String getQuoi() {
        return quoi;
    }

    public void setQuoi(String quoi) {
        this.quoi = quoi;
    }

    public String getQui() {
        return qui;
    }

    public void setQui(String qui) {
        this.qui = qui;
    }

    public LocalDate getQuand() {
        return quand;
    }

    public void setQuand(LocalDate quand) {
        this.quand = quand;
    }
}

