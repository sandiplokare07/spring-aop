package in.sal.spring.aop.spring_aop.data;

import org.springframework.stereotype.Repository;

import in.sal.spring.aop.spring_aop.aspect.TrackTime;

@Repository
public class Dao1 
{
	@TrackTime
	public String retrieveAllData()
	{
		return "Dao1";
	}
}
