package com.thetrustyservant.messaging;

import com.thetrustyservant.core.*;

public interface CommandHandler<Command, Response> {

	Result<Response> handle(Command command);
}
