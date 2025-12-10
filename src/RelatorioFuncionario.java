public class RelatorioFuncionario {
    public void imprimirRelatorio(Funcionario funcionario) {

        CalcularSalario calcularSalario = new CalcularSalario();

        // Lógica de formatação para impressão ou exportação
        System.out.println("--- Relatório de Funcionário ---");
        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("Salário Base: R$ " + funcionario.getSalarioBase());
        System.out.println("Salário Líquido Calculado: R$ " + calcularSalario.calcularSalarioLiquido(funcionario));
        System.out.println("--------------------------------");

    }
}
