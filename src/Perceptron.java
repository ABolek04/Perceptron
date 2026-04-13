public class Perceptron {
    double[] weights;
    double bias;
    double alpha;

    public Perceptron(int size,double bias,double alpha){
        this.weights = new double[size];
        this.bias = bias;
        this.alpha = alpha;
    }
    public void learn(double[] input,int d){
        int y = classify(input);
        int error = d - y;
        for(int i =0;i<input.length;i++){
            this.weights[i] = this.weights[i] + error * alpha * input[i];
        }
        this.bias = this.bias - (error * alpha);
    }
    public int classify(double[] input){
        if(input.length != weights.length){
            throw new IllegalArgumentException("Musi być taka sama długość wejść i wag");
        }
        double weightedSum = 0;
        for(int i =0;i<input.length;i++){
            weightedSum += input[i]*this.weights[i];
        }
        if(weightedSum > this.bias){
            return 1;
        }
        return 0;
    }
}
