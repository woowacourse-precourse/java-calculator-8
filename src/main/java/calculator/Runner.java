package calculator;

import calculator.io.ConsoleInput;
import calculator.io.ConsoleOutput;

public class Runner {
    private ConsoleInput in;
    private ConsoleOutput out;
    public Runner(ConsoleInput in,ConsoleOutput output){
        this.in = in;
        this.out = output;
        this.run();
    }

    public void run(){
        String s = this.in.readLine();
        if(s.isEmpty()){
            this.out.println("0");
        }
        else{

        }
    }
}
