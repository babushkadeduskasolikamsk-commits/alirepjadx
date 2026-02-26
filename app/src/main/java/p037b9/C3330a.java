package p037b9;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.p060db.annotation.Column;
import com.alibaba.analytics.core.p060db.annotation.Ingore;
import com.alibaba.analytics.core.p060db.annotation.TableName;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p326j9.AbstractC17461k;
import p773y8.C23156d;

/* renamed from: b9.a */
/* loaded from: classes4.dex */
public class C3330a {

    /* renamed from: b */
    public C3333d f11831b;

    /* renamed from: c */
    public String f11832c;

    /* renamed from: a */
    public HashMap f11830a = new HashMap();

    /* renamed from: d */
    public HashMap f11833d = new HashMap();

    /* renamed from: e */
    public HashMap f11834e = new HashMap();

    /* renamed from: f */
    public HashMap f11835f = new HashMap();

    public C3330a(Context context, String str) {
        this.f11831b = new C3333d(context, str);
        this.f11832c = str;
    }

    /* renamed from: a */
    public final SQLiteDatabase m15062a(Class cls, String str) throws SecurityException, SQLException {
        SQLiteDatabase writableDatabase = this.f11831b.getWritableDatabase();
        Boolean bool = Boolean.TRUE;
        if (this.f11830a.get(str) == null || !((Boolean) this.f11830a.get(str)).booleanValue()) {
            bool = Boolean.FALSE;
        }
        if (cls != null && !bool.booleanValue() && writableDatabase != null) {
            List listM15071j = m15071j(cls);
            ArrayList arrayList = new ArrayList();
            String str2 = " SELECT * FROM " + str + " LIMIT 0";
            int i11 = 0;
            if (listM15071j != null) {
                Cursor cursorRawQuery = null;
                try {
                    cursorRawQuery = writableDatabase.rawQuery(str2, null);
                } catch (Exception unused) {
                    AbstractC17461k.m57049f("DBMgr", "has not create table", str);
                }
                int i12 = cursorRawQuery != null ? 0 : 1;
                while (i11 < listM15071j.size()) {
                    Field field = (Field) listM15071j.get(i11);
                    if (!"_id".equalsIgnoreCase(m15072k(field)) && (i12 != 0 || (cursorRawQuery != null && cursorRawQuery.getColumnIndex(m15072k(field)) == -1))) {
                        arrayList.add(field);
                    }
                    i11++;
                }
                this.f11831b.m15090g(cursorRawQuery);
                i11 = i12;
            }
            if (i11 != 0) {
                m15066e(writableDatabase, str, arrayList);
            } else if (arrayList.size() > 0) {
                m15081t(writableDatabase, str, arrayList);
            }
            this.f11830a.put(str, Boolean.TRUE);
        }
        return writableDatabase;
    }

    /* renamed from: b */
    public synchronized void m15063b(Class cls) {
        if (cls == null) {
            return;
        }
        m15064c(m15076o(cls));
    }

