package com.example.remed_pam.modeldata;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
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
public final class BukuDao_Impl implements BukuDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Buku> __insertionAdapterOfBuku;

  private final EntityDeletionOrUpdateAdapter<Buku> __updateAdapterOfBuku;

  private final SharedSQLiteStatement __preparedStmtOfSoftDeleteByKategori;

  private final SharedSQLiteStatement __preparedStmtOfLepasKategori;

  private final SharedSQLiteStatement __preparedStmtOfSoftDeleteById;

  public BukuDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBuku = new EntityInsertionAdapter<Buku>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `buku` (`id`,`judul`,`tahun`,`kategoriId`,`createdAt`,`updatedAt`,`deletedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Buku entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getJudul());
        statement.bindLong(3, entity.getTahun());
        if (entity.getKategoriId() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getKategoriId());
        }
        statement.bindLong(5, entity.getCreatedAt());
        statement.bindLong(6, entity.getUpdatedAt());
        if (entity.getDeletedAt() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getDeletedAt());
        }
      }
    };
    this.__updateAdapterOfBuku = new EntityDeletionOrUpdateAdapter<Buku>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `buku` SET `id` = ?,`judul` = ?,`tahun` = ?,`kategoriId` = ?,`createdAt` = ?,`updatedAt` = ?,`deletedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Buku entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getJudul());
        statement.bindLong(3, entity.getTahun());
        if (entity.getKategoriId() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getKategoriId());
        }
        statement.bindLong(5, entity.getCreatedAt());
        statement.bindLong(6, entity.getUpdatedAt());
        if (entity.getDeletedAt() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getDeletedAt());
        }
        statement.bindLong(8, entity.getId());
      }
    };
    this.__preparedStmtOfSoftDeleteByKategori = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "\n"
                + "        UPDATE buku \n"
                + "        SET deletedAt = ? \n"
                + "        WHERE kategoriId = ?\n"
                + "    ";
        return _query;
      }
    };
    this.__preparedStmtOfLepasKategori = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "\n"
                + "        UPDATE buku \n"
                + "        SET kategoriId = NULL \n"
                + "        WHERE kategoriId = ?\n"
                + "    ";
        return _query;
      }
    };
    this.__preparedStmtOfSoftDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "\n"
                + "        UPDATE buku \n"
                + "        SET deletedAt = ? \n"
                + "        WHERE id = ?\n"
                + "    ";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final Buku buku, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfBuku.insertAndReturnId(buku);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Buku buku, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfBuku.handle(buku);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object softDeleteByKategori(final int katId, final long time,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSoftDeleteByKategori.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, time);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, katId);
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
  public Object lepasKategori(final int katId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfLepasKategori.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, katId);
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
          __preparedStmtOfLepasKategori.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object softDeleteById(final int id, final long time,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSoftDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, time);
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
  public Flow<List<Buku>> getAll() {
    final String _sql = "SELECT * FROM buku WHERE deletedAt IS NULL";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"buku"}, new Callable<List<Buku>>() {
      @Override
      @NonNull
      public List<Buku> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfJudul = CursorUtil.getColumnIndexOrThrow(_cursor, "judul");
          final int _cursorIndexOfTahun = CursorUtil.getColumnIndexOrThrow(_cursor, "tahun");
          final int _cursorIndexOfKategoriId = CursorUtil.getColumnIndexOrThrow(_cursor, "kategoriId");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<Buku> _result = new ArrayList<Buku>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Buku _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpJudul;
            _tmpJudul = _cursor.getString(_cursorIndexOfJudul);
            final int _tmpTahun;
            _tmpTahun = _cursor.getInt(_cursorIndexOfTahun);
            final Integer _tmpKategoriId;
            if (_cursor.isNull(_cursorIndexOfKategoriId)) {
              _tmpKategoriId = null;
            } else {
              _tmpKategoriId = _cursor.getInt(_cursorIndexOfKategoriId);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final Long _tmpDeletedAt;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmpDeletedAt = null;
            } else {
              _tmpDeletedAt = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _item = new Buku(_tmpId,_tmpJudul,_tmpTahun,_tmpKategoriId,_tmpCreatedAt,_tmpUpdatedAt,_tmpDeletedAt);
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

  @Override
  public Flow<Buku> getById(final int id) {
    final String _sql = "\n"
            + "    SELECT * FROM buku \n"
            + "    WHERE id = ? \n"
            + "    AND deletedAt IS NULL\n";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"buku"}, new Callable<Buku>() {
      @Override
      @Nullable
      public Buku call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfJudul = CursorUtil.getColumnIndexOrThrow(_cursor, "judul");
          final int _cursorIndexOfTahun = CursorUtil.getColumnIndexOrThrow(_cursor, "tahun");
          final int _cursorIndexOfKategoriId = CursorUtil.getColumnIndexOrThrow(_cursor, "kategoriId");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final Buku _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpJudul;
            _tmpJudul = _cursor.getString(_cursorIndexOfJudul);
            final int _tmpTahun;
            _tmpTahun = _cursor.getInt(_cursorIndexOfTahun);
            final Integer _tmpKategoriId;
            if (_cursor.isNull(_cursorIndexOfKategoriId)) {
              _tmpKategoriId = null;
            } else {
              _tmpKategoriId = _cursor.getInt(_cursorIndexOfKategoriId);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final Long _tmpDeletedAt;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmpDeletedAt = null;
            } else {
              _tmpDeletedAt = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _result = new Buku(_tmpId,_tmpJudul,_tmpTahun,_tmpKategoriId,_tmpCreatedAt,_tmpUpdatedAt,_tmpDeletedAt);
          } else {
            _result = null;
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

  @Override
  public Object getOne(final int id, final Continuation<? super Buku> $completion) {
    final String _sql = "SELECT * FROM buku WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Buku>() {
      @Override
      @Nullable
      public Buku call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfJudul = CursorUtil.getColumnIndexOrThrow(_cursor, "judul");
          final int _cursorIndexOfTahun = CursorUtil.getColumnIndexOrThrow(_cursor, "tahun");
          final int _cursorIndexOfKategoriId = CursorUtil.getColumnIndexOrThrow(_cursor, "kategoriId");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final Buku _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpJudul;
            _tmpJudul = _cursor.getString(_cursorIndexOfJudul);
            final int _tmpTahun;
            _tmpTahun = _cursor.getInt(_cursorIndexOfTahun);
            final Integer _tmpKategoriId;
            if (_cursor.isNull(_cursorIndexOfKategoriId)) {
              _tmpKategoriId = null;
            } else {
              _tmpKategoriId = _cursor.getInt(_cursorIndexOfKategoriId);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final Long _tmpDeletedAt;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmpDeletedAt = null;
            } else {
              _tmpDeletedAt = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _result = new Buku(_tmpId,_tmpJudul,_tmpTahun,_tmpKategoriId,_tmpCreatedAt,_tmpUpdatedAt,_tmpDeletedAt);
          } else {
            _result = null;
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
  public Object getByKategoriIds(final List<Integer> kategoriIds,
      final Continuation<? super List<Buku>> $completion) {
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("\n");
    _stringBuilder.append("        SELECT * FROM buku ");
    _stringBuilder.append("\n");
    _stringBuilder.append("        WHERE kategoriId IN (");
    final int _inputSize = kategoriIds.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(") ");
    _stringBuilder.append("\n");
    _stringBuilder.append("        AND deletedAt IS NULL");
    _stringBuilder.append("\n");
    _stringBuilder.append("    ");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int _item : kategoriIds) {
      _statement.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Buku>>() {
      @Override
      @NonNull
      public List<Buku> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfJudul = CursorUtil.getColumnIndexOrThrow(_cursor, "judul");
          final int _cursorIndexOfTahun = CursorUtil.getColumnIndexOrThrow(_cursor, "tahun");
          final int _cursorIndexOfKategoriId = CursorUtil.getColumnIndexOrThrow(_cursor, "kategoriId");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<Buku> _result = new ArrayList<Buku>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Buku _item_1;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpJudul;
            _tmpJudul = _cursor.getString(_cursorIndexOfJudul);
            final int _tmpTahun;
            _tmpTahun = _cursor.getInt(_cursorIndexOfTahun);
            final Integer _tmpKategoriId;
            if (_cursor.isNull(_cursorIndexOfKategoriId)) {
              _tmpKategoriId = null;
            } else {
              _tmpKategoriId = _cursor.getInt(_cursorIndexOfKategoriId);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final Long _tmpDeletedAt;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmpDeletedAt = null;
            } else {
              _tmpDeletedAt = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _item_1 = new Buku(_tmpId,_tmpJudul,_tmpTahun,_tmpKategoriId,_tmpCreatedAt,_tmpUpdatedAt,_tmpDeletedAt);
            _result.add(_item_1);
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
