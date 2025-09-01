package iniflexPraticoUtils;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import iniflexPraticoClasses.Funcionario;

public class FuncionarioUtils {
	
	// Função para aumentar o salario de acordo com o percentual
	public void aumentarSalario(double percentual, List<Funcionario> funcionarios) {
		funcionarios.forEach(funcionario -> {
			BigDecimal aumento = funcionario.getSalario().multiply(BigDecimal.valueOf(percentual/100)); // Calculo do aumento
			funcionario.setSalario(funcionario.getSalario().add(aumento)); // Adiciona o aumento ao salario atual 
		});
	}
	
	public Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> funcionarios) {
		return funcionarios.stream().collect(Collectors.groupingBy(Funcionario::getFuncao)); // (Aprendendo) Utlizando Stream para manipular a coleção/MAP 
 	}                                                                                                                                                  
	
	public List<Funcionario> srcAniversariante(List<Funcionario> funcionarios, int mes){
		return funcionarios.stream().filter(funcionario -> funcionario.getDataNascimento().getMonthValue() == mes).collect(Collectors.toList());
	}
	// retorna o funcionario mais velho caso haja um, caso não exista retorna um valor vazio
	public Funcionario funcionarioMaisVelho(List<Funcionario> funcionarios) {
		return funcionarios.stream().min(Comparator.comparing(Funcionario::getDataNascimento)).orElse(null);
	}
	
	public List<Funcionario> organizarPorOrdemAlfabetica(List<Funcionario> funcionarios){
		return funcionarios.stream().sorted(Comparator.comparing(Funcionario::getNome)).collect(Collectors.toList());
	}
	
	public String totalSalarios(List<Funcionario> funcionarios) {
		NumberFormat nFormatador = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
		nFormatador.setMaximumFractionDigits(2);
		nFormatador.setMinimumFractionDigits(2);
		return nFormatador.format(funcionarios.stream().map(Funcionario::getSalario).reduce(BigDecimal.ZERO, BigDecimal::add));
	}
	
	public void mostrarQuantidaSalariosMinimos(List<Funcionario> funcionarios, BigDecimal vlrSalarioMinimo) {
		funcionarios.forEach(funcionario -> {
			BigDecimal qtdSalariosMinimos = (funcionario.getSalario().divide(vlrSalarioMinimo, 2, BigDecimal.ROUND_HALF_UP));
			System.out.printf("Total de Salários Minimos de %s é: %.2f\n", funcionario.getNome(), qtdSalariosMinimos);
		});
	}
	// Criada para respoder a questão 3.9
	public int calcularIdade(LocalDate dataNascimento) {
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }
}
