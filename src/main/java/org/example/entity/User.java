package org.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;

/**
 * @author 1yong
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_user")
public class User implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1588582162239748784L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column
	private String name;

	@Column
	private String password;

	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "role_id") // 外键
	private Role role;


	public User(String name, String password, Role role) {
		this.name = name;
		this.password = password;
		this.role = role;
	}
}
