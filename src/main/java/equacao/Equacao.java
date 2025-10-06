package equacao;

public class Equacao {

    private double valorA;
    private double valorB;
    private double valorC;

    /**
     * Construtor sem argumento.
     */
    public Equacao() {
        this(0.0, 0.0, 0.0);
    }

    /**
     * Construtor com argumento.
     *
     * @param valorA Um valor real.
     * @param valorB Um valor real.
     * @param valorC Um valor real.
     */
    public Equacao(double valorA, double valorB, double valorC) {

        if (valorA == 0.0) {
            throw new IllegalArgumentException("O coeficiente 'A' nao pode ser zero para uma equaçao do segundo grau.");
        }
        setValorA(valorA);
        setValorB(valorB);
        setValorC(valorC);
    }

    public double getValorA() {
        return valorA;
    }

    public double getValorB() {
        return valorB;
    }

    public double getValorC() {
        return valorC;
    }

    public void setValorA(double valorA) {
        this.valorA = valorA;
    }

    public void setValorB(double valorB) {
        this.valorB = valorB;
    }

    public void setValorC(double valorC) {
        this.valorC = valorC;
    }

    /**
     * Realiza o cálculo do delta: b^2 - 4ac.
     * 
     * @return Um real com o delta da equacao
     */
    // *** CORREÇÃO APLICADA AQUI: A declaração estava comentada ***
    public double getDelta() {
        return (valorB * valorB) - (4 * valorA * valorC);
    }

    /**
     * Retorna a primeira raiz: x = (-b + sqrt(delta)) / 2a.
     *
     * @return Um real com a primeira raiz.
     */
    public double getRaiz1() {
        double delta = getDelta();

        // 1. Tratamento para raízes não-reais (delta < 0)
        if (delta < 0) {
            return Double.NaN;
        }

        // 2. Cálculo da Raiz 1 (usando o +)
        return (-valorB + Math.sqrt(delta)) / (2 * valorA);
    }

    /**
     * Retorna a segunda raiz: x = (-b - sqrt(delta)) / 2a.
     *
     * @return Um real com a segunda raiz.
     */
    public double getRaiz2() {
        double delta = getDelta();

        // 1. Tratamento para raízes não-reais (delta < 0)
        if (delta < 0) {
            return Double.NaN;
        }

        // 2. Cálculo da Raiz 2 (usando o -)
        return (-valorB - Math.sqrt(delta)) / (2 * valorA);
    }
}