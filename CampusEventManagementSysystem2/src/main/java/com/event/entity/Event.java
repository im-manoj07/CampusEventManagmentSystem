package com.event.entity;


import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "Event")
@Data
@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
public class Event {

    @Id
    @SequenceGenerator(name = "gen1",sequenceName = "event_seq" ,initialValue = 1 ,allocationSize = 1)
    @GeneratedValue(generator = "gen1",strategy =  GenerationType.SEQUENCE)
    private Long eventId;
    @NonNull
    @Column(length=50)
    private String eventName;
    @NonNull
    @Column(length=500)
    private String description;
    @NonNull
    private LocalDate eventDate;
    @NonNull
    @Column(length=50)
    private String location;
    @NonNull
    @Column(length=50)
    private String organizer;

     
}
