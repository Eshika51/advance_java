package com.app.aopdemo.aspect;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.aopdemo.config.AppConfig;
import com.app.aopdemo.dao.AccountDao;
import com.app.aopdemo.dao.MembershipDao;
import com.app.aopdemo.entity.Account;

public class App {
	public static void main(String[] args) {
		//read spring config class
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		AccountDao accountDao = context.getBean("accountDao", AccountDao.class);
		MembershipDao membershipDao = context.getBean("membershipDao",MembershipDao.class);
		
		Account account = new Account();
		
		accountDao.addAccount(account, true);
		accountDao.doWork();
		
		String s = membershipDao.addSilly();
		System.out.println(s);
		membershipDao.goToSleep();
		
		context.close();
	}
}
