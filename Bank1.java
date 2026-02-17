import java.util.Scanner;
import java.sql.*;
import java.util.Random;
class Bank1{
	static Connection con=null;
	static Scanner s1=new Scanner(System.in);

	static{
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost/bank?user=root&password=shruti");
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
	public static String genAcno(){
		Random r1=new Random();
		int a=r1.nextInt(10);
		int b=r1.nextInt(10);
		int c=r1.nextInt(10);
		int d=r1.nextInt(10);
		String acno="HDFC"+a+""+b+""+c+""+d;
		return acno;
	}
	public static void openAccount(){
		String acno=genAcno();
		System.out.println("Account no is"+acno);
		System.out.println("EnTER cname");
		String cname=s1.next();
		System.out.println("EnTER account type");
		String actype=s1.next();
		System.out.println("EnTER balance");
		int balance=s1.nextInt();
		try{
			String qry="insert into Customer values(?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(qry);
			ps.setString(1,acno);
			ps.setString(2,cname);
			ps.setString(3,actype);
			ps.setInt(4,balance);
			int a=ps.executeUpdate();
			if(a==1)
				System.out.println("Record added");
			else
				System.out.println("Record not added");
		}
		catch(Exception e){
			System.out.println(e);
			
		}
	}
    public static boolean getAcno(String acno){
		try{
			String qry="select accno from customer where accno=?";
			PreparedStatement ps=con.prepareStatement(qry);
			ps.setString(1,acno);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
				return true;
			else 
				return false;
		}
		
		catch(Exception e){
			System.out.println(e);
			return false;
		}
		
	}
	public static int checkBalance(String acno){
		try{
			String qry="select balance from customer where accno=?";
			PreparedStatement ps=con.prepareStatement(qry);
			
			ps.setString(1,acno);
			ResultSet rs=ps.executeQuery();
			if(rs.next()){
				int bal=rs.getInt(1);
				return bal;
			}
			else 
				return -1;
		}
		catch(Exception e){
			System.out.println(e);
			return -1;
		}
	}
	  public static void depositeMoney(){
		System.out.println("enter the account number");
        String acno=s1.next();
		if(getAcno(acno)==true){
			System.out.println("enter the amount deposited");
			int amt =s1.nextInt();
			try{
				String qry="update customer set balance=balance+? where accno=?";
				PreparedStatement ps=con.prepareStatement(qry);
				ps.setString(2,acno);
				ps.setInt(1,amt);
				int a=ps.executeUpdate();
				if(a==1)
					System.out.println("deposited added");
				else
					System.out.println("not deposited");
			}
			
			catch(Exception e){
				System.out.println(e);
				
			}
		}
		else
			System.out.println("Account no not exist");
		
	}	
	    public static void withdrawlMoney(){
			System.out.println("enter the account number");
			String acno=s1.next();
			if(getAcno(acno)==true){
			System.out.println("enter the amount you want to withdraw");
			int amt=s1.nextInt();
			if (checkBalance(acno)>=amt){
				try{
				String qry="update customer set balance=balance-? where accno=?";
				PreparedStatement ps=con.prepareStatement(qry);
				ps.setString(2,acno);
				ps.setInt(1,amt);
				int a=ps.executeUpdate();
				if(a==1)
					System.out.println("withdrawl");
			
			 }
			   catch(Exception e){
				System.out.println(e);	
			   }	
			}
		    else
			 System.out.println("no SUFFICIENT FUND");
	        
		}
	}
    
	    public static void enquiryAccount(){
			System.out.println("EnTER account number");
			String acno=s1.next();
			try{
				String qry="select * from customer where accno=?";
				PreparedStatement ps=con.prepareStatement(qry);
				ps.setString(1,acno);
				ResultSet rs=ps.executeQuery();
			    if(rs.next()){
					System.out.println("accnumber is"+rs.getString(1));
					System.out.println("customer Name is"+rs.getString(2));
					System.out.println("account type is"+rs.getString(3));
					System.out.println("balance is"+rs.getInt(4));	
				}
			    else
				    System.out.println("No Record found");
		}
		    catch(Exception e){
			      System.out.println(e);
			
		}
	}
	    public static void showDetail(){
			try{
            String qry="select * from customer";
			PreparedStatement ps=con.prepareStatement(qry);
			ResultSet rs=ps.executeQuery(qry);
			while(rs.next()){
				System.out.println("account number is"+rs.getString(1));
				System.out.println("customer Name is"+rs.getString(2));
				System.out.println("accout type is"+rs.getString(3));
				System.out.println("balance is"+rs.getInt(4));
				
				
			}
		}
		    catch(Exception e){
			  System.out.println(e);
			
		     }	
			System.out.println("=================================="); 
		}
	    public static void closeAccount(){
		 System.out.println("enter the account number");
		 String acno=s1.next();
		 try{
			 String qry="delete from customer where accno=?";
			PreparedStatement ps=con.prepareStatement(qry);
			ps.setString(1,acno);
			int a=ps.executeUpdate();
			if(a==1)
				System.out.println("Record deleted");
			else
				System.out.println("Record not deleted");
		}
		catch(Exception e){
			System.out.println(e);
			
		    }
		}	
        public static void transferMoney(){
			System.out.println("enter amount number from where to transfered");
			String sender=s1.next();
			System.out.println("enter the account number where you want to be transfered");
			String receiver=s1.next();
			System.out.println("enter the amount you transfer");
			int amt=s1.nextInt();
			if(getAcno(sender)==false){
				System.out.println("account does not exist");
			    return;
			}
			if(getAcno(receiver)==false){
				System.out.println("account does not exist");
                return;
			}				
		    if(checkBalance(sender)<amt){
					System.out.println("no sufficient balance");
					return;
			     }
            try {
				    con.setAutoCommit(false);
					String qry="update customer set balance=balance-? where accno=?";
					PreparedStatement ps=con.prepareStatement(qry);
					ps.setString(2,sender);
					ps.setInt(1,amt);
					int a=ps.executeUpdate();
					String qry1="update customer set balance=balance+? where accno=?";
					PreparedStatement ps2=con.prepareStatement(qry1);
					ps2.setString(2,receiver);
					ps2.setInt(1,amt);
					int b=ps2.executeUpdate();
					if(a==1&&b==1){
						con.commit();
						System.out.println("money transfered");
					}
					else{
						con.rollback();
						System.out.println("transfer failed");
					}
			 }
		    catch(Exception e){
				try{
					con.rollback();
				}catch(Exception ex){
					System.out.println(ex);
				   }
			  System.out.println(e);
			}
	    }
	public static void main(String ar[]){
	    int choice;
		do{
			System.out.println("1. Open Account");
			System.out.println("2. deposite money");
			System.out.println("3. withdrawl money");
			System.out.println("4. enquiry account ");
			System.out.println("5. display all");
			System.out.println("6. close account");
			System.out.println("7. transfer money");
			System.out.println("8. exit");
			System.out.println("enter your choice");
			choice=s1.nextInt();
			switch(choice){
				case 1:
					openAccount();
				break;
				case 2:
				    depositeMoney();
				break;
				 case 3:
				    withdrawlMoney();
				 break;
				 case 4:
				    enquiryAccount();
				 break;
				 case 5:
				    showDetail();
				 break;
				 case 6:
				     closeAccount();
				 break;
				 case 7:
				     transferMoney();
				 break;
				case 8:
					System.exit(0);
				break;
				
				 
			}
		}while(choice!=9);
	}
}

