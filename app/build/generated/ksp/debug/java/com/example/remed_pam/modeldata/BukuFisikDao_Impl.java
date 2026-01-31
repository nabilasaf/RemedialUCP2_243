package com.example.remed_pam.modeldata;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class BukuFisikDao_Impl implements BukuFisikDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<BukuFisik> __insertionAdapterOfBukuFisik;

  private final SharedSQLiteStatement __preparedStmtOfSoftDeleteByKategori;

  private final SharedSQLiteStatement __preparedStmtOfSoftDeleteById;

  public BukuFisikDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBukuFisik = new EntityInsertionAdapter<BukuFisik>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `buku_fisik` (`id`,`bukuId`,`kodeInv`,`kondisi`,`statusPinjam`,`createdAt`,`deletedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final BukuFisik entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getBukuId());
        statement.bindString(3, entity.getKodeInv());
        statement.bindString(4, entity.getKondisi());
        final int _tmp = entity.getStatusPinjam() ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindLong(6, entity.getCreatedAt());
        if (entity.getDeletedAt() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getDeletedAt());
        }
      }
    };
    this.__preparedStmtOfSoftDeleteByKategori = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "\n"
                + "        UPDATE buku_fisik SET deletedAt = ? \n"
                + "        WHERE bukuId IN (SELECT id FROM buku WHERE kategoriId = ?)\n"
                + "    ";
        return _query;
      }
    };
    this.__preparedStmtOfSoftDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE buku_fisik SET deletedAt = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final BukuFisik bukuFisik, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfBukuFisik.insert(bukuFisik);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object softDeleteByKategori(final int kategoriId, final long timestamp,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSoftDeleteByKategori.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, timestamp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, kategoriId);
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
          __preparedStmtOfSoftDeleteByKategori.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object softDeleteById(final int id, final long timestamp,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSoftDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, timestamp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfSoftDeleteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getByBukuId(final int bukuId,
      final Continuation<? super List<BukuFisik>> $completion) {
    final String _sql = "SELECT * FROM buku_fisik WHERE bukuId = ? AND deletedAt IS NULL";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, bukuId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<BukuFisik>>() {
      @Override
      @NonNull
      public List<BukuFisik> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBukuId = CursorUtil.getColumnIndexOrThrow(_cursor, "bukuId");
          final int _cursorIndexOfKodeInv = CursorUtil.getColumnIndexOrThrow(_cursor, "kodeInv");
          final int _cursorIndexOfKondisi = CursorUtil.getColumnIndexOrThrow(_cursor, "kondisi");
          final int _cursorIndexOfStatusPinjam = CursorUtil.getColumnIndexOrThrow(_cursor, "statusPinjam");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<BukuFisik> _result = new ArrayList<BukuFisik>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final BukuFisik _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpBukuId;
            _tmpBukuId = _cursor.getInt(_cursorIndexOfBukuId);
            final String _tmpKodeInv;
            _tmpKodeInv = _cursor.getString(_cursorIndexOfKodeInv);
            final String _tmpKondisi;
            _tmpKondisi = _cursor.getString(_cursorIndexOfKondisi);
            final boolean _tmpStatusPinjam;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfStatusPinjam);
            _tmpStatusPinjam = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpDeletedAt;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmpDeletedAt = null;
            } else {
              _tmpDeletedAt = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _item = new BukuFisik(_tmpId,_tmpBukuId,_tmpKodeInv,_tmpKondisi,_tmpStatusPinjam,_tmpCreatedAt,_tmpDeletedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object countDipinjam(final int bukuId, final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM buku_fisik WHERE bukuId = ? AND statusPinjam = 1 AND deletedAt IS NULL";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, bukuId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object countDipinjamByKategori(final int kategoriId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "\n"
            + "        SELECT COUNT(*) FROM buku_fisik \n"
            + "        INNER JOIN buku ON buku_fisik.bukuId = buku.id \n"
            + "        WHERE buku.kategoriId = ? AND buku_fisik.statusPinjam = 1 AND buku_fisik.deletedAt IS NULL\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, kategoriId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
