import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
     List<Iris> training = new ArrayList<>();
     List<Iris> testing = new ArrayList<>();
     List<Iris> base = loadData("iris.txt");
     for(int i =0;i<base.size();i++){
         if((i%50) < 30){
             training.add(base.get(i));
         }else{
             testing.add(base.get(i));
         }
     }
     Collections.shuffle(training);

     Perceptron perceptron = new Perceptron(4,4,0.5);
         for (Iris irisTrain : training) {
             int expected = 0;
             if (irisTrain.name.trim().equals("Iris-setosa")) {
                 expected = 1;
             } else {
                 expected = 0;
             }
             perceptron.learn(irisTrain.values, expected);
         }
     int correctAnswears = 0;
     for(Iris irisTest : testing){
         int expected = 0;
         if(irisTest.name.trim().equals("Iris-setosa")){
             expected = 1;
         }else{
             expected = 0;
         }
         int predict = perceptron.classify(irisTest.values);
         if(predict == expected){
            correctAnswears++;
         }
     }
     double accuracy = (((double)correctAnswears/testing.size())*100.0);
     System.out.println("Celność: "+accuracy);

    }
    public static List<Iris> loadData(String fileName){
        List<Iris> flowerList = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(fileName))){
            String line;
            br.readLine();
            while((line = br.readLine()) != null){
                String[] parts = line.split(",");
                Iris newIrys = new Iris(parts.length - 1);
                for(int i = 0;i<parts.length - 1;i++){
                    newIrys.values[i] = Double.parseDouble(parts[i]);
                }
                newIrys.name = parts[parts.length-1];
                flowerList.add(newIrys);
            }
        }catch(IOException e){
            System.out.println("błąd"+e.getMessage());
        }
        return flowerList;
    }
}

