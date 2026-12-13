package com.thetrustyservant.core;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

public abstract class LocalDateTimeProvider {
	public static LocalDateTime localDateTimeProvider()
	{
		return Instant.now().atZone(ZoneId.of("Europe/Istanbul")).toLocalDateTime();
	}
}
