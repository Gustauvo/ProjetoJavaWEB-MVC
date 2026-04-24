package com.abctreinamentos;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

/**
 * Pagamento refatorado para ID único (Surrogate Key)
 */
@Entity
@Table(name = "PAGAMENTO")
public class Pagamento implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PAGAMENTO")
	private Long id;

	@Column(name = "CPF", nullable = false, precision = 22, scale = 0)
	private long cpf;

	@Column(name = "CDCURSO", nullable = false, precision = 22, scale = 0)
	private long cdcurso;

	@Column(name = "DATAINSCRICAO", nullable = false, length = 10)
	private String datainscricao;

	public Pagamento() {
	}

	public Pagamento(long cpf, long cdcurso, String datainscricao) {
		this.cpf = cpf;
		this.cdcurso = cdcurso;
		this.datainscricao = datainscricao;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public long getCpf() {
		return cpf;
	}

	public void setCpf(long cpf) {
		this.cpf = cpf;
	}

	public long getCdcurso() {
		return cdcurso;
	}

	public void setCdcurso(long cdcurso) {
		this.cdcurso = cdcurso;
	}

	public String getDatainscricao() {
		return datainscricao;
	}

	public void setDatainscricao(String datainscricao) {
		this.datainscricao = datainscricao;
	}

	@Override
	public String toString() {
		return "Pagamento [ID=" + id + ", CPF=" + cpf + ", CDCURSO=" + cdcurso + ", DATA=" + datainscricao + "]";
	}
}