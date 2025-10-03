import java.util.Scanner;
public class CalculaterApp {

	public static void main(String[] args) {
		
		
		System.out.println("何の計算をしますか？");
		System.out.println("平方数なら　1を入力");
		System.out.println("階乗なら　2を入力");
		System.out.println("終了なら　3を入力");
		
		
		
		
		Calculater calc = new Calculater();
		Scanner scanner = new Scanner(System.in);
		
		int number= scanner.nextInt();
		
		if(number == 1) {
			System.out.println("数字をひとつ入力してください");
			double argument = scanner.nextDouble();
		
			calc.squareNumber(argument); 
		
		}
		
		if(number ==2) {
			System.out.println("数字をひとつ入力してください");
			int answer = scanner.nextInt();
		
			calc.factorial(answer); 
		
		}
		
		if(number == 3) {
		
			System.out.println("終了します");
			
		}else {
			System.out.println("対象外");
		}
		
		scanner.close();
	}
		
	
}
