
public class Main{
    public static void main(String[] args) {

        Paciente p1 = new Paciente("Fulano", "123.132.132-55", "blablabla@bla.com", "+55 53 99999-9999","11/11/1993", null);

        Medico m1 = new Medico("Dr. Silva", "555.555.555-55", "silva123@silva.com", "+55 53 95555-5555", "CRM12345");   

        Tecnico t1 = new Tecnico("João", "777.777.777-77", "blablabla3@bla.com", "+55 53 97777-7777", "ENFERMAGEM", "COREN544321");

        Exame exame1 = new Exame("Exame de Sangue", p1);
    }

    
}