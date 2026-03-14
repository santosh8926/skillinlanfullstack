package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Movie m = new Movie(101,"RRR","2022","Released");
        session.save(m);

        Query q = session.createQuery(
                "update Movie set name=?1, status=?2 where id=?3");

        q.setParameter(1,"Bahubali");
        q.setParameter(2,"Blockbuster");
        q.setParameter(3,101);

        q.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("Insert and Update Done");
    }
}