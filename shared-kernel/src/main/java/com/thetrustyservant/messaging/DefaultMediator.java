package com.thetrustyservant.messaging;

import com.thetrustyservant.core.Result;

public final class DefaultMediator implements Mediator {

    private final HandlerResolver resolver;

    public DefaultMediator(HandlerResolver resolver) {
        this.resolver = resolver;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <TResponse> Result<TResponse> send(
        Query<TResponse> query
    ) {

        QueryHandler<Query<TResponse>, TResponse> handler =
            (QueryHandler<Query<TResponse>, TResponse>)
                resolver.resolveQueryHandler(query.getClass());

        return handler.handle(query);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <TResponse> Result<TResponse> send(
        Command<TResponse> command
    ) {

        CommandHandler<Command<TResponse>, TResponse> handler =
            (CommandHandler<Command<TResponse>, TResponse>)
                resolver.resolveCommandHandler(command.getClass());

        return handler.handle(command);
    }
}