public class Polynomial {
    int[] coefficients;

    public Polynomial(int[] coefficients) {
        this.coefficients = coefficients;
    }

    public Polynomial add(Polynomial polynomial){
        if (this.coefficients.length != polynomial.coefficients.length) throw new IllegalArgumentException("Polynomial degrees are not same");

        int size = polynomial.coefficients.length;

        for (int i = 0; i < size; i++){
            this.coefficients[i] += polynomial.coefficients[i];
        }

        return this;
    }

    public Polynomial multiply(Polynomial polynomial){
        int firstTermSize = this.coefficients.length;
        int secondTermSize = polynomial.coefficients.length;

        int[] result = new int[firstTermSize + secondTermSize - 1];

        for (int i = 0; i < firstTermSize; i++){
            for (int j = 0; j < secondTermSize; j++){
                result[i+j] += this.coefficients[i] * polynomial.coefficients[j];
            }
        }

        return new Polynomial(result);
    }

    public double evaluate(int input){
        int size = this.coefficients.length;
        double result = 0;

        for (int i = 0; i < size; i++){
            result += this.coefficients[i] * Math.pow(input, i);
        }

        return result;
    }

    public Polynomial derivative(){
        int[] result = new int[this.coefficients.length -1];
        for (int i = 0; i < result.length; i++){
            result[i] = this.coefficients[i+1] * (i + 1);
        }

        return new Polynomial(result);
    }

    public int[] getCoefficients() {
        return coefficients;
    }
}
