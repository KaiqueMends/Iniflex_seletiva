package iniflexPratico;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import iniflexPraticoClasses.Funcionario;
import iniflexPraticoUtils.FuncionarioUtils;

public class Main {
	public static void main(String[] args) {
		//Criando Objetos iniciais
		List<Funcionario> funcionarios = new ArrayList<>();
		FuncionarioUtils funcionarioUtils = new FuncionarioUtils();
		
		//Inserindo os funcionarios
		funcionarios.addAll(Arrays.asList(
                new Funcionario("Maria", LocalDate.of(2000, Month.OCTOBER, 18), new BigDecimal("2009.44"), "Operador"),
                new Funcionario("João", LocalDate.of(1990, Month.MAY, 12), new BigDecimal("2284.38"), "Operador"),
                new Funcionario("Caio", LocalDate.of(1961, Month.MAY, 2), new BigDecimal("9826.54"), "Coordenador"),
                new Funcionario("Miguel", LocalDate.of(1988, Month.OCTOBER, 14), new BigDecimal("19119.88"), "Diretor"),
                new Funcionario("Alice", LocalDate.of(1995, Month.JANUARY, 5), new BigDecimal("2234.68"), "Recepcionista"),
                new Funcionario("Heitor", LocalDate.of(1999, Month.NOVEMBER, 19), new BigDecimal("1582.72"), "Operador"),
                new Funcionario("Arthur", LocalDate.of(1993, Month.MARCH, 31), new BigDecimal("4071.84"), "Contador"),
                new Funcionario("Laura", LocalDate.of(1994, Month.JULY, 8), new BigDecimal("3017.45"), "Gerente"),
                new Funcionario("Heloísa", LocalDate.of(2003, Month.MAY, 24), new BigDecimal("1606.85"), "Eletricista"),
                new Funcionario("Helena", LocalDate.of(1996, Month.SEPTEMBER, 2), new BigDecimal("2799.93"), "Gerente")
        ));
		//Exibindo funcionarios e suas informações
		System.out.println("Funcionários inseridos!");
		
		//Removendo João da lista de funcionarios
        funcionarios.removeIf(f -> f.getNome().equals("João"));
        
        System.out.println("Funcionário João removido:");
        funcionarios.stream().forEach(System.out::println);
        
        //Dando aumento de 10% aos funcionarios
        funcionarioUtils.aumentarSalario(10, funcionarios);
        System.out.println("Todos os Funcionários receberam 10% de aumento!");
        funcionarios.stream().forEach(System.out::println);
        
        //Agrupando funcionarios por função e exibindo o resultado
        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarioUtils.agruparPorFuncao(funcionarios);
        System.out.println("Os funcionários foram agrupados por função:");
        funcionariosPorFuncao.forEach((funcao, lista) -> {
            System.out.println("Função: " + funcao);
            lista.forEach(f -> System.out.println(" - " + f.getNome()));
        });
        
        //Exibindo aniversariantes do mês 10 e 12
        if (funcionarioUtils.srcAniversariante(funcionarios, 10).size() > 0) {
        	System.out.println("Parabéns aos aniversariantes de Outubro");
            funcionarioUtils.srcAniversariante(funcionarios, 10).forEach(System.out::println);
		}
        if (funcionarioUtils.srcAniversariante(funcionarios, 12).size() > 0) {
        System.out.println("Parabéns ao aniversariante de Dezembro");
        funcionarioUtils.srcAniversariante(funcionarios, 12).forEach(System.out::println);
        }
        //Declarando o funcionario mais velho
        Funcionario fMaisVelho = funcionarioUtils.funcionarioMaisVelho(funcionarios);
        if (fMaisVelho != null) {
        int idade =	funcionarioUtils.calcularIdade(fMaisVelho.getDataNascimento());
        System.out.printf("O funcionário com a maior idade é %s, ele tem %d anos%n", fMaisVelho.getNome(), idade);
        }
        //Exibindo Funcionarios em ordem alfabetica
        List<Funcionario> funcionariosOrdenados = funcionarioUtils.organizarPorOrdemAlfabetica(funcionarios);
        System.out.println("Organizando funcionários em ordem alfabética:");
        funcionariosOrdenados.forEach(System.out::println);
        //Exibindo total dos salarios
        String totalSalarios = funcionarioUtils.totalSalarios(funcionarios);
        System.out.printf("O Total da soma dos salários de todos os colaboradores é: R$ %s%n", totalSalarios);
		
		// Exibindo quantidade de salarios minimos para cada salario
		BigDecimal salarioMinimo = new BigDecimal(1212.00);
		funcionarioUtils.mostrarQuantidaSalariosMinimos(funcionarios, salarioMinimo);

	}
}
