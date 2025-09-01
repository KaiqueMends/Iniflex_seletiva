package iniflexPraticoClasses;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Pessoa {
	private String nome;
	private LocalDate dataNascimento;
	
	// Iniciando a classe e inserindo os gets  
	public Pessoa(String nome, LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
		this.nome = nome;		
	}
	
	public LocalDate getDataNascimento() {
		return dataNascimento;
	}
	
	public String getNome() {
		return nome;
	}
	// Formatação da data de nascimento 
	public String dataNascimentoFormatada() {
		DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/y");
		return dataNascimento.format(formatador);
	}

	    @Override
	    public String toString() {
	        return "Pessoa{" +
	               "nome='" + nome + '\'' +
	               ", dataNascimento=" + dataNascimentoFormatada() +
	               '}';
	    }
	}
	
