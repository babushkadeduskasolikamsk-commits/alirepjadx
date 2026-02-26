package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.io.Closeable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.hb */
/* loaded from: classes6.dex */
public final class C16304hb implements InterfaceC15495Aa, Closeable {

    /* renamed from: a */
    public final HashMap f47817a = new HashMap();

    /* renamed from: b */
    public final HashMap f47818b = new HashMap();

    /* renamed from: c */
    public final String f47819c = "preferences";

    /* renamed from: d */
    public final C16279gb f47820d;

    /* renamed from: e */
    public volatile boolean f47821e;

    /* renamed from: f */
    public final InterfaceC16749z6 f47822f;

    public C16304hb(InterfaceC16749z6 interfaceC16749z6) {
        this.f47822f = interfaceC16749z6;
        C16279gb c16279gb = new C16279gb(this, String.format(Locale.US, "IAA-DW-%s", Integer.valueOf(ThreadFactoryC16181cd.m54675a())));
        this.f47820d = c16279gb;
        c16279gb.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Long] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m54925a(io.appmetrica.analytics.impl.C16304hb r13) {
        /*
            java.lang.String r0 = "type"
            java.lang.String r1 = "value"
            java.lang.String r2 = "key"
            r13.getClass()
            r3 = 0
            io.appmetrica.analytics.impl.z6 r4 = r13.f47822f     // Catch: java.lang.Throwable -> L84
            android.database.sqlite.SQLiteDatabase r5 = r4.mo53986a()     // Catch: java.lang.Throwable -> L84
            if (r5 == 0) goto L85
            java.lang.String r6 = r13.f47819c     // Catch: java.lang.Throwable -> L85
            java.lang.String[] r7 = new java.lang.String[]{r2, r1, r0}     // Catch: java.lang.Throwable -> L85
            r11 = 0
            r12 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r4 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L85
        L21:
            boolean r6 = r4.moveToNext()     // Catch: java.lang.Throwable -> L82
            if (r6 == 0) goto L82
            int r6 = r4.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L82
            java.lang.String r6 = r4.getString(r6)     // Catch: java.lang.Throwable -> L82
            int r7 = r4.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L82
            java.lang.String r7 = r4.getString(r7)     // Catch: java.lang.Throwable -> L82
            int r8 = r4.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L82
            int r8 = r4.getInt(r8)     // Catch: java.lang.Throwable -> L82
            boolean r9 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L82
            if (r9 != 0) goto L21
            r9 = 1
            if (r8 == r9) goto L65
            r9 = 2
            if (r8 == r9) goto L60
            r9 = 3
            if (r8 == r9) goto L5b
            r9 = 4
            if (r8 == r9) goto L7a
            r9 = 5
            if (r8 == r9) goto L56
        L54:
            r7 = r3
            goto L7a
        L56:
            java.lang.Float r7 = io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils.parseFloat(r7)     // Catch: java.lang.Throwable -> L82
            goto L7a
        L5b:
            java.lang.Long r7 = io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils.parseLong(r7)     // Catch: java.lang.Throwable -> L82
            goto L7a
        L60:
            java.lang.Integer r7 = io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils.parseInt(r7)     // Catch: java.lang.Throwable -> L82
            goto L7a
        L65:
            java.lang.String r8 = "true"
            boolean r8 = r8.equals(r7)     // Catch: java.lang.Throwable -> L82
            if (r8 == 0) goto L70
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L82
            goto L7a
        L70:
            java.lang.String r8 = "false"
            boolean r7 = r8.equals(r7)     // Catch: java.lang.Throwable -> L82
            if (r7 == 0) goto L54
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L82
        L7a:
            if (r7 == 0) goto L21
            java.util.HashMap r8 = r13.f47817a     // Catch: java.lang.Throwable -> L82
            r8.put(r6, r7)     // Catch: java.lang.Throwable -> L82
            goto L21
        L82:
            r3 = r4
            goto L85
        L84:
            r5 = r3
        L85:
            io.appmetrica.analytics.impl.AbstractC16391kn.m55070a(r3)
            io.appmetrica.analytics.impl.z6 r13 = r13.f47822f
            r13.mo53987a(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16304hb.m54925a(io.appmetrica.analytics.impl.hb):void");
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    /* renamed from: b */
    public final void mo53638b() {
        synchronized (this.f47820d) {
            this.f47820d.notifyAll();
        }
    }

    /* renamed from: c */
    public final void m54929c() throws InterruptedException {
        if (this.f47821e) {
            return;
        }
        try {
            this.f47817a.wait();
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f47820d.isRunning()) {
            this.f47820d.stopRunning();
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    public final boolean getBoolean(String str, boolean z11) {
        Object objM54928b = m54928b(str);
        return objM54928b instanceof Boolean ? ((Boolean) objM54928b).booleanValue() : z11;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    public final int getInt(String str, int i11) {
        Object objM54928b = m54928b(str);
        return objM54928b instanceof Integer ? ((Integer) objM54928b).intValue() : i11;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    public final long getLong(String str, long j11) {
        Object objM54928b = m54928b(str);
        return objM54928b instanceof Long ? ((Long) objM54928b).longValue() : j11;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    public final String getString(String str, String str2) {
        Object objM54928b = m54928b(str);
        return objM54928b instanceof String ? (String) objM54928b : str2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    public final InterfaceC15495Aa remove(String str) {
        synchronized (this.f47817a) {
            m54929c();
            this.f47817a.remove(str);
        }
        synchronized (this.f47820d) {
            this.f47818b.put(str, this);
            this.f47820d.notifyAll();
        }
        return this;
    }

    /* renamed from: b */
    public final Object m54928b(String str) {
        Object obj;
        synchronized (this.f47817a) {
            m54929c();
            obj = this.f47817a.get(str);
        }
        return obj;
    }

    /* renamed from: a */
    public static void m54926a(C16304hb c16304hb, HashMap map) {
        SQLiteDatabase sQLiteDatabaseMo53986a;
        c16304hb.getClass();
        int size = map.size();
        ContentValues[] contentValuesArr = new ContentValues[size];
        int i11 = 0;
        for (Map.Entry entry : map.entrySet()) {
            ContentValues contentValues = new ContentValues();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            contentValues.put(ExperimentGroupDO.COLUMN_KEY, str);
            if (value == c16304hb) {
                contentValues.putNull("value");
            } else if (value instanceof String) {
                contentValues.put("value", (String) value);
                contentValues.put("type", (Integer) 4);
            } else if (value instanceof Long) {
                contentValues.put("value", (Long) value);
                contentValues.put("type", (Integer) 3);
            } else if (value instanceof Integer) {
                contentValues.put("value", (Integer) value);
                contentValues.put("type", (Integer) 2);
            } else if (value instanceof Boolean) {
                contentValues.put("value", String.valueOf(((Boolean) value).booleanValue()));
                contentValues.put("type", (Integer) 1);
            } else if (value instanceof Float) {
                contentValues.put("value", (Float) value);
                contentValues.put("type", (Integer) 5);
            }
            contentValuesArr[i11] = contentValues;
            i11++;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseMo53986a = c16304hb.f47822f.mo53986a();
            if (sQLiteDatabaseMo53986a != null) {
                try {
                    sQLiteDatabaseMo53986a.beginTransaction();
                    for (int i12 = 0; i12 < size; i12++) {
                        ContentValues contentValues2 = contentValuesArr[i12];
                        if (contentValues2.getAsString("value") == null) {
                            sQLiteDatabaseMo53986a.delete(c16304hb.f47819c, "key = ?", new String[]{contentValues2.getAsString(ExperimentGroupDO.COLUMN_KEY)});
                        } else {
                            sQLiteDatabaseMo53986a.insertWithOnConflict(c16304hb.f47819c, null, contentValues2, 5);
                        }
                    }
                    sQLiteDatabaseMo53986a.setTransactionSuccessful();
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseMo53986a;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused2) {
                        }
                    }
                    sQLiteDatabaseMo53986a = sQLiteDatabase;
                    c16304hb.f47822f.mo53987a(sQLiteDatabaseMo53986a);
                }
            }
            if (sQLiteDatabaseMo53986a != null) {
                try {
                    sQLiteDatabaseMo53986a.endTransaction();
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
        c16304hb.f47822f.mo53987a(sQLiteDatabaseMo53986a);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    /* renamed from: a */
    public final synchronized InterfaceC15495Aa mo53634a(String str, String str2) {
        m54927a(str, (Object) str2);
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    /* renamed from: a */
    public final InterfaceC15495Aa mo53633a(String str, long j11) {
        m54927a(str, Long.valueOf(j11));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    /* renamed from: a */
    public final synchronized InterfaceC15495Aa mo53631a(int i11, String str) {
        m54927a(str, Integer.valueOf(i11));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    /* renamed from: a */
    public final InterfaceC15495Aa mo53635a(String str, boolean z11) {
        m54927a(str, Boolean.valueOf(z11));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    /* renamed from: a */
    public final InterfaceC15495Aa mo53632a(String str, float f11) {
        m54927a(str, Float.valueOf(f11));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    /* renamed from: a */
    public final boolean mo53637a(String str) {
        boolean zContainsKey;
        synchronized (this.f47817a) {
            m54929c();
            zContainsKey = this.f47817a.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15495Aa
    /* renamed from: a */
    public final Set mo53636a() {
        HashSet hashSet;
        synchronized (this.f47817a) {
            hashSet = new HashSet(this.f47817a.keySet());
        }
        return hashSet;
    }

    /* renamed from: a */
    public final void m54927a(String str, Object obj) {
        synchronized (this.f47817a) {
            m54929c();
            this.f47817a.put(str, obj);
        }
        synchronized (this.f47820d) {
            this.f47818b.put(str, obj);
            this.f47820d.notifyAll();
        }
    }
}
