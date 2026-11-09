package com.thetrustyservant.messaging;

import com.thetrustyservant.core.*;

public interface CommandHandler<Command, Response> {

	<Response> Result<Response> handle(Command command, CancellationToken cancellationToken);
}
