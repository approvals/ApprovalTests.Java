package org.approvaltests;

import com.spun.util.ObjectUtils;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class VerifyResultSetTest
{
  @Test
  void verifyResultSet() throws SQLException
  {
    Statement statement = createStatement(
        new String[][]{{"id", "name", "city"}, {"1", "Ada", "London"}, {"2", "Grace", "New York"}});
    // begin-snippet: verify_result_set
    ResultSet rs = statement.executeQuery("SELECT id, name, city FROM people");
    SqlApprovals.verify(rs);
    // end-snippet
  }

  private Statement createStatement(String[][] data)
  {
    try
    {
      ResultSet rs = EasyMock.createMock(ResultSet.class);
      ResultSetMetaData metaData = EasyMock.createMock(ResultSetMetaData.class);
      EasyMock.expect(rs.getMetaData()).andReturn(metaData).anyTimes();
      EasyMock.expect(metaData.getColumnCount()).andReturn(data[0].length).anyTimes();
      for (int i = 0; i < data[0].length; i++)
      {
        EasyMock.expect(metaData.getColumnName(i + 1)).andReturn(data[0][i]).anyTimes();
      }
      for (int i = 1; i < data.length; i++)
      {
        EasyMock.expect(rs.next()).andReturn(true);
        for (int j = 0; j < data[i].length; j++)
        {
          EasyMock.expect(rs.getString(j + 1)).andReturn(data[i][j]);
        }
      }
      EasyMock.expect(rs.next()).andReturn(false);
      Statement statement = EasyMock.createMock(Statement.class);
      EasyMock.expect(statement.executeQuery(EasyMock.anyString())).andReturn(rs);
      EasyMock.replay(rs, metaData, statement);
      return statement;
    }
    catch (SQLException e)
    {
      throw ObjectUtils.throwAsError(e);
    }
  }
}
