
public class Calculator {
	int number1;
	int number2;
	
	Calculator(int num1,int num2){
		this.number1 = num1;
		this.number2 = num2;
		
	}
	int addNumber() {
		return this.number1 + this.number2;
		
	}
	int subNumer() {
		return this.number1 - this.number2;
	}
	int mulNumer() {
		return this.number1 * this.number2;
	}


}