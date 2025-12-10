public class FuncionarioRepositorio {

    public void salvarNoBancoDeDados(Funcionario funcionario) {
        System.out.println("Funcionario " + funcionario.getNome() + " salvo no banco de dados.");
        // ... (código JDBC ou JPA aqui)
    }

}
