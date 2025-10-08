package ru.mentee.power.datatype;

public class MenteeDemo {
    public static void main(String[] args) {
        Mentee mentee = new Mentee("Альберт", "Эйнштейн", 35, 4.1,3);
        Mentee mentee1 = new Mentee("Артур","Творожков", 30,3.9,2);
        Mentee mentee2 = new Mentee("Илон", "Квас", 25, 5,5);
        mentee.displayInfo();
        System.out.println("Является ли менти отличником: " + mentee.isExcellent());
        System.out.println("Повысить уровень менти: " + mentee.advanceToNextLevel());
        System.out.println("Какая стипендия у менти: " + mentee.calculateScholarship() + " рублей");
        System.out.println();
        mentee1.displayInfo();
        System.out.println("Является ли менти отличником: " + mentee1.isExcellent());
        System.out.println("Повысить уровень менти: " + mentee1.advanceToNextLevel());
        System.out.println("Какая стипендия у менти: " + mentee1.calculateScholarship() + " рублей");
        System.out.println();
        mentee2.displayInfo();
        System.out.println("Является ли менти отличником: " + mentee2.isExcellent());
        System.out.println("Повысить уровень менти: " + mentee2.advanceToNextLevel());
        System.out.println("Какая стипендия у менти: " + mentee2.calculateScholarship() + " рублей");







    }
}
