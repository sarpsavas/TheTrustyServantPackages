package com.thetrustyservant.messaging;

public interface HandlerResolver {
	
	QueryHandler<?, ?> resolveQueryHandler(Class<?> queryType);

	CommandHandler<?, ?> resolveCommandHandler(Class<?> commandType);
}
