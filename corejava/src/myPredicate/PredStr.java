package myPredicate;
import java.util.function.Predicate;
public class PredStr {
	public static void main(String[] args) {
		String[] s= {"Anki","Asni","Dhar","Ansu","Asshis","Ansita","subhashree"};
		Predicate<String> str1=s1->s1.toLowerCase().startsWith("a");
		Predicate<String> str2=s1->s1.length()>4;
		for(String a:s){
			/*
			 * if(str.test(a)){ 
			 * System.out.println("Names starting with 'A' are ");
			 * System.out.println(a);}
			 */
			if(str1.and(str2).test(a)){
				System.out.println(a);
			}
		}
	}
}
