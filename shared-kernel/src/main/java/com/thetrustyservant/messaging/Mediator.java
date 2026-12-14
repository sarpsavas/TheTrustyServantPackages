package com.thetrustyservant.messaging;

import com.thetrustyservant.core.Result;

public interface Mediator {

	<TResponse> Result<TResponse> send(Query<TResponse> query);

	    <TResponse> Result<TResponse> send(Command<TResponse> command);
}
