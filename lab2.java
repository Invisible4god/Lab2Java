import java.util.ArrayList;
import java.util.List;

public class lab2 {

    // =========================================================
    // ЗАДАНИЕ 1.2 — Человек
    // =========================================================
    static class Person {
        private String name;
        private int height;

        public Person(String name, int height) {
            this.name = name;
            this.height = height;
        }

        @Override
        public String toString() {
            return name + ", рост: " + height;
        }
    }

    // =========================================================
    // ЗАДАНИЕ 1.3 — Имена v1
    // Чтобы включить: раскомментирууйте этот блок и закомментируй блок 4.5
    // =========================================================
    
    static class Name {
        private String surname;
        private String firstName;
        private String patronymic;

        public Name(String surname, String firstName, String patronymic) {
            this.surname = surname;
            this.firstName = firstName;
            this.patronymic = patronymic;
        }

        @Override
        public String toString() {  // Возвращает ФИО в виде строки, пропуская пустые части
            StringBuilder sb = new StringBuilder(); // Создаём изменяемую строку
            if (surname != null && !surname.isEmpty()) sb.append(surname);// Если фамилия не null и не пустая — добавляем её
            if (firstName != null && !firstName.isEmpty()) { // Если имя задано:
                if (sb.length() > 0) sb.append(" "); //и если в строке уже что-то есть — ставим пробел
                sb.append(firstName); //добавляем имя
            }
            if (patronymic != null && !patronymic.isEmpty()) { // Если отчество задано:
                if (sb.length() > 0) sb.append(" ");
                sb.append(patronymic);
            }
            return sb.toString();
        }
    }
    

    // =========================================================
    // ЗАДАНИЕ 4.5 — Имена v2
    // =========================================================
    // static class Name {
    //     private String surname;
    //     private String firstName;
    //     private String patronymic;

    //     // Только личное имя
    //     public Name(String firstName) {
    //         this.firstName = firstName;
    //     }

    //     // Личное имя + Фамилия
    //     public Name(String firstName, String surname) {
    //         this.firstName = firstName;
    //         this.surname = surname;
    //     }

    //     // Личное имя + Фамилия + Отчество
    //     public Name(String firstName, String surname, String patronymic) {
    //         this.firstName = firstName;
    //         this.surname = surname;
    //         this.patronymic = patronymic;
    //     }

    //     @Override
    //     public String toString() {
    //         StringBuilder sb = new StringBuilder();
    //         if (surname != null && !surname.isEmpty()) sb.append(surname);
    //         if (firstName != null && !firstName.isEmpty()) {
    //             if (sb.length() > 0) sb.append(" ");
    //             sb.append(firstName);
    //         }
    //         if (patronymic != null && !patronymic.isEmpty()) {
    //             if (sb.length() > 0) sb.append(" ");
    //             sb.append(patronymic);
    //         }
    //         return sb.toString();
    //     }
    // }

    // =========================================================
    // ЗАДАНИЕ 2.4 — Сотрудники V1
    // =========================================================
    
    static class Department {
        private String name;
        private Employee head;

        public Department(String name) {
            this.name = name;
        }

        public String getName() { //возвращает название отдела
            return name;
        }

        public Employee getHead() { //возвращает начальника отдела
            return head;
        }

        public void setHead(Employee head) { //назначает начальника отдела
            this.head = head;
        }
    }

    static class Employee {
        private String name;
        private Department department;

        public Employee(String name, Department department) {
            this.name = name;
            this.department = department;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            if (this == department.getHead()) { // Если текущий сотрудник — начальник своего отдела
                return name + " начальник отдела " + department.getName();
            }
            return name + " работает в отделе " + department.getName()
                    + ", начальник которого " + department.getHead().getName();
        }
    }
    

    // =========================================================
    // ЗАДАНИЕ 3.4 — Сотрудники + список сотрудников отдела 
    // =========================================================
    // static class Department {
    //     private String name;
    //     private Employee head;
    //     private List<Employee> employees = new ArrayList<>();

    //     public Department(String name) {
    //         this.name = name;
    //     }

    //     public String getName() {
    //         return name;
    //     }

