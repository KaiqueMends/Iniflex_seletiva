package iniflexPraticoClasses;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Locale;
import java.text.NumberFormat;

public class Funcionario extends Pessoa {
	
	// Definindo variaveis de funcionario
	public BigDecimal salario;
	public String funcao;
	// Iniciando a classe e inserindo os gets 
	public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
		super(nome, dataNascimento);
		this.salario = salario;
		this.funcao = funcao;		
	}
	
	public BigDecimal getSalario() {
		return salario;
	}
	
	public String getFuncao() {
		return funcao;
	}
	// Adcionando o SetSalario para alterar o valor futuramente	
	public void setSalario(BigDecimal aSalario) {
		this.salario = aSalario;
	}
	// Funcao para retornar o salario formatado
	public String salarioFormatado() {
		//return salario.setScale(2); Retorna um BigDecimal e pode arredondar em alguns casos
		@SuppressWarnings("deprecation")
		// Utilizei um formatador para facilitar a manipulação dos dados (Já que retorna uma String) e não arredondar os valores
		NumberFormat nFormatador = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
		nFormatador.setMaximumFractionDigits(2);
		nFormatador.setMinimumFractionDigits(2);
		return nFormatador.format(salario);
	}
	
	  @Override
	    public String toString() {
	        return "Funcionario{ " +
	               "nome = '" + getNome() + '\'' +
	               ", dataNascimento = " + dataNascimentoFormatada() +
	               ", salario = " + salarioFormatado() +
	               ", funcao = '" + funcao + '\'' +
	               '}';
	    }
	
}
