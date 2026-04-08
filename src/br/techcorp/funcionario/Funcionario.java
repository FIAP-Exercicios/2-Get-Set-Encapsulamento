package br.techcorp.funcionario;

public class Funcionario {
        private String matricula;
        private String nome;
        private String cargo;
        private double salarioBase;
        private double percentualBonus;
        private boolean ativo;


        public Funcionario(String matricula, String nome, String cargo, double salarioBase) {
            this.matricula = matricula;
            this.nome = nome;
            this.cargo = cargo;
            this.salarioBase = salarioBase;
            this.ativo=true;
            this.percentualBonus = 0;
        }

        public void calcularAumento (){
            salarioBase *= (1+ percentualBonus /100);
        }

        public void definirBonus(double percentual){
            if (percentual > 0){
                percentualBonus = percentual;
            }
        }

        public void desligar(){
            ativo = false;
            percentualBonus = 0;
        }

        public boolean isAtivo(){
            return ativo;
        }

        public void exibirResumo(){
            System.out.println("Matricula -->" + matricula);
            System.out.println("Nome -->" + nome);
            System.out.println("Cargo -->" + matricula);
            System.out.println("Matricula -->" + matricula);

        }
        public double calcularSalarioLiquido(){
            double salario = (salarioBase + salarioBase + percentualBonus) / 100;
            return salario * 0.85;


        }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    // metodo get = pegar
        // metodo set = alterar

}
