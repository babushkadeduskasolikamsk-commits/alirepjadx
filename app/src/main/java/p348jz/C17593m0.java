package p348jz;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import bz.AbstractC3478i;
import bz.AbstractC3485p;
import bz.C3477h;
import com.alibaba.analytics.core.model.Log;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import ia0.InterfaceC15348a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kz.InterfaceC18813a;
import mz.AbstractC19259a;
import p201ez.C14314a;
import p201ez.C14315b;
import p201ez.C14316c;
import p201ez.C14317d;
import p201ez.C14318e;
import p233fz.AbstractC14656a;
import p315j$.util.Objects;
import p402lz.InterfaceC19001a;
import p797yy.C23271c;

/* renamed from: jz.m0 */
/* loaded from: classes.dex */
public class C17593m0 implements InterfaceC17574d, InterfaceC18813a, InterfaceC17572c {

    /* renamed from: f */
    public static final C23271c f50760f = C23271c.m73650b("proto");

    /* renamed from: a */
    public final C17611v0 f50761a;

    /* renamed from: b */
    public final InterfaceC19001a f50762b;

    /* renamed from: c */
    public final InterfaceC19001a f50763c;

    /* renamed from: d */
    public final AbstractC17576e f50764d;

    /* renamed from: e */
    public final InterfaceC15348a f50765e;

    /* renamed from: jz.m0$b */
    public interface b {
        Object apply(Object obj);
    }

    /* renamed from: jz.m0$c */
    public static class c {

        /* renamed from: a */
        public final String f50766a;

        /* renamed from: b */
        public final String f50767b;

        public c(String str, String str2) {
            this.f50766a = str;
            this.f50767b = str2;
        }
    }

    /* renamed from: jz.m0$d */
    public interface d {
        /* renamed from: a */
        Object mo57387a();
    }

    public C17593m0(InterfaceC19001a interfaceC19001a, InterfaceC19001a interfaceC19001a2, AbstractC17576e abstractC17576e, C17611v0 c17611v0, InterfaceC15348a interfaceC15348a) {
        this.f50761a = c17611v0;
        this.f50762b = interfaceC19001a;
        this.f50763c = interfaceC19001a2;
        this.f50764d = abstractC17576e;
        this.f50765e = interfaceC15348a;
    }

