package methods;
public class Employee {
	int employeeId;
	String employeeName;
	double monthlySalary;
	public double CalculateAnnualSalary() {
		return monthlySalary * 12;
	}
	public void displayEmployeeDetails(double annualSalary) {
		System.out.println("Employee ID:" + employeeId + 
				"Employee Name:"+employeeName+
				"Monthly Salary:"+ monthlySalary+" Annual Salary:"+annualSalary);
	}
	public static void main(String[] args) {
		Employee e1=new Employee();
        e1.employeeId=201;
        e1.employeeName="Hari";
        e1.monthlySalary=50000;
        // Employee 2
        Employee e2=new Employee();
        e2.employeeId=202;
        e2.employeeName="Sravani";
        e2.monthlySalary=45000;
        // Employee 3
        Employee e3=new Employee();
        e3.employeeId=203;
        e3.employeeName="Ishi";
        e3.monthlySalary=40000;
        // Employee 4
        Employee e4=new Employee();
        e4.employeeId=204;
        e4.employeeName="Hema";
        e4.monthlySalary=55000;
        // Employee 5
        Employee e5=new Employee();
        e5.employeeId=205;
        e5.employeeName="Divya";
        e5.monthlySalary=48000;
        e1.displayEmployeeDetails(e1.CalculateAnnualSalary());
        e2.displayEmployeeDetails(e2.CalculateAnnualSalary());
	}
}
