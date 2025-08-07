package in.sal.spring.aop.spring_aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

//AOP
//Configuration
@Aspect//Aspect is combination of Advice and pointCut
@Configuration
public class AfterAopAspect 
{
	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@AfterReturning(value = "in.sal.spring.aop.spring_aop.aspect.CommonJoinPointConfi.businessLayerExecution()", 
			returning = "result")
	public void afterReturning(JoinPoint joinPoint, Object result) {
		logger.info("{} returned with value {}", joinPoint, result);
	}
	
	@AfterThrowing(value = "in.sal.spring.aop.spring_aop.aspect.CommonJoinPointConfi.businessLayerExecution()", 
			throwing = "exception")
	public void afterThrowing(JoinPoint joinPoint, Object exception) {
		logger.info("{} returned with value {}", joinPoint, exception);
	}
	
	@After(value = "in.sal.spring.aop.spring_aop.aspect.CommonJoinPointConfi.businessLayerExecution()")
	public void after(JoinPoint joinPoint) {
		logger.info("after execution of {}", joinPoint);
	}
}
