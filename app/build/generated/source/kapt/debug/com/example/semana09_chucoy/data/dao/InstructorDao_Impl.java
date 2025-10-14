package com.example.semana09_chucoy.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.semana09_chucoy.data.model.Instructor;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class InstructorDao_Impl implements InstructorDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Instructor> __insertionAdapterOfInstructor;

  private final EntityDeletionOrUpdateAdapter<Instructor> __deletionAdapterOfInstructor;

  private final EntityDeletionOrUpdateAdapter<Instructor> __updateAdapterOfInstructor;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public InstructorDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfInstructor = new EntityInsertionAdapter<Instructor>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `instructor` (`codigo`,`apellido`,`nombre`,`horasDictadas`,`pagoPorHora`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Instructor entity) {
        statement.bindLong(1, entity.getCodigo());
        if (entity.getApellido() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getApellido());
        }
        if (entity.getNombre() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getNombre());
        }
        statement.bindLong(4, entity.getHorasDictadas());
        statement.bindDouble(5, entity.getPagoPorHora());
      }
    };
    this.__deletionAdapterOfInstructor = new EntityDeletionOrUpdateAdapter<Instructor>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `instructor` WHERE `codigo` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Instructor entity) {
        statement.bindLong(1, entity.getCodigo());
      }
    };
    this.__updateAdapterOfInstructor = new EntityDeletionOrUpdateAdapter<Instructor>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `instructor` SET `codigo` = ?,`apellido` = ?,`nombre` = ?,`horasDictadas` = ?,`pagoPorHora` = ? WHERE `codigo` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Instructor entity) {
        statement.bindLong(1, entity.getCodigo());
        if (entity.getApellido() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getApellido());
        }
        if (entity.getNombre() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getNombre());
        }
        statement.bindLong(4, entity.getHorasDictadas());
        statement.bindDouble(5, entity.getPagoPorHora());
        statement.bindLong(6, entity.getCodigo());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM instructor";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final Instructor instructor, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfInstructor.insertAndReturnId(instructor);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Instructor instructor, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfInstructor.handle(instructor);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Instructor instructor, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfInstructor.handle(instructor);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAll.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Instructor>> getAllInstructors() {
    final String _sql = "SELECT * FROM instructor ORDER BY apellido ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"instructor"}, new Callable<List<Instructor>>() {
      @Override
      @NonNull
      public List<Instructor> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCodigo = CursorUtil.getColumnIndexOrThrow(_cursor, "codigo");
          final int _cursorIndexOfApellido = CursorUtil.getColumnIndexOrThrow(_cursor, "apellido");
          final int _cursorIndexOfNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre");
          final int _cursorIndexOfHorasDictadas = CursorUtil.getColumnIndexOrThrow(_cursor, "horasDictadas");
          final int _cursorIndexOfPagoPorHora = CursorUtil.getColumnIndexOrThrow(_cursor, "pagoPorHora");
          final List<Instructor> _result = new ArrayList<Instructor>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Instructor _item;
            final int _tmpCodigo;
            _tmpCodigo = _cursor.getInt(_cursorIndexOfCodigo);
            final String _tmpApellido;
            if (_cursor.isNull(_cursorIndexOfApellido)) {
              _tmpApellido = null;
            } else {
              _tmpApellido = _cursor.getString(_cursorIndexOfApellido);
            }
            final String _tmpNombre;
            if (_cursor.isNull(_cursorIndexOfNombre)) {
              _tmpNombre = null;
            } else {
              _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            }
            final int _tmpHorasDictadas;
            _tmpHorasDictadas = _cursor.getInt(_cursorIndexOfHorasDictadas);
            final double _tmpPagoPorHora;
            _tmpPagoPorHora = _cursor.getDouble(_cursorIndexOfPagoPorHora);
            _item = new Instructor(_tmpCodigo,_tmpApellido,_tmpNombre,_tmpHorasDictadas,_tmpPagoPorHora);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
