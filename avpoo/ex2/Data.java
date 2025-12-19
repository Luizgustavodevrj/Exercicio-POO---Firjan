package avpoo.ex2;

public class Data {

    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        setAno(ano);
        setMes(mes);
        setDia(dia);
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if (ano > 0) {
            this.ano = ano;
        }
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        if (mes >= 1 && mes <= 12) {
            this.mes = mes;
        }
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        int diasNoMes = diasDoMes(this.mes, this.ano);

        if (dia >= 1 && dia <= diasNoMes) {
            this.dia = dia;
        }
    }

    private int diasDoMes(int mes, int ano) {
        switch (mes) {
            case 2:
                return (anoBissexto(ano)) ? 29 : 28;
            case 4: case 6: case 9: case 11:
                return 30;
            default:
                return 31;
        }
    }

    private boolean anoBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }

    public String ExibirData() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}
