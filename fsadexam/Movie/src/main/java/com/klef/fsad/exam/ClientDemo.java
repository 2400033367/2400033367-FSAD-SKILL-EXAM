package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

public static void main(String[] args) {

SessionFactory sf = new Configuration().configure().buildSessionFactory();
Session session = sf.openSession();
Transaction tx = session.beginTransaction();

Movie m = new Movie("RRR","2022","Released");
session.persist(m);

Query q = session.createQuery("update Movie set name=?1,status=?2 where id=?3");
q.setParameter(1,"KGF");
q.setParameter(2,"SuperHit");
q.setParameter(3,1);
q.executeUpdate();

tx.commit();
session.close();
sf.close();

System.out.println("Success");
}
}