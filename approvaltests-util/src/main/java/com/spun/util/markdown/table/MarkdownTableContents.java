package com.spun.util.markdown.table;

import com.spun.util.StringUtils;

public class MarkdownTableContents implements MarkdownTableElement, Resizable
{
  private String         contents;
  private int            padUntil;
  private MarkdownColumn columnProperties = MarkdownColumn.DEFAULT;
  public MarkdownTableContents(String contents)
  {
    this.contents = escapeMarkdown(contents);
  }

  private String escapeMarkdown(String contents)
  {
    return contents.replaceAll("\\|", "\\\\|");
  }

  @Override
  public String toString()
  {
    String c;
    if (columnProperties == MarkdownColumn.RIGHT_JUSTIFIED)
    {
      c = StringUtils.padLeft(contents, padUntil);
    }
    else if (columnProperties == MarkdownColumn.LEFT_JUSTIFIED)
    {
      c = StringUtils.padRight(contents, padUntil);
    }
    else
    {
      c = StringUtils.pad(contents, padUntil);
    }
    return " " + c + " ";
  }

  @Override
  public int getLength()
  {
    return contents.length();
  }

  @Override
  public void setPadding(int length)
  {
    padUntil = length;
  }

  @Override
  public void setJustification(MarkdownColumn columnProperties)
  {
    this.columnProperties = columnProperties;
  }
}
