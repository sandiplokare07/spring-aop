package in.sal.spring.aop.spring_aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

//AOP
//Configuration
@Aspect
@Configuration
public class BeforeAspect 
{
	private Logger logger= LoggerFactory.getLogger(this.getClass());
	
	//what kind of method calls I would intercept
	//execution(* PACKAGE.*.*(..))
	
	@Before("execution(* in.sal.spring.aop.spring_aop.business.*.*(..))")
	public void before(JoinPoint joinPoint)
	{
		logger.info("Intercapted method calls - {}",joinPoint);
	}
}
