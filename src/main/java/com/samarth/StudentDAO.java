package com.samarth;


import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate4.HibernateCallback;
import org.springframework.orm.hibernate4.HibernateTemplate;


public class StudentDAO 
{
	@Autowired
	HibernateTemplate ht;

	public HibernateTemplate getHt() {
		return ht;
	}

	public void setHt(HibernateTemplate ht) {
		this.ht = ht;
	}

	public void getAllDetails() 
	{
		//Another Method
//		Session s = ht.getSessionFactory().openSession();
//		Query q = s.createQuery("from Student");
//		List<Student> list = q.list();
		List<Student> list = (List<Student>)ht.find("from Student");		
		System.out.print(list);
	}

	public void getDetails(int id) {
		Student s = ht.get(Student.class, id);
		System.out.println(s);
	}

	
}
