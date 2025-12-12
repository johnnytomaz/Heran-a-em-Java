public class Tecnico extends Aluno {

    private int registroProfissional;

    public void praticar(){
        System.out.println("O Técnico está trabalhando!");
    }

    public int getRegistroProfissional() {
        return registroProfissional;
    }

    public void setRegistroProfissional(int registroProfissional) {
        this.registroProfissional = registroProfissional;
    }
}
