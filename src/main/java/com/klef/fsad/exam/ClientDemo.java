package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
 public static void main(String[] args)
 {
  Configuration cfg = new Configuration();
  cfg.configure();

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Project p = new Project();
  p.setName("AI Project");
  p.setDescription("AI based system");
  p.setDate(new Date());
  p.setStatus("Active");

  int id = (int) session.save(p);

  tx.commit();

  System.out.println("Inserted ID = " + id);

  Project pr = session.get(Project.class, id);

  System.out.println(pr.getName());
  System.out.println(pr.getDescription());

  session.close();
  sf.close();
 }
}
