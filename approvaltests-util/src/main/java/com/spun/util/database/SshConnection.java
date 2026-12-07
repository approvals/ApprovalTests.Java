package com.spun.util.database;

import com.spun.util.ObjectUtils;
import com.sshtools.j2ssh.SshClient;

import java.sql.Array;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.NClob;
import java.sql.PreparedStatement;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Savepoint;
import java.sql.Statement;
import java.sql.Struct;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Executor;

public class SshConnection implements Connection
{
  private Connection con;
  private SshClient  ssh;
  private void closeSsh()
  {
    ssh.disconnect();
    ssh = null;
  }

  public SshConnection(SshClient ssh, Connection connection)
  {
    this.ssh = ssh;
    this.con = connection;
  }

  @Override
  public int getHoldability()
  {
    return ObjectUtils.throwAsError(() -> con.getHoldability());
  }

  @Override
  public int getTransactionIsolation()
  {
    return ObjectUtils.throwAsError(() -> con.getTransactionIsolation());
  }

  @Override
  public void clearWarnings()
  {
    ObjectUtils.throwAsError(() -> con.clearWarnings());
  }

  @Override
  public void close()
  {
    if (con != null)
    {
      ObjectUtils.throwAsError(() -> con.close());
      closeSsh();
      con = null;
    }
  }

  @Override
  public void commit()
  {
    ObjectUtils.throwAsError(() -> con.commit());
  }

  @Override
  public void rollback()
  {
    ObjectUtils.throwAsError(() -> con.rollback());
  }

  @Override
  public boolean getAutoCommit()
  {
    return ObjectUtils.throwAsError(() -> con.getAutoCommit());
  }

  @Override
  public boolean isClosed()
  {
    return ObjectUtils.throwAsError(() -> con.isClosed());
  }

  @Override
  public boolean isReadOnly()
  {
    return ObjectUtils.throwAsError(() -> con.isReadOnly());
  }

  @Override
  public void setHoldability(int holdability)
  {
    ObjectUtils.throwAsError(() -> con.setHoldability(holdability));
  }

  @Override
  public void setTransactionIsolation(int level)
  {
    ObjectUtils.throwAsError(() -> con.setTransactionIsolation(level));
  }

  @Override
  public void setAutoCommit(boolean autoCommit)
  {
    ObjectUtils.throwAsError(() -> con.setAutoCommit(autoCommit));
  }

  @Override
  public void setReadOnly(boolean readOnly)
  {
    ObjectUtils.throwAsError(() -> con.setReadOnly(readOnly));
  }

  @Override
  public String getCatalog()
  {
    return ObjectUtils.throwAsError(() -> con.getCatalog());
  }

  @Override
  public void setCatalog(String catalog)
  {
    ObjectUtils.throwAsError(() -> con.setCatalog(catalog));
  }

  @Override
  public DatabaseMetaData getMetaData()
  {
    return ObjectUtils.throwAsError(() -> con.getMetaData());
  }

  @Override
  public SQLWarning getWarnings()
  {
    return ObjectUtils.throwAsError(() -> con.getWarnings());
  }

  @Override
  public Savepoint setSavepoint()
  {
    return ObjectUtils.throwAsError(() -> con.setSavepoint());
  }

  @Override
  public void releaseSavepoint(Savepoint savepoint)
  {
    ObjectUtils.throwAsError(() -> con.releaseSavepoint(savepoint));
  }

  @Override
  public void rollback(Savepoint savepoint)
  {
    ObjectUtils.throwAsError(() -> con.rollback(savepoint));
  }

  @Override
  public Statement createStatement()
  {
    return ObjectUtils.throwAsError(() -> con.createStatement());
  }

  @Override
  public Statement createStatement(int resultSetType, int resultSetConcurrency)
  {
    return ObjectUtils.throwAsError(() -> con.createStatement(resultSetType, resultSetConcurrency));
  }

  @Override
  public Statement createStatement(int resultSetType, int resultSetConcurrency, int resultSetHoldability)
  {
    return ObjectUtils
        .throwAsError(() -> con.createStatement(resultSetType, resultSetConcurrency, resultSetHoldability));
  }

  @Override
  public Map<String, Class<?>> getTypeMap()
  {
    return ObjectUtils.throwAsError(() -> con.getTypeMap());
  }

  @Override
  public void setTypeMap(Map<String, Class<?>> arg0)
  {
    ObjectUtils.throwAsError(() -> con.setTypeMap(arg0));
  }

  @Override
  public String nativeSQL(String sql)
  {
    return ObjectUtils.throwAsError(() -> con.nativeSQL(sql));
  }

