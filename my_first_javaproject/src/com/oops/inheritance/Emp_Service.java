//package com.oops.inheritance;
//
//public abstract class Emp_Service implements Employe_Portal{
//	
//
//	@Override
//	public void addEmp() {
//		
//		
//	}
//
//	@Override
//	public void delectEmp() {
//		
//		
//	}
//
//	@Override
//	public void checkSal() {
//		
//		
//	}
//
//	@Override
//	public void grantPromotion() {
//		
//		
//	}
//
//}

package com.oops.inheritance;

public abstract class Emp_Service implements Employe_Portal {

    EmpSetterGitter emp = new EmpSetterGitter();

    @Override
    public void addEmp() {

        emp.setId(101);
        emp.setEmpName("Sasank");
        emp.setEmpSal(25000);

        System.out.println("Employee Added Successfully");
    }

    @Override
    public void delectEmp() {

        emp = null;
        System.out.println("Employee Deleted Successfully");
    }

    @Override
    public void checkSal() {

        if (emp != null) {
            System.out.println("Employee Salary: " + emp.getEmpSal());
        } else {
            System.out.println("Employee Not Found");
        }
    }

    @Override
    public void grantPromotion() {

        if (emp != null) {
            emp.setEmpSal(emp.getEmpSal() + 5000);
            System.out.println(
                    "Promotion Granted. New Salary: "
                    + emp.getEmpSal());
        } else {
            System.out.println("Employee Not Found");
        }
    }
}
