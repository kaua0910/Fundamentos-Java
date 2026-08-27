import domanin.Employee;
import domanin.Maneger;
import domanin.Salesman;

public class Main {
    public static void main(String[] args) {

        Employee salesman = new Maneger();

        printEmployee(new Maneger());
        printEmployee(new Salesman());
    }

    public static void printEmployee(Employee employee){

        System.out.printf("=======%s=======\n", employee.getClass().getCanonicalName());





        switch (employee){
            case Maneger maneger ->{employee.setName("joao");

                maneger.setCode("123");
                maneger.setSalary(5000);
                maneger.setLogin("Joao");
                maneger.setPassword("1234");
                maneger.setCommision(1200);



                System.out.println(employee.getCode());
                System.out.println(employee.getSalary());
                System.out.println(employee.getName());
                System.out.println(((Maneger) employee).getLogin()  );
                System.out.println(maneger.getFullSalary(500));


            }

            case Salesman salesman -> {
                salesman.setCode("1234");
                salesman.setName("Lucas");
                salesman.setSalary(2800);
                salesman.setPercentPerSold(10);
                salesman.setSoldAmount(1000);


                System.out.printf("=======%s=======\n", salesman.getClass().getCanonicalName());
                System.out.println(salesman.getCode());
                System.out.println(salesman.getSalary());
                System.out.println(salesman.getName());
                System.out.println(salesman.getSoldAmount());
                System.out.println((salesman).getPercentPerSold());

            }
        }
        System.out.println(employee.getFullSalary());
        System.out.println("==============");
    }
}