    //     public Employee getHead() {
    //         return head;
    //     }

    //     public void setHead(Employee head) {
    //         this.head = head;
    //         addEmployee(head);
    //     }

    //     public void addEmployee(Employee employee) {
    //         if (employee != null && !employees.contains(employee)) {
    //             employees.add(employee);
    //         }
    //     }

    //     public List<Employee> getEmployees() {
    //         return new ArrayList<>(employees);
    //     }
    // }

    // static class Employee {
    //     private String name;
    //     private Department department;

    //     public Employee(String name, Department department) {
    //         this.name = name;
    //         this.department = department;
    //         if (department != null) {
    //             department.addEmployee(this);
    //         }
    //     }

    //     public String getName() {
    //         return name;
    //     }

    //     public Department getDepartment() {
    //         return department;
    //     }

    //     public List<Employee> getDepartmentEmployees() { //вернуть список коллег по отделу
    //         return department.getEmployees();
    //     }

    //     @Override
    //     public String toString() {
    //         if (department == null) {
    //             return name;
    //         }
    //         if (this == department.getHead()) {
    //             return name + " начальник отдела " + department.getName();
    //         }
    //         String headName = department.getHead() != null
    //                 ? department.getHead().getName()
    //                 : "не назначен";
    //         return name + " работает в отделе " + department.getName()
    //                 + ", начальник которого " + headName;
    //     }
    // }

    // =========================================================
    // ЗАДАНИЕ 5.1 — Пистолет
    // =========================================================
    static class Gun {
        private int bullets;

        public Gun(int bullets) {
            this.bullets = Math.max(0, bullets);  //Сохраняем число, но не меньше 0 (Math.max возвращает большее из двух)
        }

        public Gun() {
            this.bullets = 5;
        }

        public void shoot() {
            if (bullets > 0) {
                System.out.println("Бах!");
                bullets--;
            } else {
                System.out.println("Клац!");
            }
        }

        @Override
        public String toString() {
            return "Пистолет (" + bullets + " патронов)";
        }
    }

    // =========================================================
    // MAIN
    // =========================================================
    public static void main(String[] args) {
        System.out.println("=== Лабораторная №2 (Вариант 4) ===\n");

        // ----- 1.2 Человек -----
        System.out.println("--- 1.2 Человек ---");
        System.out.println(new Person("Клеопатра", 152));
        System.out.println(new Person("Пушкин", 167));
        System.out.println(new Person("Владимир", 189));
        System.out.println();

        // ----- 1.3 Имена  -----
        System.out.println("--- 1.3 Имена ---");
        System.out.println(new Name(null, "Клеопатра", null));
        System.out.println(new Name("Пушкин", "Александр", "Сергеевич"));
        System.out.println(new Name("Маяковский", "Владимир", null));
        System.out.println();

        // System.out.println("--- 4.5 Имена ---");
        // System.out.println(new Name("Клеопатра"));
        // System.out.println(new Name("Александр", "Сергеевич", "Пушкин"));
        // System.out.println(new Name("Владимир", "Маяковский"));
        // System.out.println(new Name("Христофор", "Бонифатьевич"));
        // System.out.println();

        // ----- 3.4 Сотрудники -----
        System.out.println("--- 2.4 Сотрудники и отделы ---");
        Department it = new Department("IT");
        Employee petrov = new Employee("Петров", it);
        Employee kozlov = new Employee("Козлов", it);
        Employee sidorov = new Employee("Сидоров", it);
        it.setHead(kozlov);

        System.out.println(petrov);
        System.out.println(kozlov);
        System.out.println(sidorov);
        
        // System.out.println("--- 3.4 Сотрудники и отделы ---");
        // System.out.println("\nСотрудники отдела (через Петрова):");
        // for (Employee e : petrov.getDepartmentEmployees()) {
        //     System.out.println(" - " + e.getName());
        // }
        // System.out.println();

        // ----- 5.1 Пистолет -----
        System.out.println("--- 5.1 Пистолет ---");
        Gun gun = new Gun(3);
        System.out.println(gun);
        for (int i = 0; i < 5; i++) {
            gun.shoot();
        }
    }
}