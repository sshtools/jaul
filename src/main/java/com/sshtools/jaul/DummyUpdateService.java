package com.sshtools.jaul;

import java.io.IOException;
import java.util.concurrent.ScheduledFuture;
import java.util.function.Function;
import java.util.function.Supplier;

import com.sshtools.jaul.DummyUpdater.DummyUpdaterBuilder;


public class DummyUpdateService extends AbstractUpdateService {

	private final Supplier<DummyUpdaterBuilder> builder;

	@Deprecated
	public DummyUpdateService(UpdateableAppContext context, DummyUpdaterBuilder builder, String currentVersion, Function<Long, ScheduledFuture<?>> checkScheduler) {
		this(context, () -> builder, checkScheduler);
	}
	
	public DummyUpdateService(UpdateableAppContext context, Supplier<DummyUpdaterBuilder> builder, Function<Long, ScheduledFuture<?>> checkScheduler) {
		super(context, checkScheduler);
		this.builder = builder;
	}

	@Override
	public String doUpdate(boolean check) throws IOException {
		DummyUpdaterBuilder bldr = builder.get();
		var dummyUpdater = bldr.
				withCheckOnly(check).
				build();
		return dummyUpdater.call();
	}

}
