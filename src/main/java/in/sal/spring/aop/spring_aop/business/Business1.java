package in.sal.spring.aop.spring_aop.business;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sal.spring.aop.spring_aop.aspect.TrackTime;
import in.sal.spring.aop.spring_aop.data.Dao1;

@Service
public class Business1 
{
	@Autowired
	private Dao1 dao1;
	
	@TrackTime//Custom annotation
	public String calculatedSomething()
	{
		//Business logic
		return dao1.retrieveAllData();
	}
}
