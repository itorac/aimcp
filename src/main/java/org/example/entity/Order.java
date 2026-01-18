package org.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "t_order")
public class Order implements Serializable {

    @Id
    private Long id;

    @Column
    private String name;

    @Column
    private String type;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "gmt_create")
    private Date gmtCreate;

}