    /* renamed from: c */
    public synchronized void m15064c(String str) {
        if (str == null) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.f11831b.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete(str, null, null);
                this.f11831b.m15091h(writableDatabase);
            }
        } catch (Exception e11) {
            AbstractC17461k.m57051h("delete db data", e11, new Object[0]);
        }
    }

    /* renamed from: d */
    public synchronized int m15065d(Class cls) {
        int i11 = 0;
        if (cls == null) {
            return 0;
        }
        String strM15076o = m15076o(cls);
        SQLiteDatabase sQLiteDatabaseM15062a = m15062a(cls, strM15076o);
        if (sQLiteDatabaseM15062a != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = sQLiteDatabaseM15062a.rawQuery("SELECT count(*) FROM " + strM15076o, null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.moveToFirst();
                    i11 = cursorRawQuery.getInt(0);
                }
                this.f11831b.m15090g(cursorRawQuery);
            } catch (Throwable th2) {
                try {
                    if (AbstractC17461k.m57057n()) {
                        AbstractC17461k.m57052i("DBMgr", th2.toString());
                    }
                    this.f11831b.m15090g(cursorRawQuery);
                } catch (Throwable th3) {
                    this.f11831b.m15090g(cursorRawQuery);
                    this.f11831b.m15091h(sQLiteDatabaseM15062a);
                    throw th3;
                }
            }
            this.f11831b.m15091h(sQLiteDatabaseM15062a);
        } else {
            AbstractC17461k.m57049f("DBMgr", "[count] db is null. tableName", strM15076o);
        }
        return i11;
    }

    /* renamed from: e */
    public final void m15066e(SQLiteDatabase sQLiteDatabase, String str, ArrayList arrayList) throws SQLException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT ,");
        if (arrayList.size() > 0) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (i11 != 0) {
                    sb2.append(",");
                }
                Class<?> type = ((Field) arrayList.get(i11)).getType();
                sb2.append(" ");
                sb2.append(m15072k((Field) arrayList.get(i11)));
                sb2.append(" ");
                sb2.append(m15075n(type));
                sb2.append(" ");
                sb2.append(m15074m(type));
            }
        }
        sb2.append(" );");
        String string = sb2.toString();
        AbstractC17461k.m57049f("DBMgr", "excute sql:", string);
        try {
            sQLiteDatabase.execSQL(string);
        } catch (Exception e11) {
            AbstractC17461k.m57063t("DBMgr", "create db error", e11);
        }
    }

    /* renamed from: f */
    public int m15067f(AbstractC3331b abstractC3331b) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(abstractC3331b);
        return m15069h(arrayList);
    }

    /* renamed from: g */
    public synchronized int m15068g(Class cls, String str, String[] strArr) {
        int iDelete = 0;
        if (cls != null) {
            SQLiteDatabase sQLiteDatabaseM15062a = m15062a(cls, m15076o(cls));
            if (sQLiteDatabaseM15062a == null) {
                return 0;
            }
            try {
                iDelete = sQLiteDatabaseM15062a.delete(m15076o(cls), str, strArr);
            } finally {
                try {
                } finally {
                }
            }
        }
        return iDelete;
    }

    /* renamed from: h */
    public synchronized int m15069h(List list) {
        char c11;
        if (list != null) {
            if (list.size() != 0) {
                String strM15076o = m15076o(((AbstractC3331b) list.get(0)).getClass());
                SQLiteDatabase sQLiteDatabaseM15062a = m15062a(((AbstractC3331b) list.get(0)).getClass(), strM15076o);
                if (sQLiteDatabaseM15062a == null) {
                    AbstractC17461k.m57049f("DBMgr", "[delete] db is null. tableName", strM15076o);
                    return 0;
                }
                try {
                    sQLiteDatabaseM15062a.beginTransaction();
                    StringBuffer stringBuffer = new StringBuffer();
                    ArrayList arrayList = new ArrayList();
                    int i11 = 0;
                    while (true) {
                        c11 = 1;
                        if (i11 >= list.size()) {
                            break;
                        }
                        try {
                            if (arrayList.size() > 0) {
                                stringBuffer.append(" OR ");
                            }
                            stringBuffer.append("_id=?");
                            arrayList.add(String.valueOf(((AbstractC3331b) list.get(i11))._id));
                            if (arrayList.size() == 20) {
                                String[] strArr = new String[arrayList.size()];
                                arrayList.toArray(strArr);
                                long jDelete = sQLiteDatabaseM15062a.delete(strM15076o, stringBuffer.toString(), strArr);
                                if (jDelete == arrayList.size()) {
                                    AbstractC17461k.m57049f("DBMgr", "delete success. DbName", this.f11832c, "tableName", strM15076o, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete));
                                } else {
                                    AbstractC17461k.m57049f("DBMgr", "delete fail. DbName", this.f11832c, "tableName", strM15076o, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete));
                                }
                                stringBuffer.delete(0, stringBuffer.length());
                                arrayList.clear();
                            }
                            i11++;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                Object[] objArr = new Object[2];
                                objArr[0] = "db delete error";
                                objArr[c11] = th;
                                AbstractC17461k.m57063t("DBMgr", objArr);
                                try {
                                    sQLiteDatabaseM15062a.setTransactionSuccessful();
                                } catch (Throwable unused) {
                                }
                                sQLiteDatabaseM15062a.endTransaction();
                                this.f11831b.m15091h(sQLiteDatabaseM15062a);
                                return list.size();
                            } catch (Throwable th3) {
                                try {
                                    sQLiteDatabaseM15062a.setTransactionSuccessful();
                                } catch (Throwable unused2) {
                                }
                                try {
                                    sQLiteDatabaseM15062a.endTransaction();
                                } catch (Throwable unused3) {
                                }
                                this.f11831b.m15091h(sQLiteDatabaseM15062a);
                                throw th3;
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        String[] strArr2 = new String[arrayList.size()];
                        arrayList.toArray(strArr2);
                        long jDelete2 = sQLiteDatabaseM15062a.delete(strM15076o, stringBuffer.toString(), strArr2);
                        if (jDelete2 == arrayList.size()) {
                            AbstractC17461k.m57049f("DBMgr", "delete success. DbName", this.f11832c, "tableName", strM15076o, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete2));
                        } else {
                            AbstractC17461k.m57049f("DBMgr", "delete fail. DbName", this.f11832c, "tableName", strM15076o, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete2));
                        }
                    }
                    try {
                        sQLiteDatabaseM15062a.setTransactionSuccessful();
                    } catch (Throwable unused4) {
                    }
                    sQLiteDatabaseM15062a.endTransaction();
                } catch (Throwable th4) {
                    th = th4;
                    c11 = 1;
                }
                this.f11831b.m15091h(sQLiteDatabaseM15062a);
                return list.size();
            }
        }
        return 0;
    }

    /* renamed from: i */
    public synchronized List m15070i(Class cls, String str, String str2, int i11) {
        List arrayList;
        List list = Collections.EMPTY_LIST;
        if (cls == null) {
            return list;
        }
        String strM15076o = m15076o(cls);
        SQLiteDatabase sQLiteDatabaseM15062a = m15062a(cls, strM15076o);
        if (sQLiteDatabaseM15062a == null) {
            AbstractC17461k.m57049f("DBMgr", "[find] db is null. tableName", strM15076o);
            return list;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM ");
        sb2.append(strM15076o);
        sb2.append(TextUtils.isEmpty(str) ? "" : " WHERE " + str);
        sb2.append(TextUtils.isEmpty(str2) ? "" : " ORDER BY " + str2);
        sb2.append(i11 <= 0 ? "" : " LIMIT " + i11);
        String string = sb2.toString();
        AbstractC17461k.m57049f("DBMgr", "sql", string);
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabaseM15062a.rawQuery(string, null);
            arrayList = new ArrayList();
            try {
                List listM15071j = m15071j(cls);
                while (cursorRawQuery != null) {
                    if (!cursorRawQuery.moveToNext()) {
                        break;
                    }
                    AbstractC3331b abstractC3331b = (AbstractC3331b) cls.newInstance();
                    for (int i12 = 0; i12 < listM15071j.size(); i12++) {
                        Field field = (Field) listM15071j.get(i12);
                        Class<?> type = field.getType();
                        String strM15072k = m15072k(field);
                        int columnIndex = cursorRawQuery.getColumnIndex(strM15072k);
                        if (columnIndex != -1) {
                            Object objValueOf = (type == Long.class || type == Long.TYPE) ? Long.valueOf(cursorRawQuery.getLong(columnIndex)) : (type == Integer.class || type == Integer.TYPE) ? Integer.valueOf(cursorRawQuery.getInt(columnIndex)) : (type == Double.TYPE || type == Double.class) ? Double.valueOf(cursorRawQuery.getDouble(columnIndex)) : cursorRawQuery.getString(columnIndex);
                            try {
                                field.set(abstractC3331b, objValueOf);
                            } catch (Exception e11) {
                                try {
                                    if ((e11 instanceof IllegalArgumentException) && (objValueOf instanceof String)) {
                                        field.set(abstractC3331b, Boolean.valueOf((String) objValueOf));
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        } else {
                            AbstractC17461k.m57063t("DBMgr", "can not get field", strM15072k);
                        }
                    }
                    arrayList.add(abstractC3331b);
                }
            } catch (Throwable th2) {
                th = th2;
                list = arrayList;
                try {
                    AbstractC17461k.m57063t("DBMgr", "[get]", th);
                    this.f11831b.m15090g(cursorRawQuery);
                    this.f11831b.m15091h(sQLiteDatabaseM15062a);
                    arrayList = list;
                    return arrayList;
                } finally {
                    this.f11831b.m15090g(cursorRawQuery);
                    this.f11831b.m15091h(sQLiteDatabaseM15062a);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return arrayList;
    }

    /* renamed from: j */
    public final List m15071j(Class cls) throws SecurityException {
        if (this.f11833d.containsKey(cls)) {
            return (List) this.f11833d.get(cls);
        }
        List arrayList = Collections.EMPTY_LIST;
        if (cls != null) {
            arrayList = new ArrayList();
            for (Field field : cls.getDeclaredFields()) {
                if (field.getAnnotation(Ingore.class) == null && !field.isSynthetic()) {
                    field.setAccessible(true);
                    arrayList.add(field);
                }
            }
            if (cls.getSuperclass() != null && cls.getSuperclass() != Object.class) {
                arrayList.addAll(m15071j(cls.getSuperclass()));
            }
            this.f11833d.put(cls, arrayList);
        }
        return arrayList;
    }

    /* renamed from: k */
    public final String m15072k(Field field) {
        if (this.f11834e.containsKey(field)) {
            return (String) this.f11834e.get(field);
        }
        Column column = (Column) field.getAnnotation(Column.class);
        String name = (column == null || TextUtils.isEmpty(column.value())) ? field.getName() : column.value();
        this.f11834e.put(field, name);
        return name;
    }

    /* renamed from: l */
    public double m15073l() {
        File databasePath;
        Context contextM73373k = C23156d.m73331o().m73373k();
        if (contextM73373k == null || (databasePath = contextM73373k.getDatabasePath("ut.db")) == null) {
            return 0.0d;
        }
        return (databasePath.length() / 1024.0d) / 1024.0d;
    }

    /* renamed from: m */
    public final String m15074m(Class cls) {
        return (cls == Long.TYPE || cls == Integer.TYPE || cls == Long.class) ? "default 0" : "default \"\"";
    }

    /* renamed from: n */
    public final String m15075n(Class cls) {
        return (cls == Long.TYPE || cls == Integer.TYPE || cls == Long.class) ? "INTEGER" : "TEXT";
    }

    /* renamed from: o */
    public String m15076o(Class cls) {
        if (cls == null) {
            AbstractC17461k.m57052i("DBMgr", "cls is null");
            return null;
        }
        if (this.f11835f.containsKey(cls)) {
            return (String) this.f11835f.get(cls);
        }
        TableName tableName = (TableName) cls.getAnnotation(TableName.class);
        String strReplace = (tableName == null || TextUtils.isEmpty(tableName.value())) ? cls.getName().replace(".", "_") : tableName.value();
        this.f11835f.put(cls, strReplace);
        return strReplace;
    }

    /* renamed from: p */
    public void m15077p(AbstractC3331b abstractC3331b) {
        if (abstractC3331b != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(abstractC3331b);
            m15078q(arrayList);
        }
    }

    /* renamed from: q */
    public synchronized void m15078q(List list) {
        if (list != null) {
            if (list.size() != 0) {
                String strM15076o = m15076o(((AbstractC3331b) list.get(0)).getClass());
                SQLiteDatabase sQLiteDatabaseM15062a = m15062a(((AbstractC3331b) list.get(0)).getClass(), strM15076o);
                if (sQLiteDatabaseM15062a == null) {
                    AbstractC17461k.m57063t("DBMgr", "[insert]can not get available db. tableName", strM15076o);
                    return;
                }
                try {
                    AbstractC17461k.m57049f("DBMgr", "entities.size", Integer.valueOf(list.size()));
                } catch (Exception unused) {
                }
                try {
                    try {
                        List listM15071j = m15071j(((AbstractC3331b) list.get(0)).getClass());
                        ContentValues contentValues = new ContentValues();
                        sQLiteDatabaseM15062a.beginTransaction();
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            AbstractC3331b abstractC3331b = (AbstractC3331b) list.get(i11);
                            for (int i12 = 0; i12 < listM15071j.size(); i12++) {
                                Field field = (Field) listM15071j.get(i12);
                                String strM15072k = m15072k(field);
                                try {
                                    Object obj = field.get(abstractC3331b);
                                    if (obj != null) {
                                        contentValues.put(strM15072k, obj + "");
                                    } else {
                                        contentValues.put(strM15072k, "");
                                    }
                                } catch (Exception e11) {
                                    AbstractC17461k.m57063t("DBMgr", "get field failed", e11);
                                }
                            }
                            long j11 = abstractC3331b._id;
                            if (j11 == -1) {
                                contentValues.remove("_id");
                                long jInsert = sQLiteDatabaseM15062a.insert(strM15076o, null, contentValues);
                                if (jInsert != -1) {
                                    abstractC3331b._id = jInsert;
                                }
                            } else {
                                sQLiteDatabaseM15062a.update(strM15076o, contentValues, "_id=?", new String[]{String.valueOf(j11)});
                            }
                            contentValues.clear();
                        }
                        try {
                            sQLiteDatabaseM15062a.setTransactionSuccessful();
                        } catch (Exception unused2) {
                        }
                        sQLiteDatabaseM15062a.endTransaction();
                    } catch (Exception unused3) {
                        sQLiteDatabaseM15062a.endTransaction();
                        this.f11831b.m15091h(sQLiteDatabaseM15062a);
                    }
                } catch (Throwable unused4) {
                    sQLiteDatabaseM15062a.setTransactionSuccessful();
                    sQLiteDatabaseM15062a.endTransaction();
                    this.f11831b.m15091h(sQLiteDatabaseM15062a);
                }
                this.f11831b.m15091h(sQLiteDatabaseM15062a);
            }
        }
    }

    /* renamed from: r */
    public synchronized void m15079r(List list) {
        if (list != null) {
            if (list.size() != 0) {
                String strM15076o = m15076o(((AbstractC3331b) list.get(0)).getClass());
                SQLiteDatabase sQLiteDatabaseM15062a = m15062a(((AbstractC3331b) list.get(0)).getClass(), strM15076o);
                if (sQLiteDatabaseM15062a == null) {
                    AbstractC17461k.m57049f("DBMgr", "[update] db is null. tableName", strM15076o);
                    return;
                }
                try {
                    try {
                        try {
                            sQLiteDatabaseM15062a.beginTransaction();
                            List listM15071j = m15071j(((AbstractC3331b) list.get(0)).getClass());
                            for (int i11 = 0; i11 < list.size(); i11++) {
                                ContentValues contentValues = new ContentValues();
                                for (int i12 = 0; i12 < listM15071j.size(); i12++) {
                                    Field field = (Field) listM15071j.get(i12);
                                    try {
                                        field.setAccessible(true);
                                        contentValues.put(m15072k(field), field.get(list.get(i11)) + "");
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                    }
                                }
                                sQLiteDatabaseM15062a.update(strM15076o, contentValues, "_id=?", new String[]{((AbstractC3331b) list.get(i11))._id + ""});
                            }
                            try {
                                sQLiteDatabaseM15062a.setTransactionSuccessful();
                            } catch (Exception unused) {
                            }
                            sQLiteDatabaseM15062a.endTransaction();
                        } catch (Exception unused2) {
                            sQLiteDatabaseM15062a.endTransaction();
                            this.f11831b.m15091h(sQLiteDatabaseM15062a);
                        }
                    } catch (Throwable th2) {
                        try {
                            sQLiteDatabaseM15062a.setTransactionSuccessful();
                        } catch (Exception unused3) {
                        }
                        try {
                            sQLiteDatabaseM15062a.endTransaction();
                        } catch (Exception unused4) {
                        }
                        this.f11831b.m15091h(sQLiteDatabaseM15062a);
                        throw th2;
                    }
                } catch (Exception unused5) {
                    sQLiteDatabaseM15062a.setTransactionSuccessful();
                    sQLiteDatabaseM15062a.endTransaction();
                    this.f11831b.m15091h(sQLiteDatabaseM15062a);
                }
                this.f11831b.m15091h(sQLiteDatabaseM15062a);
            }
        }
    }

    /* renamed from: s */
    public synchronized void m15080s(List list) {
        if (list != null) {
            if (list.size() != 0) {
                String strM15076o = m15076o(((AbstractC3331b) list.get(0)).getClass());
                SQLiteDatabase sQLiteDatabaseM15062a = m15062a(((AbstractC3331b) list.get(0)).getClass(), strM15076o);
                if (sQLiteDatabaseM15062a == null) {
                    AbstractC17461k.m57049f("DBMgr", "[updateLogPriority] db is null. tableName", strM15076o);
                    return;
                }
                try {
                    try {
                        try {
                            sQLiteDatabaseM15062a.beginTransaction();
                            List listM15071j = m15071j(((AbstractC3331b) list.get(0)).getClass());
                            for (int i11 = 0; i11 < list.size(); i11++) {
                                ContentValues contentValues = new ContentValues();
                                for (int i12 = 0; i12 < listM15071j.size(); i12++) {
                                    Field field = (Field) listM15071j.get(i12);
                                    String strM15072k = m15072k(field);
                                    if (strM15072k != null && strM15072k.equalsIgnoreCase(Log.FIELD_NAME_PRIORITY)) {
                                        try {
                                            field.setAccessible(true);
                                            contentValues.put(strM15072k, field.get(list.get(i11)) + "");
                                            sQLiteDatabaseM15062a.update(strM15076o, contentValues, "_id=?", new String[]{((AbstractC3331b) list.get(i11))._id + ""});
                                            break;
                                        } catch (Exception e11) {
                                            e11.printStackTrace();
                                        }
                                    }
                                }
                            }
                            try {
                                sQLiteDatabaseM15062a.setTransactionSuccessful();
                            } catch (Exception unused) {
                            }
                            sQLiteDatabaseM15062a.endTransaction();
                        } catch (Throwable th2) {
                            try {
                                sQLiteDatabaseM15062a.setTransactionSuccessful();
                            } catch (Exception unused2) {
                            }
                            try {
                                sQLiteDatabaseM15062a.endTransaction();
                            } catch (Exception unused3) {
                            }
                            this.f11831b.m15091h(sQLiteDatabaseM15062a);
                            throw th2;
                        }
                    } catch (Exception unused4) {
                        sQLiteDatabaseM15062a.setTransactionSuccessful();
                        sQLiteDatabaseM15062a.endTransaction();
                        this.f11831b.m15091h(sQLiteDatabaseM15062a);
                    }
                } catch (Exception unused5) {
                    sQLiteDatabaseM15062a.endTransaction();
                    this.f11831b.m15091h(sQLiteDatabaseM15062a);
                }
                this.f11831b.m15091h(sQLiteDatabaseM15062a);
            }
        }
    }

    /* renamed from: t */
    public final void m15081t(SQLiteDatabase sQLiteDatabase, String str, ArrayList arrayList) throws SQLException {
        String str2 = "ALTER TABLE " + str + " ADD COLUMN ";
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            sb2.append(str2);
            sb2.append(m15072k((Field) arrayList.get(i11)));
            sb2.append(" ");
            sb2.append(m15075n(((Field) arrayList.get(i11)).getType()));
            String string = sb2.toString();
            try {
                sQLiteDatabase.execSQL(string);
            } catch (Exception e11) {
                AbstractC17461k.m57063t("DBMgr", "update db error...", e11);
            }
            sb2.delete(0, string.length());
            AbstractC17461k.m57049f("DBMgr", null, "excute sql:", string);
        }
    }
}
