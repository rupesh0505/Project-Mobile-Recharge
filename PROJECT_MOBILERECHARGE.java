import java.util.Scanner;
public class PROJECT_MOBILERECHARGE {

	public static void main(String[] args) {
         Scanner s=new Scanner (System.in);
         int amount = 0;
         long number;
         String value = null,operator;
         System.out.println("Operator:\n");
         System.out.println("1.JIO.\n2.AIRTEL.\n3.VI.\n");
         System.out.println("Choose Operator:\n");
         operator=s.next();
         System.out.println("Enter Mobile Number:");
         number=s.nextLong();
         if (operator.equalsIgnoreCase("jio"))//equalsIgnoreCase is used when user gives input
        	 //in capital or small letter it accept the both case. 
         {
        	 System.out.println("Plan:\n");
        	 System.out.println("199 = 1.5GB/day for 28 days.");
        	 System.out.println("399 = 2GB/day for 56 days.\n");
        	 System.out.println("Enter Recharge Amount:");
        	 amount=s.nextInt();
        	 if (amount==199)
        	 {
        		 value= "1.5GB/day for 28 days.";
        	 }
        	 else if (amount==399)
        	 {
        		 value="2GB/day for 56 days.";
        	 }
        	 else
        	 {
        		 System.out.println("INVALID AMOUNT.");
        	 }
         }
         else if (operator.equalsIgnoreCase("airtel"))
         {
        	 System.out.println("Plan:\n");
        	 System.out.println("249 = 1.5GB/day for 28 days.");
        	 System.out.println("499 = 2GB/day for 56 days.\n");
        	 System.out.println("Enter Recharge Amount:");
        	 amount=s.nextInt();
        	 if (amount==249)
        	 {
        		 value= "1.5GB/day for 28 days.";
        	 }
        	 else if (amount==499)
        	 {
        		 value="2GB/day for 56 days.";
        	 }
        	 else
        	 {
        		 System.out.println("INVALID AMOUNT.");
        	 }
         }
         else if (operator.equalsIgnoreCase("vi"))
         {
        	 System.out.println("Plan:\n");
        	 System.out.println("239 = 1.5GB/day for 28 days.");
        	 System.out.println("479 = 2GB/day for 56 days.\n");
        	 System.out.println("Enter Recharge Amount:");
        	 amount=s.nextInt();
        	 if (amount==239)
        	 {
        		 value= "1.5GB/day for 28 days.";
        	 }
        	 else if (amount==479)
        	 {
        		 value="2GB/day for 56 days.";
        	 }
        	 else
        	 {
        		 System.out.println("INVALID AMOUNT.");
        	 }
         }
         else
         {
        	 System.out.println("INVALID OPERATOR.");
         }
         System.out.println("\n");
         System.out.println("--------------------------------------------------");
         System.out.println("                  Recharge Summary                ");
         System.out.println("--------------------------------------------------");
         System.out.println("Operator:"+operator);
         System.out.println("Number:"+number);
         System.out.println("Amount:"+amount);
         System.out.println("Plan:"+value);
         System.out.println("--------------------------------------------------");
         System.out.println("                     Thank You                    ");
         System.out.println("--------------------------------------------------");
	}

}
