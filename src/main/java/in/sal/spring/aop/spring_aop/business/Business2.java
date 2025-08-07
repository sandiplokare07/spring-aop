package in.sal.spring.aop.spring_aop.business;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sal.spring.aop.spring_aop.data.Dao2;

@Service
public class Business2 
{
	@Autowired
	private Dao2 dao2;
	public String calculatedSomething()
	{
		//Business logic
		return dao2.retrieveAllData();
	}
}
