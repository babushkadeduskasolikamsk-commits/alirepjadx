package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import io.appmetrica.analytics.coreutils.internal.p304db.DBUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.L6 */
/* loaded from: classes6.dex */
public final class C15764L6 {

    /* renamed from: a */
    public final ReentrantReadWriteLock.ReadLock f46430a;

    /* renamed from: b */
    public final ReentrantReadWriteLock.WriteLock f46431b;

    /* renamed from: c */
    public final C16075Y6 f46432c;

    /* renamed from: d */
    public final C15740K6 f46433d;

    /* renamed from: e */
    public final Object f46434e;

    /* renamed from: f */
    public final ArrayList f46435f;

    /* renamed from: g */
    public final Context f46436g;

    /* renamed from: h */
    public final C16348j5 f46437h;

    /* renamed from: i */
    public final AtomicLong f46438i;

    /* renamed from: j */
    public final ArrayList f46439j;

    /* renamed from: k */
    public final C15691I6 f46440k;

    /* renamed from: l */
    public final C16275g7 f46441l;

    static {
        HashSet hashSet = new HashSet();
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        hashSet.add(0);
        hashSet.add(6400);
    }

    public C15764L6(C16348j5 c16348j5, C16075Y6 c16075y6, C15691I6 c15691i6, C16275g7 c16275g7) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f46430a = reentrantReadWriteLock.readLock();
        this.f46431b = reentrantReadWriteLock.writeLock();
        this.f46434e = new Object();
        this.f46435f = new ArrayList(3);
        AtomicLong atomicLong = new AtomicLong();
        this.f46438i = atomicLong;
        this.f46439j = new ArrayList();
        this.f46432c = c16075y6;
        this.f46436g = c16348j5.getContext();
        this.f46437h = c16348j5;
        this.f46440k = c15691i6;
        this.f46441l = c16275g7;
        atomicLong.set(m53981b());
        C15740K6 c15740k6 = new C15740K6(this, c16348j5);
        this.f46433d = c15740k6;
        c15740k6.setName(m53968a(c16348j5));
    }

    /* renamed from: a */
    public final long m53973a() {
        this.f46430a.lock();
        try {
            return this.f46438i.get();
        } finally {
            this.f46430a.unlock();
        }
    }

    /* renamed from: b */
    public final long m53981b() {
        SQLiteDatabase readableDatabase;
        this.f46430a.lock();
        try {
            readableDatabase = this.f46432c.getReadableDatabase();
        } catch (Throwable unused) {
        }
        long jQueryRowsCount = readableDatabase != null ? DBUtils.queryRowsCount(readableDatabase, "events") : 0L;
        this.f46430a.unlock();
        return jQueryRowsCount;
    }

    /* renamed from: c */
    public final void m53982c() {
        Cursor cursor;
        Cursor cursorRawQuery;
        this.f46430a.lock();
        Cursor cursorRawQuery2 = null;
        try {
            SQLiteDatabase readableDatabase = this.f46432c.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(" SELECT DISTINCT id From sessions order by id asc ", new String[0]);
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("All sessions in db: ");
                    while (cursorRawQuery.moveToNext()) {
                        stringBuffer.append(cursorRawQuery.getString(0));
                        stringBuffer.append(AVFSCacheConstants.COMMA_SEP);
                    }
                    cursorRawQuery2 = readableDatabase.rawQuery(" SELECT DISTINCT session_id From events order by session_id asc ", new String[0]);
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("All sessions in reports db: ");
                    while (cursorRawQuery2.moveToNext()) {
                        stringBuffer2.append(cursorRawQuery2.getString(0));
                        stringBuffer2.append(AVFSCacheConstants.COMMA_SEP);
                    }
                } catch (Throwable unused) {
                    cursor = cursorRawQuery2;
                    cursorRawQuery2 = cursorRawQuery;
                    cursorRawQuery = cursorRawQuery2;
                    cursorRawQuery2 = cursor;
                    this.f46430a.unlock();
                    AbstractC16391kn.m55070a(cursorRawQuery);
                    AbstractC16391kn.m55070a(cursorRawQuery2);
                }
            } else {
                cursorRawQuery = null;
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        this.f46430a.unlock();
        AbstractC16391kn.m55070a(cursorRawQuery);
        AbstractC16391kn.m55070a(cursorRawQuery2);
    }

    /* renamed from: d */
    public final void m53983d() {
        this.f46433d.start();
    }

    /* renamed from: a */
    public final long m53974a(HashSet hashSet) {
        this.f46430a.lock();
        Cursor cursorRawQuery = null;
        long j11 = 0;
        try {
            SQLiteDatabase readableDatabase = this.f46432c.getReadableDatabase();
            if (readableDatabase != null) {
                StringBuilder sb2 = new StringBuilder("SELECT count() FROM events");
                if (!hashSet.isEmpty()) {
                    sb2.append(" WHERE ");
                }
                Iterator it = hashSet.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    if (i11 > 0) {
                        sb2.append(" OR ");
                    }
                    sb2.append("type == " + num);
                    i11++;
                }
                cursorRawQuery = readableDatabase.rawQuery(sb2.toString(), null);
                if (cursorRawQuery.moveToFirst()) {
                    j11 = cursorRawQuery.getLong(0);
                }
            }
        } catch (Throwable unused) {
        }
        AbstractC16391kn.m55070a(cursorRawQuery);
        this.f46430a.unlock();
        return j11;
    }

    /* renamed from: a */
    public final void m53980a(InterfaceC15838O8 interfaceC15838O8) {
        this.f46439j.add(interfaceC15838O8);
    }

    /* renamed from: a */
    public static String m53968a(InterfaceC16703xa interfaceC16703xa) {
        return "DatabaseWorker [" + interfaceC16703xa.mo54116b().mo54655d() + "]";
    }

    /* renamed from: a */
    public final void m53977a(long j11, EnumC16163bk enumC16163bk, long j12) {
        JSONObject jSONObject;
        boolean zM55510a;
        C16625u7 c16625u7 = new C16625u7(null, 1, null);
        C15798Mg c15798Mg = (C15798Mg) this.f46437h.f47963l.m55468a();
        Long lValueOf = Long.valueOf(j11);
        Long lValueOf2 = Long.valueOf(j12);
        try {
            jSONObject = new JSONObject().put("dId", c15798Mg.getDeviceId()).put("uId", c15798Mg.getUuid()).put("appVer", c15798Mg.getAppVersion()).put("appBuild", c15798Mg.getAppBuildNumber()).put("kitBuildType", c15798Mg.getAnalyticsSdkBuildType()).put("osVer", c15798Mg.getOsVersion()).put("osApiLev", c15798Mg.getOsApiLevel()).put("lang", c15798Mg.getLocale()).put("root", c15798Mg.getDeviceRootStatus()).put("app_debuggable", ((C15883Q5) c15798Mg).f46730a).put(CommonUrlParts.APP_FRAMEWORK, c15798Mg.getAppFramework()).put("attribution_id", c15798Mg.f46536s).put("analyticsSdkVersionName", c15798Mg.getAnalyticsSdkVersionName()).put("kitBuildNumber", c15798Mg.getAnalyticsSdkBuildNumber());
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        String string = jSONObject.toString();
        Long lValueOf3 = Long.valueOf(AbstractC15682Hm.m53874a());
        C16562rj c16562rj = AbstractC16537qj.f48408a;
        synchronized (c16562rj) {
            zM55510a = c16562rj.f48505b.m55510a(true);
        }
        ContentValues contentValuesFromModel = c16625u7.fromModel(new C16600t7(lValueOf, enumC16163bk, string, new C16575s7(lValueOf2, lValueOf3, Boolean.valueOf(zM55510a))));
        if (contentValuesFromModel == null) {
            return;
        }
        this.f46431b.lock();
        try {
            SQLiteDatabase writableDatabase = this.f46432c.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.insertOrThrow("sessions", null, contentValuesFromModel);
            }
        } catch (Throwable unused2) {
        }
        this.f46431b.unlock();
    }

    /* renamed from: a */
    public final void m53978a(ContentValues contentValues) {
        synchronized (this.f46434e) {
            this.f46435f.add(contentValues);
        }
        synchronized (this.f46433d) {
            this.f46433d.notifyAll();
        }
    }

    /* renamed from: a */
    public final int m53972a(SQLiteDatabase sQLiteDatabase) {
        try {
            return this.f46440k.m53880a(sQLiteDatabase, String.format("id IN (SELECT id FROM events ORDER BY CASE WHEN type IN (%1$s) THEN 2 WHEN type IN (%2$s) THEN 1 ELSE 0 END, id LIMIT (SELECT count() FROM events) / %3$s)", TextUtils.join(AVFSCacheConstants.COMMA_SEP, AbstractC16577s9.f48551h), TextUtils.join(AVFSCacheConstants.COMMA_SEP, AbstractC16577s9.f48552i), 10), 2, this.f46437h.f47953b.f47413b, true).f46143b;
        } catch (Throwable th2) {
            C16437mj c16437mj = AbstractC15824Ni.f46606a;
            c16437mj.getClass();
            c16437mj.m55109a(new C16412lj("deleteExcessiveReports exception", th2));
            return 0;
        }
    }

    /* renamed from: a */
    public final void m53976a(long j11, int i11, int i12, boolean z11) {
        List list;
        if (i12 <= 0) {
            return;
        }
        this.f46431b.lock();
        try {
            String str = String.format(Locale.US, "%1$s = %2$s AND %3$s = %4$s AND %5$s <= (SELECT %5$s FROM %6$s WHERE %1$s = %2$s AND %3$s = %4$s ORDER BY %5$s ASC LIMIT %7$s, 1)", "session_id", Long.toString(j11), "session_type", Integer.toString(i11), "id", "events", Integer.toString(i12 - 1));
            SQLiteDatabase writableDatabase = this.f46432c.getWritableDatabase();
            if (writableDatabase != null) {
                C15641G6 c15641g6M53880a = this.f46440k.m53880a(writableDatabase, str, 1, this.f46437h.f47953b.f47413b, z11);
                if (c15641g6M53880a.f46142a != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = c15641g6M53880a.f46142a.iterator();
                    while (it.hasNext()) {
                        Integer asInteger = ((ContentValues) it.next()).getAsInteger("type");
                        asInteger.intValue();
                        arrayList.add(asInteger);
                    }
                    Iterator it2 = this.f46439j.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC15838O8) it2.next()).mo53728b(arrayList);
                    }
                }
                if (this.f46437h.f47965n.f46585b && (list = c15641g6M53880a.f46142a) != null) {
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        m53979a((ContentValues) list.get(i13), "Event removed from db");
                    }
                }
                this.f46438i.addAndGet(-c15641g6M53880a.f46143b);
            }
        } catch (Throwable unused) {
        }
        this.f46431b.unlock();
    }

    /* renamed from: a */
    public final ContentValues m53975a(long j11, EnumC16163bk enumC16163bk) {
        ContentValues contentValues = new ContentValues();
        this.f46430a.lock();
        Cursor cursorRawQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.f46432c.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(String.format(Locale.US, "SELECT report_request_parameters FROM sessions WHERE id = %s AND type = %s ORDER BY id DESC LIMIT 1", Long.valueOf(j11), Integer.valueOf(enumC16163bk.f47403a)), null);
                if (cursorRawQuery.moveToNext()) {
                    ContentValues contentValues2 = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues2);
                    contentValues = contentValues2;
                }
            }
        } catch (Throwable unused) {
        }
        AbstractC16391kn.m55070a(cursorRawQuery);
        this.f46430a.unlock();
        return contentValues;
    }

    /* renamed from: a */
    public static String m53969a(LinkedHashMap linkedHashMap) {
        StringBuilder sb2 = new StringBuilder("id >= ?");
        for (String str : linkedHashMap.keySet()) {
            sb2.append(sb2.length() > 0 ? " AND " : "");
            sb2.append(str + " = ? ");
        }
        if (TextUtils.isEmpty(sb2.toString())) {
            return null;
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static String[] m53971a(String[] strArr, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(strArr));
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: a */
    public final void m53979a(ContentValues contentValues, String str) {
        Integer asInteger = contentValues.getAsInteger("type");
        if (AbstractC16577s9.f48547d.contains(EnumC15935Sa.m54226a(asInteger != null ? asInteger.intValue() : -1))) {
            C16250f7 model = new C16275g7(null, 1, 0 == true ? 1 : 0).toModel(contentValues);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append(": ");
            sb2.append(model.f47659g.f47566b);
            String str2 = model.f47659g.f47567c;
            if (AbstractC16577s9.f48548e.contains(EnumC15935Sa.m54226a(contentValues.getAsInteger("type").intValue())) && !TextUtils.isEmpty(str2)) {
                sb2.append(" with value ");
                sb2.append(str2);
            }
            this.f46437h.f47965n.m54080a(4, sb2.toString());
        }
    }

    /* renamed from: a */
    public static boolean m53970a(C15764L6 c15764l6) {
        boolean zIsEmpty;
        synchronized (c15764l6.f46434e) {
            zIsEmpty = c15764l6.f46435f.isEmpty();
        }
        return zIsEmpty;
    }
}
