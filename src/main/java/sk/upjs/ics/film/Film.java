package sk.upjs.ics.film;

import lombok.Data;

import java.time.LocalTime;

@Data
public class Film {
    private long id;
    private String nazov;
    private int rokVydania;
    private LocalTime dlzkaFilmu; //???
    private long zanerId;
    private long krajinaPovoduId;
}
