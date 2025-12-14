package com.example.Fool.Delivery.Spring.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Date;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    private String location;

    boolean isOpen;

    @CreationTimestamp
    Date createdAt;

    @Column(name="Menu_Items")
    @ManyToMany(mappedBy = "resturants",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<MenuItems> menuItemsList;

}
