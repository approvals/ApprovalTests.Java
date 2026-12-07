package com.spun.util;

public interface QuietAutoCloseable extends AutoCloseable
{
  @Override
  void close();
}
