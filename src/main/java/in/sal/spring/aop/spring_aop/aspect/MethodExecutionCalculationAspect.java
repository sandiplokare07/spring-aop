package in.sal.spring.aop.spring_aop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

//AOP
//Configuration
@Aspect//Aspect is combination of Advice and pointCut
@Configuration
public class MethodExecutionCalculationAspect 
{
	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Around("in.sal.spring.aop.spring_aop.aspect.CommonJoinPointConfi.trackTimeAnnotation()")
	public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
		long startTime = System.currentTimeMillis();

		Object returnProceed = joinPoint.proceed();

		long timeTaken = System.currentTimeMillis() - startTime;
		logger.info("Time Taken by {} is {}", joinPoint, timeTaken);

		return returnProceed;
	}
}
