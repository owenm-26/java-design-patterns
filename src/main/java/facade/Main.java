package facade;

import facade.helpClasses.Person;

import java.time.LocalDate;

public class Main {

    public static void main(String args[]){
        MessageSendingFacade messageSender = new MessageSendingFacade();

        Person owen = new Person("Owen", "San Francisco");
        Person bob = new Person("Bob", "Chicago");
        Person jason = new Person("Jason", "New York");

        LocalDate weekDeadline = LocalDate.now().plusDays(7);
        LocalDate monthDeadline = LocalDate.now().plusMonths(1);

        // Timely Message
        messageSender.sendMessage("How are you doing man?",
                                weekDeadline,
                                owen,
                                bob);

        // Less time sensitive message
        messageSender.sendMessage("You are invited to my Christmas Party 12/25/2025!",
                                monthDeadline,
                                jason,
                                bob);
    }
}
