package org.approvaltests.utils;

import org.junit.platform.launcher.LauncherSession;
import org.junit.platform.launcher.LauncherSessionListener;

import java.util.TimeZone;

/**
 * The JDK initializes the default time zone lazily, and that initialization can overwrite a concurrent
 * {@link TimeZone#setDefault}. Initializing it before the parallel tests start keeps {@link WithTimeZone} reliable.
 */
public class DefaultTimeZoneInitializer implements LauncherSessionListener
{
  @Override
  public void launcherSessionOpened(LauncherSession session)
  {
    TimeZone.getDefault();
  }
}
