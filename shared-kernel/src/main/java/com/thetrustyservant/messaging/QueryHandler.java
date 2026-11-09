package com.thetrustyservant.messaging;

import com.thetrustyservant.core.*;

public interface QueryHandler<Query, Response> {
	<Response> Result<Response> handle(Query query, CancellationToken cancellationToken);
}
