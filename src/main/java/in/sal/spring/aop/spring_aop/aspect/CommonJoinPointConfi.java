package in.sal.spring.aop.spring_aop.aspect;

import org.aspectj.lang.annotation.Pointcut;

public class CommonJoinPointConfi 
{
	@Pointcut("execution(* in.sal.spring.aop.spring_aop.data.*.*(..))")
	public void dataLayerExecution() {}
	
	@Pointcut("execution(* in.sal.spring.aop.spring_aop.business.*.*(..))")
	public void businessLayerExecution() {}
	
	@Pointcut("dataLayerExecution() && businessLayerExecution()")
	public void allLayerExecution(){}
	
	@Pointcut("bean(*dao*)")
	public void beanContainingDao(){}
	
	@Pointcut("within(in.sal.spring.aop.spring_aop.data..*)")
	public void dataLayerExecutionWithWithin(){}

	@Pointcut("@annotation(in.sal.spring.aop.spring_aop.aspect.TrackTime)")
	public void trackTimeAnnotation(){}
}