    /* renamed from: B1 */
    public static byte[] m57408B1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* renamed from: E */
    public static /* synthetic */ byte[] m57409E(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            byte[] bArr2 = (byte[]) arrayList.get(i11);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* renamed from: G */
    public static /* synthetic */ List m57410G(SQLiteDatabase sQLiteDatabase) {
        return (List) m57416N1(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: jz.k0
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57423i((Cursor) obj);
            }
        });
    }

    /* renamed from: I */
    public static /* synthetic */ C14314a m57411I(C17593m0 c17593m0, Map map, C14314a.a aVar, Cursor cursor) {
        c17593m0.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason reasonM57455x0 = c17593m0.m57455x0(cursor.getInt(1));
            long j11 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(LogEventDropped.m33598c().m33603c(reasonM57455x0).m33602b(j11).m33601a());
        }
        c17593m0.m57438D1(aVar, map);
        return aVar.m50482e(c17593m0.m57447Y0()).m50481d(c17593m0.m57444T0()).m50480c((String) c17593m0.f50765e.get()).m50479b();
    }

    /* renamed from: K1 */
    public static C23271c m57413K1(String str) {
        return str == null ? f50760f : C23271c.m73650b(str);
    }

    /* renamed from: L1 */
    public static String m57414L1(Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(((AbstractC17588k) it.next()).mo57373c());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    /* renamed from: N */
    public static /* synthetic */ Long m57415N(C17593m0 c17593m0, AbstractC3478i abstractC3478i, AbstractC3485p abstractC3485p, SQLiteDatabase sQLiteDatabase) {
        if (c17593m0.m57451k1()) {
            c17593m0.mo57377e(1L, LogEventDropped.Reason.CACHE_FULL, abstractC3478i.mo15381n());
            return -1L;
        }
        long jM57439F0 = c17593m0.m57439F0(sQLiteDatabase, abstractC3485p);
        int iMo57364e = c17593m0.f50764d.mo57364e();
        byte[] bArrM15420a = abstractC3478i.mo15375e().m15420a();
        boolean z11 = bArrM15420a.length <= iMo57364e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jM57439F0));
        contentValues.put("transport_name", abstractC3478i.mo15381n());
        contentValues.put("timestamp_ms", Long.valueOf(abstractC3478i.mo15376f()));
        contentValues.put("uptime_ms", Long.valueOf(abstractC3478i.mo15382o()));
        contentValues.put("payload_encoding", abstractC3478i.mo15375e().m15421b().m73651a());
        contentValues.put("code", abstractC3478i.mo15374d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z11));
        contentValues.put("payload", z11 ? bArrM15420a : new byte[0]);
        contentValues.put("product_id", abstractC3478i.mo15379l());
        contentValues.put("pseudonymous_id", abstractC3478i.mo15380m());
        contentValues.put("experiment_ids_clear_blob", abstractC3478i.mo15377g());
        contentValues.put("experiment_ids_encrypted_blob", abstractC3478i.mo15378h());
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z11) {
            int iCeil = (int) Math.ceil(bArrM15420a.length / iMo57364e);
            for (int i11 = 1; i11 <= iCeil; i11++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM15420a, (i11 - 1) * iMo57364e, Math.min(i11 * iMo57364e, bArrM15420a.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i11));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : abstractC3478i.m15426k().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* renamed from: N1 */
    public static Object m57416N1(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: S */
    public static /* synthetic */ Object m57417S(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* renamed from: U */
    public static /* synthetic */ Long m57418U(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* renamed from: c0 */
    public static /* synthetic */ Object m57419c0(Throwable th2) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th2);
    }

    /* renamed from: d0 */
    public static /* synthetic */ Object m57420d0(String str, LogEventDropped.Reason reason, long j11, SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (((Boolean) m57416N1(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new b() { // from class: jz.y
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j11 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(reason.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j11));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    /* renamed from: g */
    public static /* synthetic */ C14318e m57421g(long j11, Cursor cursor) {
        cursor.moveToNext();
        return C14318e.m50499c().m50504c(cursor.getLong(0)).m50503b(j11).m50502a();
    }

    /* renamed from: h */
    public static /* synthetic */ List m57422h(C17593m0 c17593m0, AbstractC3485p abstractC3485p, SQLiteDatabase sQLiteDatabase) {
        List listM57453r1 = c17593m0.m57453r1(sQLiteDatabase, abstractC3485p, c17593m0.f50764d.mo57363d());
        for (Priority priority : Priority.values()) {
            if (priority != abstractC3485p.mo15408d()) {
                int iMo57363d = c17593m0.f50764d.mo57363d() - listM57453r1.size();
                if (iMo57363d <= 0) {
                    break;
                }
                listM57453r1.addAll(c17593m0.m57453r1(sQLiteDatabase, abstractC3485p.m15442f(priority), iMo57363d));
            }
        }
        return c17593m0.m57452n1(listM57453r1, c17593m0.m57454u1(sQLiteDatabase, listM57453r1));
    }

    /* renamed from: i */
    public static /* synthetic */ List m57423i(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(AbstractC3485p.m15440a().mo15410b(cursor.getString(1)).mo15412d(AbstractC19259a.m61812b(cursor.getInt(2))).mo15411c(m57408B1(cursor.getString(3))).mo15409a());
        }
        return arrayList;
    }

    /* renamed from: i0 */
    public static /* synthetic */ Object m57424i0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j11 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j11));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j11), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* renamed from: j */
    public static /* synthetic */ Object m57425j(C17593m0 c17593m0, Cursor cursor) {
        c17593m0.getClass();
        while (cursor.moveToNext()) {
            c17593m0.mo57377e(cursor.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* renamed from: k */
    public static /* synthetic */ SQLiteDatabase m57426k(Throwable th2) {
        throw new SynchronizationException("Timed out while trying to open db.", th2);
    }

    /* renamed from: m */
    public static /* synthetic */ Object m57427m(C17593m0 c17593m0, Cursor cursor) {
        c17593m0.getClass();
        while (cursor.moveToNext()) {
            c17593m0.mo57377e(cursor.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* renamed from: n */
    public static /* synthetic */ Object m57428n(final C17593m0 c17593m0, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        c17593m0.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        m57416N1(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: jz.v
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57425j(this.f50786a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* renamed from: q0 */
    public static /* synthetic */ Integer m57429q0(final C17593m0 c17593m0, long j11, SQLiteDatabase sQLiteDatabase) {
        c17593m0.getClass();
        String[] strArr = {String.valueOf(j11)};
        m57416N1(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: jz.s
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57427m(this.f50781a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* renamed from: r0 */
    public static /* synthetic */ Object m57430r0(C17593m0 c17593m0, List list, AbstractC3485p abstractC3485p, Cursor cursor) {
        c17593m0.getClass();
        while (cursor.moveToNext()) {
            long j11 = cursor.getLong(0);
            boolean z11 = cursor.getInt(7) != 0;
            AbstractC3478i.a aVarMo15394o = AbstractC3478i.m15422a().mo15393n(cursor.getString(1)).mo15388i(cursor.getLong(2)).mo15394o(cursor.getLong(3));
            if (z11) {
                aVarMo15394o.mo15387h(new C3477h(m57413K1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarMo15394o.mo15387h(new C3477h(m57413K1(cursor.getString(4)), c17593m0.m57440G1(j11)));
            }
            if (!cursor.isNull(6)) {
                aVarMo15394o.mo15386g(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                aVarMo15394o.mo15391l(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                aVarMo15394o.mo15392m(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                aVarMo15394o.mo15389j(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                aVarMo15394o.mo15390k(cursor.getBlob(11));
            }
            list.add(AbstractC17588k.m57407a(j11, abstractC3485p, aVarMo15394o.mo15383d()));
        }
        return null;
    }

    /* renamed from: s */
    public static /* synthetic */ Boolean m57431s(C17593m0 c17593m0, AbstractC3485p abstractC3485p, SQLiteDatabase sQLiteDatabase) {
        Long lM57448Z0 = c17593m0.m57448Z0(sQLiteDatabase, abstractC3485p);
        return lM57448Z0 == null ? Boolean.FALSE : (Boolean) m57416N1(c17593m0.m57443Q0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM57448Z0.toString()}), new b() { // from class: jz.u
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* renamed from: s0 */
    public static /* synthetic */ Object m57432s0(C17593m0 c17593m0, SQLiteDatabase sQLiteDatabase) {
        c17593m0.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c17593m0.f50762b.mo60954a()).execute();
        return null;
    }

    /* renamed from: t */
    public static /* synthetic */ Object m57433t(long j11, AbstractC3485p abstractC3485p, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j11));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{abstractC3485p.mo15406b(), String.valueOf(AbstractC19259a.m61811a(abstractC3485p.mo15408d()))}) < 1) {
            contentValues.put("backend_name", abstractC3485p.mo15406b());
            contentValues.put(Log.FIELD_NAME_PRIORITY, Integer.valueOf(AbstractC19259a.m61811a(abstractC3485p.mo15408d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* renamed from: t0 */
    public static /* synthetic */ C14314a m57434t0(final C17593m0 c17593m0, String str, final Map map, final C14314a.a aVar, SQLiteDatabase sQLiteDatabase) {
        c17593m0.getClass();
        return (C14314a) m57416N1(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: jz.a0
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57411I(this.f50735a, map, aVar, (Cursor) obj);
            }
        });
    }

    /* renamed from: v0 */
    public static /* synthetic */ Long m57435v0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* renamed from: w0 */
    public static /* synthetic */ C14318e m57436w0(final long j11, SQLiteDatabase sQLiteDatabase) {
        return (C14318e) m57416N1(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: jz.d0
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57421g(j11, (Cursor) obj);
            }
        });
    }

    /* renamed from: D0 */
    public final void m57437D0(final SQLiteDatabase sQLiteDatabase) {
        m57441I1(new d() { // from class: jz.l
            @Override // p348jz.C17593m0.d
            /* renamed from: a */
            public final Object mo57387a() {
                return C17593m0.m57417S(sQLiteDatabase);
            }
        }, new b() { // from class: jz.w
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57419c0((Throwable) obj);
            }
        });
    }

    /* renamed from: D1 */
    public final void m57438D1(C14314a.a aVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            aVar.m50478a(C14316c.m50487c().m50492c((String) entry.getKey()).m50491b((List) entry.getValue()).m50490a());
        }
    }

    @Override // p348jz.InterfaceC17574d
    /* renamed from: E1 */
    public AbstractC17588k mo57378E1(final AbstractC3485p abstractC3485p, final AbstractC3478i abstractC3478i) {
        AbstractC14656a.m51652c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", abstractC3485p.mo15408d(), abstractC3478i.mo15381n(), abstractC3485p.mo15406b());
        long jLongValue = ((Long) m57450f1(new b() { // from class: jz.i0
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57415N(this.f50748a, abstractC3478i, abstractC3485p, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC17588k.m57407a(jLongValue, abstractC3485p, abstractC3478i);
    }

    /* renamed from: F0 */
    public final long m57439F0(SQLiteDatabase sQLiteDatabase, AbstractC3485p abstractC3485p) {
        Long lM57448Z0 = m57448Z0(sQLiteDatabase, abstractC3485p);
        if (lM57448Z0 != null) {
            return lM57448Z0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", abstractC3485p.mo15406b());
        contentValues.put(Log.FIELD_NAME_PRIORITY, Integer.valueOf(AbstractC19259a.m61811a(abstractC3485p.mo15408d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (abstractC3485p.mo15407c() != null) {
            contentValues.put("extras", Base64.encodeToString(abstractC3485p.mo15407c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    @Override // p348jz.InterfaceC17574d
    /* renamed from: G0 */
    public void mo57379G0(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m57414L1(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            m57450f1(new b() { // from class: jz.l0
                @Override // p348jz.C17593m0.b
                public final Object apply(Object obj) {
                    return C17593m0.m57428n(this.f50755a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    /* renamed from: G1 */
    public final byte[] m57440G1(long j11) {
        return (byte[]) m57416N1(m57443Q0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j11)}, null, null, "sequence_num"), new b() { // from class: jz.b0
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57409E((Cursor) obj);
            }
        });
    }

    /* renamed from: I1 */
    public final Object m57441I1(d dVar, b bVar) {
        long jMo60954a = this.f50763c.mo60954a();
        while (true) {
            try {
                return dVar.mo57387a();
            } catch (SQLiteDatabaseLockedException e11) {
                if (this.f50763c.mo60954a() >= this.f50764d.mo57361b() + jMo60954a) {
                    return bVar.apply(e11);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* renamed from: L0 */
    public long m57442L0() {
        return m57446W0() * m57445V();
    }

    @Override // p348jz.InterfaceC17574d
    /* renamed from: M */
    public Iterable mo57380M() {
        return (Iterable) m57450f1(new b() { // from class: jz.g0
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57410G((SQLiteDatabase) obj);
            }
        });
    }

    /* renamed from: Q0 */
    public SQLiteDatabase m57443Q0() {
        final C17611v0 c17611v0 = this.f50761a;
        Objects.requireNonNull(c17611v0);
        return (SQLiteDatabase) m57441I1(new d() { // from class: jz.e0
            @Override // p348jz.C17593m0.d
            /* renamed from: a */
            public final Object mo57387a() {
                return c17611v0.getWritableDatabase();
            }
        }, new b() { // from class: jz.f0
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57426k((Throwable) obj);
            }
        });
    }

    /* renamed from: T0 */
    public final C14315b m57444T0() {
        return C14315b.m50483b().m50486b(C14317d.m50493c().m50497b(m57442L0()).m50498c(AbstractC17576e.f50743a.mo57365f()).m50496a()).m50485a();
    }

    /* renamed from: V */
    public final long m57445V() {
        return m57443Q0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    /* renamed from: W0 */
    public final long m57446W0() {
        return m57443Q0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    /* renamed from: Y0 */
    public final C14318e m57447Y0() {
        final long jMo60954a = this.f50762b.mo60954a();
        return (C14318e) m57450f1(new b() { // from class: jz.c0
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57436w0(jMo60954a, (SQLiteDatabase) obj);
            }
        });
    }

    /* renamed from: Z0 */
    public final Long m57448Z0(SQLiteDatabase sQLiteDatabase, AbstractC3485p abstractC3485p) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(abstractC3485p.mo15406b(), String.valueOf(AbstractC19259a.m61811a(abstractC3485p.mo15408d()))));
        if (abstractC3485p.mo15407c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(abstractC3485p.mo15407c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) m57416N1(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: jz.n
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57418U((Cursor) obj);
            }
        });
    }

    @Override // p348jz.InterfaceC17572c
    /* renamed from: a */
    public void mo57375a() {
        m57450f1(new b() { // from class: jz.q
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57432s0(this.f50777a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // kz.InterfaceC18813a
    /* renamed from: b */
    public Object mo57449b(InterfaceC18813a.a aVar) {
        SQLiteDatabase sQLiteDatabaseM57443Q0 = m57443Q0();
        m57437D0(sQLiteDatabaseM57443Q0);
        try {
            Object objExecute = aVar.execute();
            sQLiteDatabaseM57443Q0.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseM57443Q0.endTransaction();
        }
    }

    @Override // p348jz.InterfaceC17572c
    /* renamed from: c */
    public C14314a mo57376c() {
        final C14314a.a aVarM50472e = C14314a.m50472e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (C14314a) m57450f1(new b() { // from class: jz.t
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57434t0(this.f50782a, str, map, aVarM50472e, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p348jz.InterfaceC17574d
    public int cleanUp() {
        final long jMo60954a = this.f50762b.mo60954a() - this.f50764d.mo57362c();
        return ((Integer) m57450f1(new b() { // from class: jz.j0
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57429q0(this.f50752a, jMo60954a, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f50761a.close();
    }

    @Override // p348jz.InterfaceC17572c
    /* renamed from: e */
    public void mo57377e(final long j11, final LogEventDropped.Reason reason, final String str) {
        m57450f1(new b() { // from class: jz.r
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57420d0(str, reason, j11, (SQLiteDatabase) obj);
            }
        });
    }

    /* renamed from: f1 */
    public Object m57450f1(b bVar) {
        SQLiteDatabase sQLiteDatabaseM57443Q0 = m57443Q0();
        sQLiteDatabaseM57443Q0.beginTransaction();
        try {
            Object objApply = bVar.apply(sQLiteDatabaseM57443Q0);
            sQLiteDatabaseM57443Q0.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM57443Q0.endTransaction();
        }
    }

    @Override // p348jz.InterfaceC17574d
    /* renamed from: g0 */
    public boolean mo57381g0(final AbstractC3485p abstractC3485p) {
        return ((Boolean) m57450f1(new b() { // from class: jz.o
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57431s(this.f50773a, abstractC3485p, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // p348jz.InterfaceC17574d
    /* renamed from: h1 */
    public long mo57382h1(AbstractC3485p abstractC3485p) {
        return ((Long) m57416N1(m57443Q0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{abstractC3485p.mo15406b(), String.valueOf(AbstractC19259a.m61811a(abstractC3485p.mo15408d()))}), new b() { // from class: jz.h0
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57435v0((Cursor) obj);
            }
        })).longValue();
    }

    /* renamed from: k1 */
    public final boolean m57451k1() {
        return m57446W0() * m57445V() >= this.f50764d.mo57365f();
    }

    /* renamed from: n1 */
    public final List m57452n1(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC17588k abstractC17588k = (AbstractC17588k) listIterator.next();
            if (map.containsKey(Long.valueOf(abstractC17588k.mo57373c()))) {
                AbstractC3478i.a aVarM15427p = abstractC17588k.mo57372b().m15427p();
                for (c cVar : (Set) map.get(Long.valueOf(abstractC17588k.mo57373c()))) {
                    aVarM15427p.m15430c(cVar.f50766a, cVar.f50767b);
                }
                listIterator.set(AbstractC17588k.m57407a(abstractC17588k.mo57373c(), abstractC17588k.mo57374d(), aVarM15427p.mo15383d()));
            }
        }
        return list;
    }

    /* renamed from: r1 */
    public final List m57453r1(SQLiteDatabase sQLiteDatabase, final AbstractC3485p abstractC3485p, int i11) {
        final ArrayList arrayList = new ArrayList();
        Long lM57448Z0 = m57448Z0(sQLiteDatabase, abstractC3485p);
        if (lM57448Z0 == null) {
            return arrayList;
        }
        m57416N1(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lM57448Z0.toString()}, null, null, null, String.valueOf(i11)), new b() { // from class: jz.x
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57430r0(this.f50802a, arrayList, abstractC3485p, (Cursor) obj);
            }
        });
        return arrayList;
    }

    /* renamed from: u1 */
    public final Map m57454u1(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(((AbstractC17588k) list.get(i11)).mo57373c());
            if (i11 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        m57416N1(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new b() { // from class: jz.z
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57424i0(map, (Cursor) obj);
            }
        });
        return map;
    }

    @Override // p348jz.InterfaceC17574d
    /* renamed from: w */
    public void mo57383w(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            m57443Q0().compileStatement("DELETE FROM events WHERE _id in " + m57414L1(iterable)).execute();
        }
    }

    @Override // p348jz.InterfaceC17574d
    /* renamed from: w1 */
    public void mo57384w1(final AbstractC3485p abstractC3485p, final long j11) {
        m57450f1(new b() { // from class: jz.p
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57433t(j11, abstractC3485p, (SQLiteDatabase) obj);
            }
        });
    }

    /* renamed from: x0 */
    public final LogEventDropped.Reason m57455x0(int i11) {
        LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
        if (i11 == reason.getNumber()) {
            return reason;
        }
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (i11 == reason2.getNumber()) {
            return reason2;
        }
        LogEventDropped.Reason reason3 = LogEventDropped.Reason.CACHE_FULL;
        if (i11 == reason3.getNumber()) {
            return reason3;
        }
        LogEventDropped.Reason reason4 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (i11 == reason4.getNumber()) {
            return reason4;
        }
        LogEventDropped.Reason reason5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (i11 == reason5.getNumber()) {
            return reason5;
        }
        LogEventDropped.Reason reason6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (i11 == reason6.getNumber()) {
            return reason6;
        }
        LogEventDropped.Reason reason7 = LogEventDropped.Reason.SERVER_ERROR;
        if (i11 == reason7.getNumber()) {
            return reason7;
        }
        AbstractC14656a.m51651b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i11));
        return reason;
    }

    @Override // p348jz.InterfaceC17574d
    /* renamed from: z */
    public Iterable mo57385z(final AbstractC3485p abstractC3485p) {
        return (Iterable) m57450f1(new b() { // from class: jz.m
            @Override // p348jz.C17593m0.b
            public final Object apply(Object obj) {
                return C17593m0.m57422h(this.f50758a, abstractC3485p, (SQLiteDatabase) obj);
            }
        });
    }
}
