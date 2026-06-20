package com.vmt.configuration;
import javax.security.auth.login.Configuration;

import org.hibernate.SessionFactory;
;

public class HibernateConfig{

	public SessionFactory getConfiguration() {
		
		Configuration cfg=new Configuration();
		cfg.configure();
		
		SessionFactory sf=cfg.buildSessionFactory();
		
		return sf;
	}
	
}
