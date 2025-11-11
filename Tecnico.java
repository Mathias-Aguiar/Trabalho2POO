public class Tecnico extends Responsavel implements iAvaliarExame {
    private String area;
    private String codigo;

    public Tecnico(String nome, String cpf, String email, String telefone, String area, String codigo) {
        super(nome, cpf, email, telefone);
        this.area = area;
        this.codigo = codigo;
    }

    public String getArea() {
        return area;
    }
    public void setArea(String area) {
        this.area = area;
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public String avaliarExame(String resultado) {
        return "O resultado do exame técnico é: " + resultado;
    }
}
