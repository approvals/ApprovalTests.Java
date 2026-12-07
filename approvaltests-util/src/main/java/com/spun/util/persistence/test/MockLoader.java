package com.spun.util.persistence.test;

import com.spun.util.persistence.Loader;

public class MockLoader<T> implements Loader<T>
{
  private T item;
  public MockLoader(T item)
  {
    this.item = item;
  }

  @Override
  public T load()
  {
    return item;
  }
}
