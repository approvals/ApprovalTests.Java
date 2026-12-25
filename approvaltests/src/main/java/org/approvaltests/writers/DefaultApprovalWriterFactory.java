package org.approvaltests.writers;

import com.spun.util.Tuple;
import org.lambda.functions.Function1;
import org.lambda.query.Query;

import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class DefaultApprovalWriterFactory
{
  private static final List<Tuple<Function1<Object, Boolean>, ApprovalWriterFactory>> factories = new CopyOnWriteArrayList<>();
  static
  {
    addDefault(o -> o instanceof File, (c, o) -> new FileApprovalWriter((File) c));
  }
  public static ApprovalWriterFactory getDefaultFactory()
  {
    return (c, o) -> {
      Tuple<Function1<Object, Boolean>, ApprovalWriterFactory> first = Query
          .first(factories, t -> t.getFirst().call(c));
      if (first != null)
      {
        return first.getSecond().create(c, o);
      }
      else
      {
        return ApprovalTextWriter.getFactory().create(c, o);
      }
    };
  }

  public static void addDefault(Function1<Object, Boolean> isValidFor, ApprovalWriterFactory factory)
  {
    factories.add(0, new Tuple<>(isValidFor, factory));
  }
}
