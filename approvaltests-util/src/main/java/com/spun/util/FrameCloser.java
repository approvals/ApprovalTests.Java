package com.spun.util;

public class FrameCloser extends java.awt.event.WindowAdapter
{
  @Override
  public void windowClosing(java.awt.event.WindowEvent e)
  {
    e.getWindow().dispose();
  }

  @Override
  public void windowClosed(java.awt.event.WindowEvent e)
  {
    System.exit(0);
  }
}