package com.example.remed_pam.modeldata;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class DatabasePerpus_Impl extends DatabasePerpus {
  private volatile BukuDao _bukuDao;

  private volatile KategoriDao _kategoriDao;

  private volatile AuditLogDao _auditLogDao;

  private volatile BukuFisikDao _bukuFisikDao;

  private volatile PengarangDao _pengarangDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `buku` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `judul` TEXT NOT NULL, `tahun` INTEGER NOT NULL, `kategoriId` INTEGER, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `deletedAt` INTEGER)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_buku_kategoriId` ON `buku` (`kategoriId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `kategori` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nama` TEXT NOT NULL, `parentId` INTEGER, `deletedAt` INTEGER)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_kategori_parentId` ON `kategori` (`parentId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `audit_log` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tableName` TEXT NOT NULL, `recordId` INTEGER NOT NULL, `action` TEXT NOT NULL, `oldData` TEXT, `newData` TEXT, `waktu` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `buku_fisik` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `bukuId` INTEGER NOT NULL, `kodeInv` TEXT NOT NULL, `kondisi` TEXT NOT NULL, `statusPinjam` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `deletedAt` INTEGER, FOREIGN KEY(`bukuId`) REFERENCES `buku`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_buku_fisik_bukuId` ON `buku_fisik` (`bukuId`)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_buku_fisik_kodeInv` ON `buku_fisik` (`kodeInv`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `pengarang` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nama` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `deletedAt` INTEGER)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `buku_pengarang_cross_ref` (`bukuId` INTEGER NOT NULL, `pengarangId` INTEGER NOT NULL, PRIMARY KEY(`bukuId`, `pengarangId`))");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_buku_pengarang_cross_ref_pengarangId` ON `buku_pengarang_cross_ref` (`pengarangId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '3a27a458a4aa49f4cef4ec1311d59951')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `buku`");
        db.execSQL("DROP TABLE IF EXISTS `kategori`");
        db.execSQL("DROP TABLE IF EXISTS `audit_log`");
        db.execSQL("DROP TABLE IF EXISTS `buku_fisik`");
        db.execSQL("DROP TABLE IF EXISTS `pengarang`");
        db.execSQL("DROP TABLE IF EXISTS `buku_pengarang_cross_ref`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsBuku = new HashMap<String, TableInfo.Column>(7);
        _columnsBuku.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBuku.put("judul", new TableInfo.Column("judul", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBuku.put("tahun", new TableInfo.Column("tahun", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBuku.put("kategoriId", new TableInfo.Column("kategoriId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBuku.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBuku.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBuku.put("deletedAt", new TableInfo.Column("deletedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBuku = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBuku = new HashSet<TableInfo.Index>(1);
        _indicesBuku.add(new TableInfo.Index("index_buku_kategoriId", false, Arrays.asList("kategoriId"), Arrays.asList("ASC")));
        final TableInfo _infoBuku = new TableInfo("buku", _columnsBuku, _foreignKeysBuku, _indicesBuku);
        final TableInfo _existingBuku = TableInfo.read(db, "buku");
        if (!_infoBuku.equals(_existingBuku)) {
          return new RoomOpenHelper.ValidationResult(false, "buku(com.example.remed_pam.modeldata.Buku).\n"
                  + " Expected:\n" + _infoBuku + "\n"
                  + " Found:\n" + _existingBuku);
        }
        final HashMap<String, TableInfo.Column> _columnsKategori = new HashMap<String, TableInfo.Column>(4);
        _columnsKategori.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsKategori.put("nama", new TableInfo.Column("nama", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsKategori.put("parentId", new TableInfo.Column("parentId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsKategori.put("deletedAt", new TableInfo.Column("deletedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysKategori = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesKategori = new HashSet<TableInfo.Index>(1);
        _indicesKategori.add(new TableInfo.Index("index_kategori_parentId", false, Arrays.asList("parentId"), Arrays.asList("ASC")));
        final TableInfo _infoKategori = new TableInfo("kategori", _columnsKategori, _foreignKeysKategori, _indicesKategori);
        final TableInfo _existingKategori = TableInfo.read(db, "kategori");
        if (!_infoKategori.equals(_existingKategori)) {
          return new RoomOpenHelper.ValidationResult(false, "kategori(com.example.remed_pam.modeldata.Kategori).\n"
                  + " Expected:\n" + _infoKategori + "\n"
                  + " Found:\n" + _existingKategori);
        }
        final HashMap<String, TableInfo.Column> _columnsAuditLog = new HashMap<String, TableInfo.Column>(7);
        _columnsAuditLog.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAuditLog.put("tableName", new TableInfo.Column("tableName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAuditLog.put("recordId", new TableInfo.Column("recordId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAuditLog.put("action", new TableInfo.Column("action", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAuditLog.put("oldData", new TableInfo.Column("oldData", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAuditLog.put("newData", new TableInfo.Column("newData", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAuditLog.put("waktu", new TableInfo.Column("waktu", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAuditLog = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAuditLog = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAuditLog = new TableInfo("audit_log", _columnsAuditLog, _foreignKeysAuditLog, _indicesAuditLog);
        final TableInfo _existingAuditLog = TableInfo.read(db, "audit_log");
        if (!_infoAuditLog.equals(_existingAuditLog)) {
          return new RoomOpenHelper.ValidationResult(false, "audit_log(com.example.remed_pam.modeldata.AuditLog).\n"
                  + " Expected:\n" + _infoAuditLog + "\n"
                  + " Found:\n" + _existingAuditLog);
        }
        final HashMap<String, TableInfo.Column> _columnsBukuFisik = new HashMap<String, TableInfo.Column>(7);
        _columnsBukuFisik.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBukuFisik.put("bukuId", new TableInfo.Column("bukuId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBukuFisik.put("kodeInv", new TableInfo.Column("kodeInv", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBukuFisik.put("kondisi", new TableInfo.Column("kondisi", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBukuFisik.put("statusPinjam", new TableInfo.Column("statusPinjam", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBukuFisik.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBukuFisik.put("deletedAt", new TableInfo.Column("deletedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBukuFisik = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysBukuFisik.add(new TableInfo.ForeignKey("buku", "CASCADE", "NO ACTION", Arrays.asList("bukuId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesBukuFisik = new HashSet<TableInfo.Index>(2);
        _indicesBukuFisik.add(new TableInfo.Index("index_buku_fisik_bukuId", false, Arrays.asList("bukuId"), Arrays.asList("ASC")));
        _indicesBukuFisik.add(new TableInfo.Index("index_buku_fisik_kodeInv", true, Arrays.asList("kodeInv"), Arrays.asList("ASC")));
        final TableInfo _infoBukuFisik = new TableInfo("buku_fisik", _columnsBukuFisik, _foreignKeysBukuFisik, _indicesBukuFisik);
        final TableInfo _existingBukuFisik = TableInfo.read(db, "buku_fisik");
        if (!_infoBukuFisik.equals(_existingBukuFisik)) {
          return new RoomOpenHelper.ValidationResult(false, "buku_fisik(com.example.remed_pam.modeldata.BukuFisik).\n"
                  + " Expected:\n" + _infoBukuFisik + "\n"
                  + " Found:\n" + _existingBukuFisik);
        }
        final HashMap<String, TableInfo.Column> _columnsPengarang = new HashMap<String, TableInfo.Column>(4);
        _columnsPengarang.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPengarang.put("nama", new TableInfo.Column("nama", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPengarang.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPengarang.put("deletedAt", new TableInfo.Column("deletedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPengarang = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPengarang = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPengarang = new TableInfo("pengarang", _columnsPengarang, _foreignKeysPengarang, _indicesPengarang);
        final TableInfo _existingPengarang = TableInfo.read(db, "pengarang");
        if (!_infoPengarang.equals(_existingPengarang)) {
          return new RoomOpenHelper.ValidationResult(false, "pengarang(com.example.remed_pam.modeldata.Pengarang).\n"
                  + " Expected:\n" + _infoPengarang + "\n"
                  + " Found:\n" + _existingPengarang);
        }
        final HashMap<String, TableInfo.Column> _columnsBukuPengarangCrossRef = new HashMap<String, TableInfo.Column>(2);
        _columnsBukuPengarangCrossRef.put("bukuId", new TableInfo.Column("bukuId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBukuPengarangCrossRef.put("pengarangId", new TableInfo.Column("pengarangId", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBukuPengarangCrossRef = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBukuPengarangCrossRef = new HashSet<TableInfo.Index>(1);
        _indicesBukuPengarangCrossRef.add(new TableInfo.Index("index_buku_pengarang_cross_ref_pengarangId", false, Arrays.asList("pengarangId"), Arrays.asList("ASC")));
        final TableInfo _infoBukuPengarangCrossRef = new TableInfo("buku_pengarang_cross_ref", _columnsBukuPengarangCrossRef, _foreignKeysBukuPengarangCrossRef, _indicesBukuPengarangCrossRef);
        final TableInfo _existingBukuPengarangCrossRef = TableInfo.read(db, "buku_pengarang_cross_ref");
        if (!_infoBukuPengarangCrossRef.equals(_existingBukuPengarangCrossRef)) {
          return new RoomOpenHelper.ValidationResult(false, "buku_pengarang_cross_ref(com.example.remed_pam.modeldata.BukuPengarangCrossRef).\n"
                  + " Expected:\n" + _infoBukuPengarangCrossRef + "\n"
                  + " Found:\n" + _existingBukuPengarangCrossRef);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "3a27a458a4aa49f4cef4ec1311d59951", "558864d98008b2245131c84a757cacab");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "buku","kategori","audit_log","buku_fisik","pengarang","buku_pengarang_cross_ref");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `buku`");
      _db.execSQL("DELETE FROM `kategori`");
      _db.execSQL("DELETE FROM `audit_log`");
      _db.execSQL("DELETE FROM `buku_fisik`");
      _db.execSQL("DELETE FROM `pengarang`");
      _db.execSQL("DELETE FROM `buku_pengarang_cross_ref`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(BukuDao.class, BukuDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(KategoriDao.class, KategoriDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AuditLogDao.class, AuditLogDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BukuFisikDao.class, BukuFisikDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PengarangDao.class, PengarangDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public BukuDao bukuDao() {
    if (_bukuDao != null) {
      return _bukuDao;
    } else {
      synchronized(this) {
        if(_bukuDao == null) {
          _bukuDao = new BukuDao_Impl(this);
        }
        return _bukuDao;
      }
    }
  }

  @Override
  public KategoriDao kategoriDao() {
    if (_kategoriDao != null) {
      return _kategoriDao;
    } else {
      synchronized(this) {
        if(_kategoriDao == null) {
          _kategoriDao = new KategoriDao_Impl(this);
        }
        return _kategoriDao;
      }
    }
  }

  @Override
  public AuditLogDao auditDao() {
    if (_auditLogDao != null) {
      return _auditLogDao;
    } else {
      synchronized(this) {
        if(_auditLogDao == null) {
          _auditLogDao = new AuditLogDao_Impl(this);
        }
        return _auditLogDao;
      }
    }
  }

  @Override
  public BukuFisikDao bukuFisikDao() {
    if (_bukuFisikDao != null) {
      return _bukuFisikDao;
    } else {
      synchronized(this) {
        if(_bukuFisikDao == null) {
          _bukuFisikDao = new BukuFisikDao_Impl(this);
        }
        return _bukuFisikDao;
      }
    }
  }

  @Override
  public PengarangDao pengarangDao() {
    if (_pengarangDao != null) {
      return _pengarangDao;
    } else {
      synchronized(this) {
        if(_pengarangDao == null) {
          _pengarangDao = new PengarangDao_Impl(this);
        }
        return _pengarangDao;
      }
    }
  }
}