  @Override
  public CallableStatement prepareCall(String sql)
  {
    return ObjectUtils.throwAsError(() -> con.prepareCall(sql));
  }

  @Override
  public CallableStatement prepareCall(String sql, int resultSetType, int resultSetConcurrency)
  {
    return ObjectUtils.throwAsError(() -> con.prepareCall(sql, resultSetType, resultSetConcurrency));
  }

  @Override
  public CallableStatement prepareCall(String sql, int resultSetType, int resultSetConcurrency,
      int resultSetHoldability)
  {
    return ObjectUtils
        .throwAsError(() -> con.prepareCall(sql, resultSetType, resultSetConcurrency, resultSetHoldability));
  }

  @Override
  public PreparedStatement prepareStatement(String sql)
  {
    return ObjectUtils.throwAsError(() -> con.prepareStatement(sql));
  }

  @Override
  public PreparedStatement prepareStatement(String sql, int autoGeneratedKeys)
  {
    return ObjectUtils.throwAsError(() -> con.prepareStatement(sql, autoGeneratedKeys));
  }

  @Override
  public PreparedStatement prepareStatement(String sql, int resultSetType, int resultSetConcurrency)
  {
    return ObjectUtils.throwAsError(() -> con.prepareStatement(sql, resultSetType, resultSetConcurrency));
  }

  @Override
  public PreparedStatement prepareStatement(String sql, int resultSetType, int resultSetConcurrency,
      int resultSetHoldability)
  {
    return ObjectUtils
        .throwAsError(() -> con.prepareStatement(sql, resultSetType, resultSetConcurrency, resultSetHoldability));
  }

  @Override
  public PreparedStatement prepareStatement(String sql, int[] columnIndexes)
  {
    return ObjectUtils.throwAsError(() -> con.prepareStatement(sql, columnIndexes));
  }

  @Override
  public Savepoint setSavepoint(String name)
  {
    return ObjectUtils.throwAsError(() -> con.setSavepoint(name));
  }

  @Override
  public PreparedStatement prepareStatement(String sql, String[] columnNames)
  {
    return ObjectUtils.throwAsError(() -> con.prepareStatement(sql, columnNames));
  }

  protected void finalize()
  {
    ObjectUtils.throwAsError(() -> super.finalize());
    close();
  }

  @Override
  public Array createArrayOf(String arg0, Object[] arg1)
  {
    return ObjectUtils.throwAsError(() -> con.createArrayOf(arg0, arg1));
  }

  @Override
  public Blob createBlob()
  {
    return ObjectUtils.throwAsError(() -> con.createBlob());
  }

  @Override
  public Clob createClob()
  {
    return ObjectUtils.throwAsError(() -> con.createClob());
  }

  @Override
  public NClob createNClob()
  {
    return ObjectUtils.throwAsError(() -> con.createNClob());
  }

  @Override
  public SQLXML createSQLXML()
  {
    return ObjectUtils.throwAsError(() -> con.createSQLXML());
  }

  @Override
  public Struct createStruct(String arg0, Object[] arg1)
  {
    return ObjectUtils.throwAsError(() -> con.createStruct(arg0, arg1));
  }

  @Override
  public Properties getClientInfo()
  {
    return ObjectUtils.throwAsError(() -> con.getClientInfo());
  }

  @Override
  public String getClientInfo(String arg0)
  {
    return ObjectUtils.throwAsError(() -> con.getClientInfo(arg0));
  }

  @Override
  public boolean isValid(int arg0)
  {
    return ObjectUtils.throwAsError(() -> con.isValid(arg0));
  }

  @Override
  public void setClientInfo(Properties arg0)
  {
    ObjectUtils.throwAsError(() -> con.setClientInfo(arg0));
  }

  @Override
  public void setClientInfo(String arg0, String arg1)
  {
    ObjectUtils.throwAsError(() -> con.setClientInfo(arg0, arg1));
  }

  @Override
  public boolean isWrapperFor(Class<?> arg0)
  {
    return ObjectUtils.throwAsError(() -> con.isWrapperFor(arg0));
  }

  @Override
  public <T> T unwrap(Class<T> arg0)
  {
    return ObjectUtils.throwAsError(() -> con.unwrap(arg0));
  }

  @Override
  public void abort(Executor executor)
  {
  }

  @Override
  public int getNetworkTimeout()
  {
    return 0;
  }

  @Override
  public String getSchema()
  {
    return null;
  }

  @Override
  public void setNetworkTimeout(Executor executor, int milliseconds)
  {
  }

  @Override
  public void setSchema(String schema)
  {
  }
}
