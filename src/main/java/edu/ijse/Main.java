package edu.ijse;

import Config.FactoryConfiguration;
import Entity.Customer;
import org.hibernate.Session;
import org.hibernate.Transaction;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
         saveCus();
    }

    public static void saveCus(){
        Session session= FactoryConfiguration.getInstance().getSession();
        Transaction transaction= session.beginTransaction();
        Customer customer=new Customer();
        customer.setName("himesh");
        customer.setEmail("haaaaa");
        session.persist(customer);
        transaction.commit();
        session.close();
    }
}