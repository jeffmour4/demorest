package com.example.demorest.model;

import java.time.LocalDate;
import java.util.Objects;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tarefa {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idTarefa;
	private String nomeTarefa;
	private String dataTarefa;
	private String responsavelTarefa;
	
	
	public Long getId() {
		return idTarefa;
	}
	public void setId(Long id) {
		this.idTarefa = id;
	}
	public String getNomeTarefa() {
		return nomeTarefa;
	}
	public void setNomeTarefa(String nome) {
		this.nomeTarefa = nome;
	}
	public String getDataTarefa() {
		return dataTarefa;
	}
	public void setDataTarefa(String data) {
		this.dataTarefa = data;
	}
	public String getResponsavelTarefa() {
		return responsavelTarefa;
	}
	public void setResponsavelTarefa(String responsavel) {
		this.responsavelTarefa = responsavel;
	}
	@Override
	public String toString() {
		return "Tarefa [id=" + idTarefa + ", tarefa=" + nomeTarefa + ", data=" + dataTarefa + ", responsável=" + responsavelTarefa + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(dataTarefa, responsavelTarefa, idTarefa, nomeTarefa);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tarefa other = (Tarefa) obj;
		return Objects.equals(dataTarefa, other.dataTarefa) && Objects.equals(responsavelTarefa, other.responsavelTarefa) && Objects.equals(idTarefa, other.idTarefa)
				&& Objects.equals(nomeTarefa, other.nomeTarefa);
	}
}
