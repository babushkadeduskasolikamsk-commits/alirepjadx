package com.google.android.gms.measurement.internal;

import android.app.BroadcastOptions;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.C1377a;
import com.google.android.gms.internal.measurement.AbstractC9280e1;
import com.google.android.gms.internal.measurement.AbstractC9614y0;
import com.google.android.gms.internal.measurement.C9250c5;
import com.google.android.gms.internal.measurement.C9343hd;
import com.google.android.gms.internal.measurement.C9369j6;
import com.google.android.gms.internal.measurement.C9377je;
import com.google.android.gms.internal.measurement.C9386k6;
import com.google.android.gms.internal.measurement.C9404l7;
import com.google.android.gms.internal.measurement.C9421m7;
import com.google.android.gms.internal.measurement.C9437n6;
import com.google.android.gms.internal.measurement.C9453o5;
import com.google.android.gms.internal.measurement.C9454o6;
import com.google.android.gms.internal.measurement.C9521s5;
import com.google.android.gms.internal.measurement.C9556u6;
import com.google.android.gms.internal.measurement.C9572v6;
import com.google.android.gms.internal.measurement.zzin;
import com.google.android.gms.internal.measurement.zzmq;
import com.google.firebase.messaging.Constants;
import d00.AbstractC13910m;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.LongCompanionObject;
import n00.AbstractC19273g;
import n00.InterfaceC19272f;
import p00.C20001d;

/* renamed from: com.google.android.gms.measurement.internal.ge */
/* loaded from: classes5.dex */
public final class C10472ge implements InterfaceC10514j8 {

    /* renamed from: K */
    public static volatile C10472ge f31705K;

    /* renamed from: A */
    public long f31706A;

    /* renamed from: B */
    public final Map f31707B;

    /* renamed from: C */
    public final Map f31708C;

    /* renamed from: D */
    public final Map f31709D;

    /* renamed from: F */
    public C10724wa f31711F;

    /* renamed from: G */
    public String f31712G;

    /* renamed from: H */
    public AbstractC10697v f31713H;

    /* renamed from: I */
    public long f31714I;

    /* renamed from: a */
    public final C10704v6 f31716a;

    /* renamed from: b */
    public final C10766z5 f31717b;

    /* renamed from: c */
    public C10649s f31718c;

    /* renamed from: d */
    public C10400c6 f31719d;

    /* renamed from: e */
    public C10567md f31720e;

    /* renamed from: f */
    public C10425e f31721f;

    /* renamed from: g */
    public final C10552le f31722g;

    /* renamed from: h */
    public C10676ta f31723h;

    /* renamed from: i */
    public C10630qc f31724i;

    /* renamed from: j */
    public final C10679td f31725j;

    /* renamed from: k */
    public C10544l6 f31726k;

    /* renamed from: l */
    public final C10433e7 f31727l;

    /* renamed from: n */
    public boolean f31729n;

    /* renamed from: o */
    public long f31730o;

    /* renamed from: p */
    public List f31731p;

    /* renamed from: r */
    public int f31733r;

    /* renamed from: s */
    public int f31734s;

    /* renamed from: t */
    public boolean f31735t;

    /* renamed from: u */
    public boolean f31736u;

    /* renamed from: v */
    public boolean f31737v;

    /* renamed from: w */
    public FileLock f31738w;

    /* renamed from: x */
    public FileChannel f31739x;

    /* renamed from: y */
    public List f31740y;

    /* renamed from: z */
    public List f31741z;

    /* renamed from: m */
    public final AtomicBoolean f31728m = new AtomicBoolean(false);

    /* renamed from: q */
    public final Deque f31732q = new LinkedList();

    /* renamed from: E */
    public final Map f31710E = new HashMap();

    /* renamed from: J */
    public final InterfaceC10600oe f31715J = new C10392be(this);

    public C10472ge(C10488he c10488he, C10433e7 c10433e7) {
        AbstractC13910m.m49335l(c10488he);
        this.f31727l = C10433e7.m36866O(c10488he.f31763a, null, null);
        this.f31706A = -1L;
        this.f31725j = new C10679td(this);
        C10552le c10552le = new C10552le(this);
        c10552le.m37472k();
        this.f31722g = c10552le;
        C10766z5 c10766z5 = new C10766z5(this);
        c10766z5.m37472k();
        this.f31717b = c10766z5;
        C10704v6 c10704v6 = new C10704v6(this);
        c10704v6.m37472k();
        this.f31716a = c10704v6;
        this.f31707B = new HashMap();
        this.f31708C = new HashMap();
        this.f31709D = new HashMap();
        mo36888b().m36705t(new RunnableC10695ud(this, c10488he));
    }

    /* renamed from: F */
    public static C10472ge m36964F(Context context) {
        AbstractC13910m.m49335l(context);
        AbstractC13910m.m49335l(context.getApplicationContext());
        if (f31705K == null) {
            synchronized (C10472ge.class) {
                try {
                    if (f31705K == null) {
                        f31705K = new C10472ge((C10488he) AbstractC13910m.m49335l(new C10488he(context)), null);
                    }
                } finally {
                }
            }
        }
        return f31705K;
    }

    /* renamed from: G */
    public static final void m36965G(C9369j6 c9369j6, String str) {
        List listM35052v = c9369j6.m35052v();
        for (int i11 = 0; i11 < listM35052v.size(); i11++) {
            if (str.equals(((C9454o6) listM35052v.get(i11)).m35298D())) {
                c9369j6.m35044E(i11);
                return;
            }
        }
    }

    /* renamed from: P */
    public static String m36966P(Map map, String str) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    /* renamed from: V */
    public static void m36967V(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT < 34) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        }
    }

    /* renamed from: W */
    public static final boolean m36968W(zzr zzrVar) {
        return !TextUtils.isEmpty(zzrVar.f32581b);
    }

    /* renamed from: X */
    public static final void m36969X(C9572v6 c9572v6) {
        c9572v6.m35816l1(LongCompanionObject.MAX_VALUE);
        c9572v6.m35820n1(Long.MIN_VALUE);
        for (int i11 = 0; i11 < c9572v6.m35778R0(); i11++) {
            C9386k6 c9386k6M35780S0 = c9572v6.m35780S0(i11);
            if (c9386k6M35780S0.m35092H() < c9572v6.m35814k1()) {
                c9572v6.m35816l1(c9386k6M35780S0.m35092H());
            }
            if (c9386k6M35780S0.m35092H() > c9572v6.m35818m1()) {
                c9572v6.m35820n1(c9386k6M35780S0.m35092H());
            }
        }
    }

    /* renamed from: Y */
    public static final AbstractC10647rd m36970Y(AbstractC10647rd abstractC10647rd) {
        if (abstractC10647rd == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (abstractC10647rd.m37470i()) {
            return abstractC10647rd;
        }
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC10647rd.getClass())));
    }

    /* renamed from: Z */
    public static final Boolean m36971Z(zzr zzrVar) {
        Boolean bool = zzrVar.f32595p;
        String str = zzrVar.f32577C;
        if (!TextUtils.isEmpty(str)) {
            zzjh zzjhVarM37695a = C10748y2.m37694c(str).m37695a();
            zzjh zzjhVar = zzjh.UNINITIALIZED;
            int iOrdinal = zzjhVarM37695a.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                return null;
            }
            if (iOrdinal == 2) {
                return Boolean.TRUE;
            }
            if (iOrdinal == 3) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    /* renamed from: z0 */
    public static final void m36973z0(C9369j6 c9369j6, int i11, String str) {
        List listM35052v = c9369j6.m35052v();
        for (int i12 = 0; i12 < listM35052v.size(); i12++) {
            if ("_err".equals(((C9454o6) listM35052v.get(i12)).m35298D())) {
                return;
            }
        }
        C9437n6 c9437n6M35295O = C9454o6.m35295O();
        c9437n6M35295O.m35224w("_err");
        c9437n6M35295O.m35215A(i11);
        C9454o6 c9454o6 = (C9454o6) c9437n6M35295O.m35209r();
        C9437n6 c9437n6M35295O2 = C9454o6.m35295O();
        c9437n6M35295O2.m35224w("_ev");
        c9437n6M35295O2.m35226y(str);
        C9454o6 c9454o62 = (C9454o6) c9437n6M35295O2.m35209r();
        c9369j6.m35040A(c9454o6);
        c9369j6.m35040A(c9454o62);
    }

    /* renamed from: A */
    public final void m36974A(C10384b6 c10384b6) {
        mo36888b().mo36698h();
        if (TextUtils.isEmpty(c10384b6.m36817r0())) {
            m36976B((String) AbstractC13910m.m49335l(c10384b6.m36811o0()), 204, null, null, null);
            return;
        }
        String str = (String) AbstractC13910m.m49335l(c10384b6.m36811o0());
        mo36887a().m37588w().m37557b("Fetching remote configuration", str);
        C9250c5 c9250c5M37631w = m36981D0().m37631w(str);
        String strM37633y = m36981D0().m37633y(str);
        C1377a c1377a = null;
        if (c9250c5M37631w != null) {
            if (!TextUtils.isEmpty(strM37633y)) {
                c1377a = new C1377a();
                c1377a.put("If-Modified-Since", strM37633y);
            }
            String strM37634z = m36981D0().m37634z(str);
            if (!TextUtils.isEmpty(strM37634z)) {
                if (c1377a == null) {
                    c1377a = new C1377a();
                }
                c1377a.put("If-None-Match", strM37634z);
            }
        }
        this.f31735t = true;
        m36983E0().m37700o(c10384b6, c1377a, new InterfaceC10719w5() { // from class: com.google.android.gms.measurement.internal.fe
            @Override // com.google.android.gms.measurement.internal.InterfaceC10719w5
            /* renamed from: a */
            public final /* synthetic */ void mo36938a(String str2, int i11, Throwable th2, byte[] bArr, Map map) {
                this.f31679a.m36976B(str2, i11, th2, bArr, map);
            }
        });
    }

    /* renamed from: A0 */
    public final void m36975A0() {
        mo36888b().mo36698h();
        m36984F0().m37544u();
        C10649s c10649sM36984F0 = m36984F0();
        c10649sM36984F0.mo36698h();
        c10649sM36984F0.m37471j();
        if (c10649sM36984F0.m37531e0()) {
            C10718w4 c10718w4 = AbstractC10734x4.f32428w0;
            if (((Long) c10718w4.m37656b(null)).longValue() != 0) {
                SQLiteDatabase sQLiteDatabaseM37549w0 = c10649sM36984F0.m37549w0();
                C10433e7 c10433e7 = c10649sM36984F0.f31753a;
                int iDelete = sQLiteDatabaseM37549w0.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(c10433e7.mo36891e().currentTimeMillis()), String.valueOf(c10718w4.m37656b(null))});
                if (iDelete > 0) {
                    c10433e7.mo36887a().m37588w().m37557b("Deleted stale trigger uris. rowsDeleted", Integer.valueOf(iDelete));
                }
            }
        }
        if (this.f31724i.f32088h.m36933a() == 0) {
            this.f31724i.f32088h.m36934b(mo36891e().currentTimeMillis());
        }
        m37003Q();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m36976B(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map r11) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10472ge.m36976B(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    /* renamed from: B0 */
    public final C10521k m36977B0() {
        return ((C10433e7) AbstractC13910m.m49335l(this.f31727l)).m36904w();
    }

    /* renamed from: C */
    public final void m36978C(Runnable runnable) {
        mo36888b().mo36698h();
        if (this.f31731p == null) {
            this.f31731p = new ArrayList();
        }
        this.f31731p.add(runnable);
    }

    /* renamed from: C0 */
    public final C10679td m36979C0() {
        return this.f31725j;
    }

    /* renamed from: D */
    public final void m36980D() {
        mo36888b().mo36698h();
        m37001O0();
        if (this.f31729n) {
            return;
        }
        this.f31729n = true;
        if (m36982E()) {
            FileChannel fileChannel = this.f31739x;
            mo36888b().mo36698h();
            int i11 = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                mo36887a().m37580o().m37556a("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int i12 = fileChannel.read(byteBufferAllocate);
                    if (i12 == 4) {
                        byteBufferAllocate.flip();
                        i11 = byteBufferAllocate.getInt();
                    } else if (i12 != -1) {
                        mo36887a().m37583r().m37557b("Unexpected data length. Bytes read", Integer.valueOf(i12));
                    }
                } catch (IOException e11) {
                    mo36887a().m37580o().m37557b("Failed to read from channel", e11);
                }
            }
            int iM37072t = this.f31727l.m36883L().m37072t();
            mo36888b().mo36698h();
            if (i11 > iM37072t) {
                mo36887a().m37580o().m37558c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i11), Integer.valueOf(iM37072t));
                return;
            }
            if (i11 < iM37072t) {
                FileChannel fileChannel2 = this.f31739x;
                mo36888b().mo36698h();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    mo36887a().m37580o().m37556a("Bad channel to read from");
                } else {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                    byteBufferAllocate2.putInt(iM37072t);
                    byteBufferAllocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(byteBufferAllocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            mo36887a().m37580o().m37557b("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        mo36887a().m37588w().m37558c("Storage version upgraded. Previous, current version", Integer.valueOf(i11), Integer.valueOf(iM37072t));
                        return;
                    } catch (IOException e12) {
                        mo36887a().m37580o().m37557b("Failed to write to channel", e12);
                    }
                }
                mo36887a().m37580o().m37558c("Storage version upgrade failed. Previous, current version", Integer.valueOf(i11), Integer.valueOf(iM37072t));
            }
        }
    }

    /* renamed from: D0 */
    public final C10704v6 m36981D0() {
        C10704v6 c10704v6 = this.f31716a;
        m36970Y(c10704v6);
        return c10704v6;
    }

    /* renamed from: E */
    public final boolean m36982E() throws IOException {
        mo36888b().mo36698h();
        FileLock fileLock = this.f31738w;
        if (fileLock != null && fileLock.isValid()) {
            mo36887a().m37588w().m37556a("Storage concurrent access okay");
            return true;
        }
        this.f31718c.f31753a.m36904w();
        File filesDir = this.f31727l.mo36890d().getFilesDir();
        AbstractC9614y0.m36170a();
        AbstractC9280e1 abstractC9280e1 = AbstractC9280e1.f29003a;
        try {
            FileChannel channel = new RandomAccessFile(new File(new File(filesDir, "google_app_measurement.db").getPath()), "rw").getChannel();
            this.f31739x = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.f31738w = fileLockTryLock;
            if (fileLockTryLock != null) {
                mo36887a().m37588w().m37556a("Storage concurrent access okay");
                return true;
            }
            mo36887a().m37580o().m37556a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e11) {
            mo36887a().m37580o().m37557b("Failed to acquire storage lock", e11);
            return false;
        } catch (IOException e12) {
            mo36887a().m37580o().m37557b("Failed to access storage lock file", e12);
            return false;
        } catch (OverlappingFileLockException e13) {
            mo36887a().m37583r().m37557b("Storage lock already acquired", e13);
            return false;
        }
    }

    /* renamed from: E0 */
    public final C10766z5 m36983E0() {
        C10766z5 c10766z5 = this.f31717b;
        m36970Y(c10766z5);
        return c10766z5;
    }

    /* renamed from: F0 */
    public final C10649s m36984F0() {
        C10649s c10649s = this.f31718c;
        m36970Y(c10649s);
        return c10649s;
    }

    /* renamed from: G0 */
    public final C10400c6 m36985G0() {
        C10400c6 c10400c6 = this.f31719d;
        if (c10400c6 != null) {
            return c10400c6;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    /* renamed from: H */
    public final int m36986H(String str, C10537l c10537l) {
        zzjj zzjjVar;
        zzjh zzjhVarM37623m;
        C10704v6 c10704v6 = this.f31716a;
        if (c10704v6.m37620R(str) == null) {
            c10537l.m37174c(zzjj.AD_PERSONALIZATION, zzam.FAILSAFE);
            return 1;
        }
        C10384b6 c10384b6M37508L0 = m36984F0().m37508L0(str);
        if (c10384b6M37508L0 != null && C10748y2.m37694c(c10384b6M37508L0.m36760I()).m37695a() == zzjh.POLICY && (zzjhVarM37623m = c10704v6.m37623m(str, (zzjjVar = zzjj.AD_PERSONALIZATION))) != zzjh.UNINITIALIZED) {
            c10537l.m37174c(zzjjVar, zzam.REMOTE_ENFORCED_DEFAULT);
            return zzjhVarM37623m == zzjh.GRANTED ? 0 : 1;
        }
        zzjj zzjjVar2 = zzjj.AD_PERSONALIZATION;
        c10537l.m37174c(zzjjVar2, zzam.REMOTE_DEFAULT);
        return c10704v6.m37618P(str, zzjjVar2) ? 0 : 1;
    }

    /* renamed from: H0 */
    public final C10567md m36987H0() {
        C10567md c10567md = this.f31720e;
        m36970Y(c10567md);
        return c10567md;
    }

    /* renamed from: I */
    public final Map m36988I(C9386k6 c9386k6) {
        HashMap map = new HashMap();
        m36993K0();
        for (Map.Entry entry : C10552le.m37227t(c9386k6, "gad_").entrySet()) {
            map.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }

    /* renamed from: I0 */
    public final C10425e m36989I0() {
        C10425e c10425e = this.f31721f;
        m36970Y(c10425e);
        return c10425e;
    }

    /* renamed from: J */
    public final AbstractC10697v m36990J() {
        if (this.f31713H == null) {
            this.f31713H = new C10743xd(this, this.f31727l);
        }
        return this.f31713H;
    }

    /* renamed from: J0 */
    public final C10676ta m36991J0() {
        C10676ta c10676ta = this.f31723h;
        m36970Y(c10676ta);
        return c10676ta;
    }

    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void m37048u0() {
        mo36888b().mo36698h();
        if (this.f31732q.isEmpty() || m36990J().m37595c()) {
            return;
        }
        long jMax = Math.max(0L, ((Integer) AbstractC10734x4.f32325C0.m37656b(null)).intValue() - (mo36891e().elapsedRealtime() - this.f31714I));
        mo36887a().m37588w().m37557b("Scheduling notify next app runnable, delay in ms", Long.valueOf(jMax));
        m36990J().m37594b(jMax);
    }

    /* renamed from: K0 */
    public final C10552le m36993K0() {
        C10552le c10552le = this.f31722g;
        m36970Y(c10552le);
        return c10552le;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: L */
    public final boolean m36994L(java.lang.String r46, long r47) {
        /*
            Method dump skipped, instructions count: 3749
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10472ge.m36994L(java.lang.String, long):boolean");
    }

    /* renamed from: L0 */
    public final C10630qc m36995L0() {
        return this.f31724i;
    }

    /* renamed from: M */
    public final void m36996M(C9572v6 c9572v6, long j11, boolean z11) {
        Object obj;
        String str = true != z11 ? "_lte" : "_se";
        C10584ne c10584neM37492D0 = m36984F0().m37492D0(c9572v6.m35754F(), str);
        C10584ne c10584ne = (c10584neM37492D0 == null || (obj = c10584neM37492D0.f31996e) == null) ? new C10584ne(c9572v6.m35754F(), "auto", str, mo36891e().currentTimeMillis(), Long.valueOf(j11)) : new C10584ne(c9572v6.m35754F(), "auto", str, mo36891e().currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j11));
        C9404l7 c9404l7M35166N = C9421m7.m35166N();
        c9404l7M35166N.m35141w(str);
        c9404l7M35166N.m35140v(mo36891e().currentTimeMillis());
        Object obj2 = c10584ne.f31996e;
        c9404l7M35166N.m35144z(((Long) obj2).longValue());
        C9421m7 c9421m7 = (C9421m7) c9404l7M35166N.m35209r();
        int iM37220X = C10552le.m37220X(c9572v6, str);
        if (iM37220X >= 0) {
            c9572v6.m35800d1(iM37220X, c9421m7);
        } else {
            c9572v6.m35802e1(c9421m7);
        }
        if (j11 > 0) {
            m36984F0().m37490C0(c10584ne);
            mo36887a().m37588w().m37558c("Updated engagement user property. scope, value", true != z11 ? "lifetime" : "session-scoped", obj2);
        }
    }

    /* renamed from: M0 */
    public final C10575n5 m36997M0() {
        return this.f31727l.m36875D();
    }

    /* renamed from: N */
    public final boolean m36998N(C9369j6 c9369j6, C9369j6 c9369j62) {
        AbstractC13910m.m49324a("_e".equals(c9369j6.m35045F()));
        m36993K0();
        C9454o6 c9454o6M37225r = C10552le.m37225r((C9386k6) c9369j6.m35209r(), "_sc");
        String strM35300F = c9454o6M37225r == null ? null : c9454o6M37225r.m35300F();
        m36993K0();
        C9454o6 c9454o6M37225r2 = C10552le.m37225r((C9386k6) c9369j62.m35209r(), "_pc");
        String strM35300F2 = c9454o6M37225r2 != null ? c9454o6M37225r2.m35300F() : null;
        if (strM35300F2 == null || !strM35300F2.equals(strM35300F)) {
            return false;
        }
        AbstractC13910m.m49324a("_e".equals(c9369j6.m35045F()));
        m36993K0();
        C9454o6 c9454o6M37225r3 = C10552le.m37225r((C9386k6) c9369j6.m35209r(), "_et");
        if (c9454o6M37225r3 == null || !c9454o6M37225r3.m35301G() || c9454o6M37225r3.m35302H() <= 0) {
            return true;
        }
        long jM35302H = c9454o6M37225r3.m35302H();
        m36993K0();
        C9454o6 c9454o6M37225r4 = C10552le.m37225r((C9386k6) c9369j62.m35209r(), "_et");
        if (c9454o6M37225r4 != null && c9454o6M37225r4.m35302H() > 0) {
            jM35302H += c9454o6M37225r4.m35302H();
        }
        m36993K0();
        C10552le.m37222o(c9369j62, "_et", Long.valueOf(jM35302H));
        m36993K0();
        C10552le.m37222o(c9369j6, "_fr", 1L);
        return true;
    }

    /* renamed from: N0 */
    public final C10616pe m36999N0() {
        return ((C10433e7) AbstractC13910m.m49335l(this.f31727l)).m36874C();
    }

    /* renamed from: O */
    public final boolean m37000O() {
        mo36888b().mo36698h();
        m37001O0();
        return m36984F0().m37487B() || !TextUtils.isEmpty(m36984F0().m37539r());
    }

    /* renamed from: O0 */
    public final void m37001O0() {
        if (!this.f31728m.get()) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    /* renamed from: P0 */
    public final void m37002P0(zzr zzrVar) {
        mo36888b().mo36698h();
        m37001O0();
        String str = zzrVar.f32580a;
        AbstractC13910m.m49329f(str);
        C10546l8 c10546l8M37191f = C10546l8.m37191f(zzrVar.f32598s, zzrVar.f32603x);
        m37019g(str);
        mo36887a().m37588w().m37558c("Setting storage consent for package", str, c10546l8M37191f);
        m37017f(str, c10546l8M37191f);
    }

    /* renamed from: Q */
    public final void m37003Q() {
        long jMax;
        long jMax2;
        mo36888b().mo36698h();
        m37001O0();
        if (this.f31730o > 0) {
            long jAbs = 3600000 - Math.abs(mo36891e().elapsedRealtime() - this.f31730o);
            if (jAbs > 0) {
                mo36887a().m37588w().m37557b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                m36985G0().m36846b();
                m36987H0().m37256n();
                return;
            }
            this.f31730o = 0L;
        }
        if (!this.f31727l.m36899m() || !m37000O()) {
            mo36887a().m37588w().m37556a("Nothing to upload or uploading impossible");
            m36985G0().m36846b();
            m36987H0().m37256n();
            return;
        }
        long jCurrentTimeMillis = mo36891e().currentTimeMillis();
        m36977B0();
        long jMax3 = Math.max(0L, ((Long) AbstractC10734x4.f32350P.m37656b(null)).longValue());
        boolean z11 = true;
        if (!m36984F0().m37491D() && !m36984F0().m37541s()) {
            z11 = false;
        }
        if (z11) {
            String strM37153i = m36977B0().m37153i();
            if (TextUtils.isEmpty(strM37153i) || ".none.".equals(strM37153i)) {
                m36977B0();
                jMax = Math.max(0L, ((Long) AbstractC10734x4.f32338J.m37656b(null)).longValue());
            } else {
                m36977B0();
                jMax = Math.max(0L, ((Long) AbstractC10734x4.f32340K.m37656b(null)).longValue());
            }
        } else {
            m36977B0();
            jMax = Math.max(0L, ((Long) AbstractC10734x4.f32336I.m37656b(null)).longValue());
        }
        long jM36933a = this.f31724i.f32088h.m36933a();
        long jM36933a2 = this.f31724i.f32089i.m36933a();
        long j11 = 0;
        boolean z12 = z11;
        long jMax4 = Math.max(m36984F0().m37552y(), m36984F0().m37485A());
        if (jMax4 == 0) {
            jMax2 = 0;
        } else {
            long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
            long jAbs3 = jCurrentTimeMillis - Math.abs(jM36933a - jCurrentTimeMillis);
            long jAbs4 = jCurrentTimeMillis - Math.abs(jM36933a2 - jCurrentTimeMillis);
            jMax2 = jMax3 + jAbs2;
            long jMax5 = Math.max(jAbs3, jAbs4);
            if (z12 && jMax5 > 0) {
                jMax2 = Math.min(jAbs2, jMax5) + jMax;
            }
            if (!m36993K0().m37241S(jMax5, jMax)) {
                jMax2 = jMax5 + jMax;
            }
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i11 = 0;
                while (true) {
                    m36977B0();
                    if (i11 >= Math.min(20, Math.max(0, ((Integer) AbstractC10734x4.f32354R.m37656b(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    m36977B0();
                    jMax2 += Math.max(j11, ((Long) AbstractC10734x4.f32352Q.m37656b(null)).longValue()) * (1 << i11);
                    if (jMax2 > jAbs4) {
                        break;
                    }
                    i11++;
                    j11 = 0;
                }
            }
            j11 = 0;
        }
        if (jMax2 == j11) {
            mo36887a().m37588w().m37556a("Next upload time is 0");
            m36985G0().m36846b();
            m36987H0().m37256n();
            return;
        }
        if (!m36983E0().m37698m()) {
            mo36887a().m37588w().m37556a("No network");
            m36985G0().m36845a();
            m36987H0().m37256n();
            return;
        }
        long jM36933a3 = this.f31724i.f32087g.m36933a();
        m36977B0();
        long jMax6 = Math.max(0L, ((Long) AbstractC10734x4.f32332G.m37656b(null)).longValue());
        if (!m36993K0().m37241S(jM36933a3, jMax6)) {
            jMax2 = Math.max(jMax2, jM36933a3 + jMax6);
        }
        m36985G0().m36846b();
        long jCurrentTimeMillis2 = jMax2 - mo36891e().currentTimeMillis();
        if (jCurrentTimeMillis2 <= 0) {
            m36977B0();
            jCurrentTimeMillis2 = Math.max(0L, ((Long) AbstractC10734x4.f32342L.m37656b(null)).longValue());
            this.f31724i.f32088h.m36934b(mo36891e().currentTimeMillis());
        }
        mo36887a().m37588w().m37557b("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis2));
        m36987H0().m37255m(jCurrentTimeMillis2);
    }

    /* renamed from: Q0 */
    public final void m37004Q0(zzr zzrVar) {
        mo36888b().mo36698h();
        m37001O0();
        String str = zzrVar.f32580a;
        AbstractC13910m.m49329f(str);
        C10713w c10713wM37644g = C10713w.m37644g(zzrVar.f32604y);
        mo36887a().m37588w().m37558c("Setting DMA consent for package", str, c10713wM37644g);
        mo36888b().mo36698h();
        m37001O0();
        zzjh zzjhVarM37648c = C10713w.m37645h(m37008S0(str), 100).m37648c();
        this.f31708C.put(str, c10713wM37644g);
        m36984F0().m37526Z(str, c10713wM37644g);
        zzjh zzjhVarM37648c2 = C10713w.m37645h(m37008S0(str), 100).m37648c();
        mo36888b().mo36698h();
        m37001O0();
        zzjh zzjhVar = zzjh.DENIED;
        boolean z11 = zzjhVarM37648c == zzjhVar && zzjhVarM37648c2 == zzjh.GRANTED;
        boolean z12 = zzjhVarM37648c == zzjh.GRANTED && zzjhVarM37648c2 == zzjhVar;
        if (z11 || z12) {
            mo36887a().m37588w().m37557b("Generated _dcu event for", str);
            Bundle bundle = new Bundle();
            if (m36984F0().m37512N0(m37021h(), str, false, false, false, false, false, false, false).f32002f < m36977B0().m37139E(str, AbstractC10734x4.f32410n0)) {
                bundle.putLong("_r", 1L);
                mo36887a().m37588w().m37558c("_dcu realtime event count", str, Long.valueOf(m36984F0().m37512N0(m37021h(), str, false, false, false, false, false, true, false).f32002f));
            }
            this.f31715J.mo36836c(str, "_dcu", bundle);
        }
    }

    /* renamed from: R */
    public final void m37005R() {
        mo36888b().mo36698h();
        if (this.f31735t || this.f31736u || this.f31737v) {
            mo36887a().m37588w().m37559d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f31735t), Boolean.valueOf(this.f31736u), Boolean.valueOf(this.f31737v));
            return;
        }
        mo36887a().m37588w().m37556a("Stopping uploading service(s)");
        List list = this.f31731p;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) AbstractC13910m.m49335l(this.f31731p)).clear();
    }

    /* renamed from: R0 */
    public final C10713w m37006R0(String str) {
        mo36888b().mo36698h();
        m37001O0();
        Map map = this.f31708C;
        C10713w c10713w = (C10713w) map.get(str);
        if (c10713w != null) {
            return c10713w;
        }
        C10713w c10713wM37525Y = m36984F0().m37525Y(str);
        map.put(str, c10713wM37525Y);
        return c10713wM37525Y;
    }

    /* renamed from: S */
    public final Boolean m37007S(C10384b6 c10384b6) {
        try {
            if (c10384b6.m36755F0() != -2147483648L) {
                if (c10384b6.m36755F0() == C20001d.m64268a(this.f31727l.mo36890d()).m64265e(c10384b6.m36811o0(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = C20001d.m64268a(this.f31727l.mo36890d()).m64265e(c10384b6.m36811o0(), 0).versionName;
                String strM36751D0 = c10384b6.m36751D0();
                if (strM36751D0 != null && strM36751D0.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: S0 */
    public final Bundle m37008S0(String str) {
        mo36888b().mo36698h();
        m37001O0();
        if (m36981D0().m37620R(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        C10546l8 c10546l8M37019g = m37019g(str);
        bundle.putAll(c10546l8M37019g.m37202n());
        bundle.putAll(m37010T0(str, m37006R0(str), c10546l8M37019g, new C10537l()).m37651f());
        C10584ne c10584neM37492D0 = m36984F0().m37492D0(str, "_npa");
        bundle.putString("ad_personalization", 1 != (c10584neM37492D0 != null ? c10584neM37492D0.f31996e.equals(1L) : m36986H(str, new C10537l())) ? "granted" : "denied");
        return bundle;
    }

    /* renamed from: T */
    public final zzr m37009T(String str) {
        C10384b6 c10384b6M37508L0 = m36984F0().m37508L0(str);
        if (c10384b6M37508L0 == null || TextUtils.isEmpty(c10384b6M37508L0.m36751D0())) {
            mo36887a().m37587v().m37557b("No app data available; dropping", str);
            return null;
        }
        Boolean boolM37007S = m37007S(c10384b6M37508L0);
        if (boolM37007S == null || boolM37007S.booleanValue()) {
            return new zzr(str, c10384b6M37508L0.m36817r0(), c10384b6M37508L0.m36751D0(), c10384b6M37508L0.m36755F0(), c10384b6M37508L0.m36759H0(), c10384b6M37508L0.m36763J0(), c10384b6M37508L0.m36767L0(), (String) null, c10384b6M37508L0.m36788d(), false, c10384b6M37508L0.m36829x0(), 0L, 0, c10384b6M37508L0.m36771P(), false, c10384b6M37508L0.m36773R(), c10384b6M37508L0.m36784b(), c10384b6M37508L0.m36775T(), m37019g(str).m37201l(), "", (String) null, c10384b6M37508L0.m36777V(), c10384b6M37508L0.m36779X(), m37019g(str).m37198b(), m37006R0(str).m37650e(), c10384b6M37508L0.m36785b0(), c10384b6M37508L0.m36801j0(), c10384b6M37508L0.m36805l0(), c10384b6M37508L0.m36760I(), 0L, c10384b6M37508L0.m36768M());
        }
        mo36887a().m37580o().m37557b("App version does not match; dropping. appId", C10687u5.m37575x(str));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* renamed from: T0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C10713w m37010T0(java.lang.String r10, com.google.android.gms.measurement.internal.C10713w r11, com.google.android.gms.measurement.internal.C10546l8 r12, com.google.android.gms.measurement.internal.C10537l r13) {
        /*
            r9 = this;
            com.google.android.gms.measurement.internal.v6 r0 = r9.m36981D0()
            com.google.android.gms.internal.measurement.w4 r0 = r0.m37620R(r10)
            java.lang.String r1 = "-"
            r2 = 90
            if (r0 != 0) goto L31
            com.google.android.gms.measurement.internal.zzjh r10 = r11.m37648c()
            com.google.android.gms.measurement.internal.zzjh r12 = com.google.android.gms.measurement.internal.zzjh.DENIED
            if (r10 != r12) goto L20
            int r2 = r11.m37647b()
            com.google.android.gms.measurement.internal.zzjj r10 = com.google.android.gms.measurement.internal.zzjj.AD_USER_DATA
            r13.m37173b(r10, r2)
            goto L27
        L20:
            com.google.android.gms.measurement.internal.zzjj r10 = com.google.android.gms.measurement.internal.zzjj.AD_USER_DATA
            com.google.android.gms.measurement.internal.zzam r11 = com.google.android.gms.measurement.internal.zzam.FAILSAFE
            r13.m37174c(r10, r11)
        L27:
            com.google.android.gms.measurement.internal.w r10 = new com.google.android.gms.measurement.internal.w
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r10.<init>(r11, r2, r12, r1)
            return r10
        L31:
            com.google.android.gms.measurement.internal.zzjh r0 = r11.m37648c()
            com.google.android.gms.measurement.internal.zzjh r3 = com.google.android.gms.measurement.internal.zzjh.GRANTED
            if (r0 == r3) goto L85
            com.google.android.gms.measurement.internal.zzjh r4 = com.google.android.gms.measurement.internal.zzjh.DENIED
            if (r0 != r4) goto L3e
            goto L85
        L3e:
            com.google.android.gms.measurement.internal.zzjh r11 = com.google.android.gms.measurement.internal.zzjh.POLICY
            if (r0 != r11) goto L55
            com.google.android.gms.measurement.internal.v6 r11 = r9.f31716a
            com.google.android.gms.measurement.internal.zzjj r0 = com.google.android.gms.measurement.internal.zzjj.AD_USER_DATA
            com.google.android.gms.measurement.internal.zzjh r11 = r11.m37623m(r10, r0)
            com.google.android.gms.measurement.internal.zzjh r5 = com.google.android.gms.measurement.internal.zzjh.UNINITIALIZED
            if (r11 == r5) goto L55
            com.google.android.gms.measurement.internal.zzam r12 = com.google.android.gms.measurement.internal.zzam.REMOTE_ENFORCED_DEFAULT
            r13.m37174c(r0, r12)
            r0 = r11
            goto L8e
        L55:
            com.google.android.gms.measurement.internal.v6 r11 = r9.f31716a
            com.google.android.gms.measurement.internal.zzjj r0 = com.google.android.gms.measurement.internal.zzjj.AD_USER_DATA
            com.google.android.gms.measurement.internal.zzjj r5 = r11.m37619Q(r10, r0)
            com.google.android.gms.measurement.internal.zzjh r12 = r12.m37204p()
            r6 = 1
            if (r12 == r3) goto L66
            if (r12 != r4) goto L68
        L66:
            r7 = 1
            goto L69
        L68:
            r7 = 0
        L69:
            com.google.android.gms.measurement.internal.zzjj r8 = com.google.android.gms.measurement.internal.zzjj.AD_STORAGE
            if (r5 != r8) goto L76
            if (r7 == 0) goto L76
            com.google.android.gms.measurement.internal.zzam r11 = com.google.android.gms.measurement.internal.zzam.REMOTE_DELEGATION
            r13.m37174c(r0, r11)
            r0 = r12
            goto L8e
        L76:
            com.google.android.gms.measurement.internal.zzam r12 = com.google.android.gms.measurement.internal.zzam.REMOTE_DEFAULT
            r13.m37174c(r0, r12)
            boolean r11 = r11.m37618P(r10, r0)
            if (r6 == r11) goto L83
            r0 = r4
            goto L8e
        L83:
            r0 = r3
            goto L8e
        L85:
            int r2 = r11.m37647b()
            com.google.android.gms.measurement.internal.zzjj r11 = com.google.android.gms.measurement.internal.zzjj.AD_USER_DATA
            r13.m37173b(r11, r2)
        L8e:
            com.google.android.gms.measurement.internal.v6 r11 = r9.f31716a
            boolean r11 = r11.m37621S(r10)
            com.google.android.gms.measurement.internal.v6 r12 = r9.m36981D0()
            java.util.SortedSet r10 = r12.m37622T(r10)
            com.google.android.gms.measurement.internal.zzjh r12 = com.google.android.gms.measurement.internal.zzjh.DENIED
            if (r0 == r12) goto Lbb
            boolean r12 = r10.isEmpty()
            if (r12 == 0) goto La7
            goto Lbb
        La7:
            com.google.android.gms.measurement.internal.w r12 = new com.google.android.gms.measurement.internal.w
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            java.lang.String r1 = ""
            if (r11 == 0) goto Lb7
            java.lang.String r1 = android.text.TextUtils.join(r1, r10)
        Lb7:
            r12.<init>(r13, r2, r0, r1)
            return r12
        Lbb:
            com.google.android.gms.measurement.internal.w r10 = new com.google.android.gms.measurement.internal.w
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            r10.<init>(r12, r2, r11, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10472ge.m37010T0(java.lang.String, com.google.android.gms.measurement.internal.w, com.google.android.gms.measurement.internal.l8, com.google.android.gms.measurement.internal.l):com.google.android.gms.measurement.internal.w");
    }

    /* renamed from: U */
    public final boolean m37011U(String str, String str2) {
        C10362a0 c10362a0M37551x0 = m36984F0().m37551x0(str, str2);
        return c10362a0M37551x0 == null || c10362a0M37551x0.f31398c < 1;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10514j8
    /* renamed from: a */
    public final C10687u5 mo36887a() {
        return ((C10433e7) AbstractC13910m.m49335l(this.f31727l)).mo36887a();
    }

    /* renamed from: a0 */
    public final void m37012a0(zzr zzrVar) {
        if (this.f31740y != null) {
            ArrayList arrayList = new ArrayList();
            this.f31741z = arrayList;
            arrayList.addAll(this.f31740y);
        }
        C10649s c10649sM36984F0 = m36984F0();
        String str = (String) AbstractC13910m.m49335l(zzrVar.f32580a);
        AbstractC13910m.m49329f(str);
        c10649sM36984F0.mo36698h();
        c10649sM36984F0.m37471j();
        try {
            SQLiteDatabase sQLiteDatabaseM37549w0 = c10649sM36984F0.m37549w0();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseM37549w0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("events", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("queue", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("upload_queue", "app_id=?", strArr);
            C9343hd.m35013a();
            C10433e7 c10433e7 = c10649sM36984F0.f31753a;
            if (c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32401j1)) {
                iDelete += sQLiteDatabaseM37549w0.delete("no_data_mode_events", "app_id=?", strArr);
            }
            if (iDelete > 0) {
                c10433e7.mo36887a().m37588w().m37558c("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e11) {
            c10649sM36984F0.f31753a.mo36887a().m37580o().m37558c("Error resetting analytics data. appId, error", C10687u5.m37575x(str), e11);
        }
        if (zzrVar.f32587h) {
            m37020g0(zzrVar);
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10514j8
    /* renamed from: b */
    public final C10369a7 mo36888b() {
        return ((C10433e7) AbstractC13910m.m49335l(this.f31727l)).mo36888b();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37013b0(com.google.android.gms.measurement.internal.zzpk r22, com.google.android.gms.measurement.internal.zzr r23) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10472ge.m37013b0(com.google.android.gms.measurement.internal.zzpk, com.google.android.gms.measurement.internal.zzr):void");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10514j8
    /* renamed from: c */
    public final C10441f mo36889c() {
        return this.f31727l.mo36889c();
    }

    /* renamed from: c0 */
    public final void m37014c0(String str, zzr zzrVar) {
        mo36888b().mo36698h();
        m37001O0();
        if (m36968W(zzrVar)) {
            if (!zzrVar.f32587h) {
                m37034n0(zzrVar);
                return;
            }
            Boolean boolM36971Z = m36971Z(zzrVar);
            if ("_npa".equals(str) && boolM36971Z != null) {
                mo36887a().m37587v().m37556a("Falling back to manifest metadata value for ad personalization");
                m37013b0(new zzpk("_npa", mo36891e().currentTimeMillis(), Long.valueOf(true != boolM36971Z.booleanValue() ? 0L : 1L), "auto"), zzrVar);
                return;
            }
            C10655s5 c10655s5M37587v = mo36887a().m37587v();
            C10433e7 c10433e7 = this.f31727l;
            c10655s5M37587v.m37557b("Removing user property", c10433e7.m36875D().m37263c(str));
            m36984F0().m37543t0();
            try {
                m37034n0(zzrVar);
                if ("_id".equals(str)) {
                    m36984F0().m37488B0((String) AbstractC13910m.m49335l(zzrVar.f32580a), "_lair");
                }
                m36984F0().m37488B0((String) AbstractC13910m.m49335l(zzrVar.f32580a), str);
                m36984F0().m37545u0();
                mo36887a().m37587v().m37557b("User property removed", c10433e7.m36875D().m37263c(str));
                m36984F0().m37547v0();
            } catch (Throwable th2) {
                m36984F0().m37547v0();
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10514j8
    /* renamed from: d */
    public final Context mo36890d() {
        return this.f31727l.mo36890d();
    }

    /* renamed from: d0 */
    public final void m37015d0() {
        this.f31733r++;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10514j8
    /* renamed from: e */
    public final InterfaceC19272f mo36891e() {
        return ((C10433e7) AbstractC13910m.m49335l(this.f31727l)).mo36891e();
    }

    /* renamed from: e0 */
    public final void m37016e0() {
        this.f31734s++;
    }

    /* renamed from: f */
    public final void m37017f(String str, C10546l8 c10546l8) {
        mo36888b().mo36698h();
        m37001O0();
        this.f31707B.put(str, c10546l8);
        m36984F0().m37524X(str, c10546l8);
    }

    /* renamed from: f0 */
    public final C10433e7 m37018f0() {
        return this.f31727l;
    }

    /* renamed from: g */
    public final C10546l8 m37019g(String str) {
        C10546l8 c10546l8 = C10546l8.f31906c;
        mo36888b().mo36698h();
        m37001O0();
        C10546l8 c10546l8M37507L = (C10546l8) this.f31707B.get(str);
        if (c10546l8M37507L == null) {
            c10546l8M37507L = m36984F0().m37507L(str);
            if (c10546l8M37507L == null) {
                c10546l8M37507L = C10546l8.f31906c;
            }
            m37017f(str, c10546l8M37507L);
        }
        return c10546l8M37507L;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0328  */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37020g0(com.google.android.gms.measurement.internal.zzr r27) {
        /*
            Method dump skipped, instructions count: 1033
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10472ge.m37020g0(com.google.android.gms.measurement.internal.zzr):void");
    }

    /* renamed from: h */
    public final long m37021h() {
        long jCurrentTimeMillis = mo36891e().currentTimeMillis();
        C10630qc c10630qc = this.f31724i;
        c10630qc.m37471j();
        c10630qc.mo36698h();
        C10448f6 c10448f6 = c10630qc.f32090j;
        long jM36933a = c10448f6.m36933a();
        if (jM36933a == 0) {
            jM36933a = c10630qc.f31753a.m36874C().m37442q0().nextInt(86400000) + 1;
            c10448f6.m36934b(jM36933a);
        }
        return ((((jCurrentTimeMillis + jM36933a) / 1000) / 60) / 60) / 24;
    }

    /* renamed from: h0 */
    public final void m37022h0(zzr zzrVar) throws Throwable {
        mo36888b().mo36698h();
        m37001O0();
        AbstractC13910m.m49335l(zzrVar);
        String str = zzrVar.f32580a;
        AbstractC13910m.m49329f(str);
        int i11 = 0;
        if (m36977B0().m37142H(null, AbstractC10734x4.f32321A0)) {
            long jCurrentTimeMillis = mo36891e().currentTimeMillis();
            int iM37139E = m36977B0().m37139E(null, AbstractC10734x4.f32400j0);
            m36977B0();
            long jM37130n = jCurrentTimeMillis - C10521k.m37130n();
            while (i11 < iM37139E && m36994L(null, jM37130n)) {
                i11++;
            }
        } else {
            m36977B0();
            long jM37132p = C10521k.m37132p();
            while (i11 < jM37132p && m36994L(str, 0L)) {
                i11++;
            }
        }
        if (m36977B0().m37142H(null, AbstractC10734x4.f32323B0)) {
            mo36888b().mo36698h();
            m37048u0();
        }
        if (this.f31725j.m37571j(str, zzin.zzb(zzrVar.f32579E))) {
            mo36887a().m37588w().m37557b("[sgtm] Going background, trigger client side upload. appId", str);
            m37043s(str, mo36891e().currentTimeMillis());
        }
    }

    /* renamed from: i */
    public final void m37023i(zzbg zzbgVar, String str) {
        C10384b6 c10384b6M37508L0 = m36984F0().m37508L0(str);
        if (c10384b6M37508L0 == null || TextUtils.isEmpty(c10384b6M37508L0.m36751D0())) {
            mo36887a().m37587v().m37557b("No app data available; dropping event", str);
            return;
        }
        Boolean boolM37007S = m37007S(c10384b6M37508L0);
        if (boolM37007S == null) {
            if (!"_ui".equals(zzbgVar.f32552a)) {
                mo36887a().m37583r().m37557b("Could not find package. appId", C10687u5.m37575x(str));
            }
        } else if (!boolM37007S.booleanValue()) {
            mo36887a().m37580o().m37557b("App version does not match; dropping event. appId", C10687u5.m37575x(str));
            return;
        }
        m37025j(zzbgVar, new zzr(str, c10384b6M37508L0.m36817r0(), c10384b6M37508L0.m36751D0(), c10384b6M37508L0.m36755F0(), c10384b6M37508L0.m36759H0(), c10384b6M37508L0.m36763J0(), c10384b6M37508L0.m36767L0(), (String) null, c10384b6M37508L0.m36788d(), false, c10384b6M37508L0.m36829x0(), 0L, 0, c10384b6M37508L0.m36771P(), false, c10384b6M37508L0.m36773R(), c10384b6M37508L0.m36784b(), c10384b6M37508L0.m36775T(), m37019g(str).m37201l(), "", (String) null, c10384b6M37508L0.m36777V(), c10384b6M37508L0.m36779X(), m37019g(str).m37198b(), m37006R0(str).m37650e(), c10384b6M37508L0.m36785b0(), c10384b6M37508L0.m36801j0(), c10384b6M37508L0.m36805l0(), c10384b6M37508L0.m36760I(), 0L, c10384b6M37508L0.m36768M()));
    }

    /* renamed from: i0 */
    public final void m37024i0(zzah zzahVar) {
        zzr zzrVarM37009T = m37009T((String) AbstractC13910m.m49335l(zzahVar.f32539a));
        if (zzrVarM37009T != null) {
            m37026j0(zzahVar, zzrVarM37009T);
        }
    }

    /* renamed from: j */
    public final void m37025j(zzbg zzbgVar, zzr zzrVar) {
        String str = zzrVar.f32580a;
        AbstractC13910m.m49329f(str);
        C10703v5 c10703v5M37599a = C10703v5.m37599a(zzbgVar);
        m36999N0().m37452w(c10703v5M37599a.f32234d, m36984F0().m37501I(str));
        m36999N0().m37448u(c10703v5M37599a, m36977B0().m37162w(str));
        zzbg zzbgVarM37600b = c10703v5M37599a.m37600b();
        if (!m36977B0().m37142H(null, AbstractC10734x4.f32395h1) && Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzbgVarM37600b.f32552a)) {
            zzbe zzbeVar = zzbgVarM37600b.f32553b;
            if ("referrer API v2".equals(zzbeVar.m37706d0("_cis"))) {
                String strM37706d0 = zzbeVar.m37706d0("gclid");
                if (!TextUtils.isEmpty(strM37706d0)) {
                    m37013b0(new zzpk("_lgclid", zzbgVarM37600b.f32555d, strM37706d0, "auto"), zzrVar);
                }
            }
        }
        m37027k(zzbgVarM37600b, zzrVar);
    }

    /* renamed from: j0 */
    public final void m37026j0(zzah zzahVar, zzr zzrVar) {
        AbstractC13910m.m49335l(zzahVar);
        AbstractC13910m.m49329f(zzahVar.f32539a);
        AbstractC13910m.m49335l(zzahVar.f32540b);
        AbstractC13910m.m49335l(zzahVar.f32541c);
        AbstractC13910m.m49329f(zzahVar.f32541c.f32569b);
        mo36888b().mo36698h();
        m37001O0();
        if (m36968W(zzrVar)) {
            if (!zzrVar.f32587h) {
                m37034n0(zzrVar);
                return;
            }
            zzah zzahVar2 = new zzah(zzahVar);
            boolean z11 = false;
            zzahVar2.f32543e = false;
            m36984F0().m37543t0();
            try {
                zzah zzahVarM37500H0 = m36984F0().m37500H0((String) AbstractC13910m.m49335l(zzahVar2.f32539a), zzahVar2.f32541c.f32569b);
                if (zzahVarM37500H0 != null && !zzahVarM37500H0.f32540b.equals(zzahVar2.f32540b)) {
                    mo36887a().m37583r().m37559d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f31727l.m36875D().m37263c(zzahVar2.f32541c.f32569b), zzahVar2.f32540b, zzahVarM37500H0.f32540b);
                }
                if (zzahVarM37500H0 != null && zzahVarM37500H0.f32543e) {
                    zzahVar2.f32540b = zzahVarM37500H0.f32540b;
                    zzahVar2.f32542d = zzahVarM37500H0.f32542d;
                    zzahVar2.f32546h = zzahVarM37500H0.f32546h;
                    zzahVar2.f32544f = zzahVarM37500H0.f32544f;
                    zzahVar2.f32547i = zzahVarM37500H0.f32547i;
                    zzahVar2.f32543e = true;
                    zzpk zzpkVar = zzahVar2.f32541c;
                    zzahVar2.f32541c = new zzpk(zzpkVar.f32569b, zzahVarM37500H0.f32541c.f32570c, zzpkVar.m37712i(), zzahVarM37500H0.f32541c.f32573f);
                } else if (TextUtils.isEmpty(zzahVar2.f32544f)) {
                    zzpk zzpkVar2 = zzahVar2.f32541c;
                    zzahVar2.f32541c = new zzpk(zzpkVar2.f32569b, zzahVar2.f32542d, zzpkVar2.m37712i(), zzahVar2.f32541c.f32573f);
                    zzahVar2.f32543e = true;
                    z11 = true;
                }
                if (zzahVar2.f32543e) {
                    zzpk zzpkVar3 = zzahVar2.f32541c;
                    C10584ne c10584ne = new C10584ne((String) AbstractC13910m.m49335l(zzahVar2.f32539a), zzahVar2.f32540b, zzpkVar3.f32569b, zzpkVar3.f32570c, AbstractC13910m.m49335l(zzpkVar3.m37712i()));
                    if (m36984F0().m37490C0(c10584ne)) {
                        mo36887a().m37587v().m37559d("User property updated immediately", zzahVar2.f32539a, this.f31727l.m36875D().m37263c(c10584ne.f31994c), c10584ne.f31996e);
                    } else {
                        mo36887a().m37580o().m37559d("(2)Too many active user properties, ignoring", C10687u5.m37575x(zzahVar2.f32539a), this.f31727l.m36875D().m37263c(c10584ne.f31994c), c10584ne.f31996e);
                    }
                    if (z11 && zzahVar2.f32547i != null) {
                        m37031m(new zzbg(zzahVar2.f32547i, zzahVar2.f32542d), zzrVar);
                    }
                }
                if (m36984F0().m37498G0(zzahVar2)) {
                    mo36887a().m37587v().m37559d("Conditional property added", zzahVar2.f32539a, this.f31727l.m36875D().m37263c(zzahVar2.f32541c.f32569b), zzahVar2.f32541c.m37712i());
                } else {
                    mo36887a().m37580o().m37559d("Too many conditional properties, ignoring", C10687u5.m37575x(zzahVar2.f32539a), this.f31727l.m36875D().m37263c(zzahVar2.f32541c.f32569b), zzahVar2.f32541c.m37712i());
                }
                m36984F0().m37545u0();
                m36984F0().m37547v0();
            } catch (Throwable th2) {
                m36984F0().m37547v0();
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public final void m37027k(zzbg zzbgVar, zzr zzrVar) {
        zzbg zzbgVar2;
        List<zzah> listM37506K0;
        List<zzah> listM37506K02;
        List<zzah> listM37506K03;
        String str;
        AbstractC13910m.m49335l(zzrVar);
        String str2 = zzrVar.f32580a;
        AbstractC13910m.m49329f(str2);
        mo36888b().mo36698h();
        m37001O0();
        long j11 = zzbgVar.f32555d;
        C10703v5 c10703v5M37599a = C10703v5.m37599a(zzbgVar);
        mo36888b().mo36698h();
        C10616pe.m37401k0((this.f31711F == null || (str = this.f31712G) == null || !str.equals(str2)) ? null : this.f31711F, c10703v5M37599a.f32234d, false);
        zzbg zzbgVarM37600b = c10703v5M37599a.m37600b();
        m36993K0();
        if (C10552le.m37223p(zzbgVarM37600b, zzrVar)) {
            if (!zzrVar.f32587h) {
                m37034n0(zzrVar);
                return;
            }
            List list = zzrVar.f32597r;
            if (list != null) {
                String str3 = zzbgVarM37600b.f32552a;
                if (!list.contains(str3)) {
                    mo36887a().m37587v().m37559d("Dropping non-safelisted event. appId, event name, origin", str2, zzbgVarM37600b.f32552a, zzbgVarM37600b.f32554c);
                    return;
                } else {
                    Bundle bundleM37704Q0 = zzbgVarM37600b.f32553b.m37704Q0();
                    bundleM37704Q0.putLong("ga_safelisted", 1L);
                    zzbgVar2 = new zzbg(str3, new zzbe(bundleM37704Q0), zzbgVarM37600b.f32554c, zzbgVarM37600b.f32555d);
                }
            } else {
                zzbgVar2 = zzbgVarM37600b;
            }
            m36984F0().m37543t0();
            try {
                String str4 = zzbgVar2.f32552a;
                if ("_s".equals(str4) && !m36984F0().m37489C(str2, "_s") && zzbgVar2.f32553b.m37708k("_sid").longValue() != 0) {
                    if (m36984F0().m37489C(str2, "_f") || m36984F0().m37489C(str2, "_v")) {
                        m36984F0().m37505K(str2, null, "_sid", m37029l(str2, zzbgVar2));
                    } else {
                        m36984F0().m37505K(str2, Long.valueOf(mo36891e().currentTimeMillis() - 15000), "_sid", m37029l(str2, zzbgVar2));
                    }
                }
                C10649s c10649sM36984F0 = m36984F0();
                AbstractC13910m.m49329f(str2);
                c10649sM36984F0.mo36698h();
                c10649sM36984F0.m37471j();
                if (j11 < 0) {
                    c10649sM36984F0.f31753a.mo36887a().m37583r().m37558c("Invalid time querying timed out conditional properties", C10687u5.m37575x(str2), Long.valueOf(j11));
                    listM37506K0 = Collections.EMPTY_LIST;
                } else {
                    listM37506K0 = c10649sM36984F0.m37506K0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j11)});
                }
                for (zzah zzahVar : listM37506K0) {
                    if (zzahVar != null) {
                        mo36887a().m37588w().m37559d("User property timed out", zzahVar.f32539a, this.f31727l.m36875D().m37263c(zzahVar.f32541c.f32569b), zzahVar.f32541c.m37712i());
                        zzbg zzbgVar3 = zzahVar.f32545g;
                        if (zzbgVar3 != null) {
                            m37031m(new zzbg(zzbgVar3, j11), zzrVar);
                        }
                        m36984F0().m37502I0(str2, zzahVar.f32541c.f32569b);
                    }
                }
                C10649s c10649sM36984F02 = m36984F0();
                AbstractC13910m.m49329f(str2);
                c10649sM36984F02.mo36698h();
                c10649sM36984F02.m37471j();
                if (j11 < 0) {
                    c10649sM36984F02.f31753a.mo36887a().m37583r().m37558c("Invalid time querying expired conditional properties", C10687u5.m37575x(str2), Long.valueOf(j11));
                    listM37506K02 = Collections.EMPTY_LIST;
                } else {
                    listM37506K02 = c10649sM36984F02.m37506K0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j11)});
                }
                ArrayList arrayList = new ArrayList(listM37506K02.size());
                for (zzah zzahVar2 : listM37506K02) {
                    if (zzahVar2 != null) {
                        mo36887a().m37588w().m37559d("User property expired", zzahVar2.f32539a, this.f31727l.m36875D().m37263c(zzahVar2.f32541c.f32569b), zzahVar2.f32541c.m37712i());
                        m36984F0().m37488B0(str2, zzahVar2.f32541c.f32569b);
                        zzbg zzbgVar4 = zzahVar2.f32549k;
                        if (zzbgVar4 != null) {
                            arrayList.add(zzbgVar4);
                        }
                        m36984F0().m37502I0(str2, zzahVar2.f32541c.f32569b);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m37031m(new zzbg((zzbg) it.next(), j11), zzrVar);
                }
                C10649s c10649sM36984F03 = m36984F0();
                AbstractC13910m.m49329f(str2);
                AbstractC13910m.m49329f(str4);
                c10649sM36984F03.mo36698h();
                c10649sM36984F03.m37471j();
                if (j11 < 0) {
                    C10433e7 c10433e7 = c10649sM36984F03.f31753a;
                    c10433e7.mo36887a().m37583r().m37559d("Invalid time querying triggered conditional properties", C10687u5.m37575x(str2), c10433e7.m36875D().m37261a(str4), Long.valueOf(j11));
                    listM37506K03 = Collections.EMPTY_LIST;
                } else {
                    listM37506K03 = c10649sM36984F03.m37506K0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str4, String.valueOf(j11)});
                }
                ArrayList arrayList2 = new ArrayList(listM37506K03.size());
                for (zzah zzahVar3 : listM37506K03) {
                    if (zzahVar3 != null) {
                        zzpk zzpkVar = zzahVar3.f32541c;
                        C10584ne c10584ne = new C10584ne((String) AbstractC13910m.m49335l(zzahVar3.f32539a), zzahVar3.f32540b, zzpkVar.f32569b, j11, AbstractC13910m.m49335l(zzpkVar.m37712i()));
                        if (m36984F0().m37490C0(c10584ne)) {
                            mo36887a().m37588w().m37559d("User property triggered", zzahVar3.f32539a, this.f31727l.m36875D().m37263c(c10584ne.f31994c), c10584ne.f31996e);
                        } else {
                            mo36887a().m37580o().m37559d("Too many active user properties, ignoring", C10687u5.m37575x(zzahVar3.f32539a), this.f31727l.m36875D().m37263c(c10584ne.f31994c), c10584ne.f31996e);
                        }
                        zzbg zzbgVar5 = zzahVar3.f32547i;
                        if (zzbgVar5 != null) {
                            arrayList2.add(zzbgVar5);
                        }
                        zzahVar3.f32541c = new zzpk(c10584ne);
                        zzahVar3.f32543e = true;
                        m36984F0().m37498G0(zzahVar3);
                    }
                }
                m37031m(zzbgVar2, zzrVar);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    m37031m(new zzbg((zzbg) it2.next(), j11), zzrVar);
                }
                m36984F0().m37545u0();
                m36984F0().m37547v0();
            } catch (Throwable th2) {
                m36984F0().m37547v0();
                throw th2;
            }
        }
    }

    /* renamed from: k0 */
    public final void m37028k0(zzah zzahVar) {
        zzr zzrVarM37009T = m37009T((String) AbstractC13910m.m49335l(zzahVar.f32539a));
        if (zzrVarM37009T != null) {
            m37030l0(zzahVar, zzrVarM37009T);
        }
    }

    /* renamed from: l */
    public final Bundle m37029l(String str, zzbg zzbgVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", zzbgVar.f32553b.m37708k("_sid").longValue());
        C10584ne c10584neM37492D0 = m36984F0().m37492D0(str, "_sno");
        if (c10584neM37492D0 != null) {
            Object obj = c10584neM37492D0.f31996e;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    /* renamed from: l0 */
    public final void m37030l0(zzah zzahVar, zzr zzrVar) {
        AbstractC13910m.m49335l(zzahVar);
        AbstractC13910m.m49329f(zzahVar.f32539a);
        AbstractC13910m.m49335l(zzahVar.f32541c);
        AbstractC13910m.m49329f(zzahVar.f32541c.f32569b);
        mo36888b().mo36698h();
        m37001O0();
        if (m36968W(zzrVar)) {
            if (!zzrVar.f32587h) {
                m37034n0(zzrVar);
                return;
            }
            m36984F0().m37543t0();
            try {
                m37034n0(zzrVar);
                String str = (String) AbstractC13910m.m49335l(zzahVar.f32539a);
                zzah zzahVarM37500H0 = m36984F0().m37500H0(str, zzahVar.f32541c.f32569b);
                if (zzahVarM37500H0 != null) {
                    mo36887a().m37587v().m37558c("Removing conditional user property", zzahVar.f32539a, this.f31727l.m36875D().m37263c(zzahVar.f32541c.f32569b));
                    m36984F0().m37502I0(str, zzahVar.f32541c.f32569b);
                    if (zzahVarM37500H0.f32543e) {
                        m36984F0().m37488B0(str, zzahVar.f32541c.f32569b);
                    }
                    zzbg zzbgVar = zzahVar.f32549k;
                    if (zzbgVar != null) {
                        zzbe zzbeVar = zzbgVar.f32553b;
                        m37031m((zzbg) AbstractC13910m.m49335l(m36999N0().m37419R(str, ((zzbg) AbstractC13910m.m49335l(zzbgVar)).f32552a, zzbeVar != null ? zzbeVar.m37704Q0() : null, zzahVarM37500H0.f32540b, zzbgVar.f32555d, true, true)), zzrVar);
                    }
                } else {
                    mo36887a().m37583r().m37558c("Conditional user property doesn't exist", C10687u5.m37575x(zzahVar.f32539a), this.f31727l.m36875D().m37263c(zzahVar.f32541c.f32569b));
                }
                m36984F0().m37545u0();
                m36984F0().m37547v0();
            } catch (Throwable th2) {
                m36984F0().m37547v0();
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0366 A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018d A[PHI: r28 r29
  0x018d: PHI (r28v6 java.lang.String) = (r28v1 java.lang.String), (r28v1 java.lang.String), (r28v7 java.lang.String) binds: [B:70:0x020c, B:72:0x021a, B:52:0x0189] A[DONT_GENERATE, DONT_INLINE]
  0x018d: PHI (r29v6 java.lang.String) = (r29v1 java.lang.String), (r29v1 java.lang.String), (r29v7 java.lang.String) binds: [B:70:0x020c, B:72:0x021a, B:52:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019d A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fc A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020e A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0306 A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37031m(com.google.android.gms.measurement.internal.zzbg r45, com.google.android.gms.measurement.internal.zzr r46) {
        /*
            Method dump skipped, instructions count: 2923
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10472ge.m37031m(com.google.android.gms.measurement.internal.zzbg, com.google.android.gms.measurement.internal.zzr):void");
    }

    /* renamed from: m0 */
    public final void m37032m0(zzr zzrVar, long j11) {
        C10384b6 c10384b6M37508L0 = m36984F0().m37508L0((String) AbstractC13910m.m49335l(zzrVar.f32580a));
        if (c10384b6M37508L0 != null && m36999N0().m37439p(zzrVar.f32581b, c10384b6M37508L0.m36817r0())) {
            mo36887a().m37583r().m37557b("New GMP App Id passed in. Removing cached database data. appId", C10687u5.m37575x(c10384b6M37508L0.m36811o0()));
            C10649s c10649sM36984F0 = m36984F0();
            String strM36811o0 = c10384b6M37508L0.m36811o0();
            c10649sM36984F0.m37471j();
            c10649sM36984F0.mo36698h();
            AbstractC13910m.m49329f(strM36811o0);
            try {
                SQLiteDatabase sQLiteDatabaseM37549w0 = c10649sM36984F0.m37549w0();
                String[] strArr = {strM36811o0};
                int iDelete = sQLiteDatabaseM37549w0.delete("events", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("consent_settings", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseM37549w0.delete("trigger_uris", "app_id=?", strArr);
                C9343hd.m35013a();
                C10433e7 c10433e7 = c10649sM36984F0.f31753a;
                if (c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32401j1)) {
                    iDelete += sQLiteDatabaseM37549w0.delete("no_data_mode_events", "app_id=?", strArr);
                }
                if (iDelete > 0) {
                    c10433e7.mo36887a().m37588w().m37558c("Deleted application data. app, records", strM36811o0, Integer.valueOf(iDelete));
                }
            } catch (SQLiteException e11) {
                c10649sM36984F0.f31753a.mo36887a().m37580o().m37558c("Error deleting application data. appId, error", C10687u5.m37575x(strM36811o0), e11);
            }
            c10384b6M37508L0 = null;
        }
        if (c10384b6M37508L0 != null) {
            boolean z11 = (c10384b6M37508L0.m36755F0() == -2147483648L || c10384b6M37508L0.m36755F0() == zzrVar.f32589j) ? false : true;
            String strM36751D0 = c10384b6M37508L0.m36751D0();
            if (((c10384b6M37508L0.m36755F0() != -2147483648L || strM36751D0 == null || strM36751D0.equals(zzrVar.f32582c)) ? false : true) || z11) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", strM36751D0);
                zzbg zzbgVar = new zzbg("_au", new zzbe(bundle), "auto", j11);
                if (m36977B0().m37142H(null, AbstractC10734x4.f32386e1)) {
                    m37025j(zzbgVar, zzrVar);
                } else {
                    m37027k(zzbgVar, zzrVar);
                }
            }
        }
    }

    /* renamed from: n */
    public final void m37033n(C10384b6 c10384b6, C9572v6 c9572v6) {
        C9421m7 c9421m7;
        mo36888b().mo36698h();
        m37001O0();
        C10537l c10537lM37171d = C10537l.m37171d(c9572v6.m35787W());
        String strM36811o0 = c10384b6.m36811o0();
        mo36888b().mo36698h();
        m37001O0();
        C10546l8 c10546l8M37019g = m37019g(strM36811o0);
        zzjh zzjhVar = zzjh.UNINITIALIZED;
        int iOrdinal = c10546l8M37019g.m37204p().ordinal();
        if (iOrdinal == 1) {
            c10537lM37171d.m37174c(zzjj.AD_STORAGE, zzam.REMOTE_ENFORCED_DEFAULT);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            c10537lM37171d.m37173b(zzjj.AD_STORAGE, c10546l8M37019g.m37198b());
        } else {
            c10537lM37171d.m37174c(zzjj.AD_STORAGE, zzam.FAILSAFE);
        }
        int iOrdinal2 = c10546l8M37019g.m37205q().ordinal();
        if (iOrdinal2 == 1) {
            c10537lM37171d.m37174c(zzjj.ANALYTICS_STORAGE, zzam.REMOTE_ENFORCED_DEFAULT);
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            c10537lM37171d.m37173b(zzjj.ANALYTICS_STORAGE, c10546l8M37019g.m37198b());
        } else {
            c10537lM37171d.m37174c(zzjj.ANALYTICS_STORAGE, zzam.FAILSAFE);
        }
        String strM36811o02 = c10384b6.m36811o0();
        mo36888b().mo36698h();
        m37001O0();
        C10713w c10713wM37010T0 = m37010T0(strM36811o02, m37006R0(strM36811o02), m37019g(strM36811o02), c10537lM37171d);
        c9572v6.m35792Z(((Boolean) AbstractC13910m.m49335l(c10713wM37010T0.m37652j())).booleanValue());
        if (!TextUtils.isEmpty(c10713wM37010T0.m37653k())) {
            c9572v6.m35796b0(c10713wM37010T0.m37653k());
        }
        mo36888b().mo36698h();
        m37001O0();
        Iterator it = c9572v6.m35795a1().iterator();
        while (true) {
            if (it.hasNext()) {
                c9421m7 = (C9421m7) it.next();
                if ("_npa".equals(c9421m7.m35170E())) {
                    break;
                }
            } else {
                c9421m7 = null;
                break;
            }
        }
        if (c9421m7 != null) {
            zzjj zzjjVar = zzjj.AD_PERSONALIZATION;
            if (c10537lM37171d.m37172a(zzjjVar) == zzam.UNSET) {
                C10584ne c10584neM37492D0 = m36984F0().m37492D0(c10384b6.m36811o0(), "_npa");
                if (c10584neM37492D0 != null) {
                    String str = c10584neM37492D0.f31993b;
                    if ("tcf".equals(str)) {
                        c10537lM37171d.m37174c(zzjjVar, zzam.TCF);
                    } else if ("app".equals(str)) {
                        c10537lM37171d.m37174c(zzjjVar, zzam.API);
                    } else {
                        c10537lM37171d.m37174c(zzjjVar, zzam.MANIFEST);
                    }
                } else {
                    Boolean boolM36773R = c10384b6.m36773R();
                    if (boolM36773R == null || ((boolM36773R.booleanValue() && c9421m7.m35174I() != 1) || !(boolM36773R.booleanValue() || c9421m7.m35174I() == 0))) {
                        c10537lM37171d.m37174c(zzjjVar, zzam.API);
                    } else {
                        c10537lM37171d.m37174c(zzjjVar, zzam.MANIFEST);
                    }
                }
            }
        } else {
            int iM36986H = m36986H(c10384b6.m36811o0(), c10537lM37171d);
            C9404l7 c9404l7M35166N = C9421m7.m35166N();
            c9404l7M35166N.m35141w("_npa");
            c9404l7M35166N.m35140v(mo36891e().currentTimeMillis());
            c9404l7M35166N.m35144z(iM36986H);
            c9572v6.m35802e1((C9421m7) c9404l7M35166N.m35209r());
            mo36887a().m37588w().m37558c("Setting user property", "non_personalized_ads(_npa)", Integer.valueOf(iM36986H));
        }
        c9572v6.m35789X(c10537lM37171d.toString());
        boolean zM37621S = this.f31716a.m37621S(c10384b6.m36811o0());
        List listM35775P0 = c9572v6.m35775P0();
        int i11 = 0;
        for (int i12 = 0; i12 < listM35775P0.size(); i12++) {
            if ("_tcf".equals(((C9386k6) listM35775P0.get(i12)).m35090F())) {
                C9369j6 c9369j6 = (C9369j6) ((C9386k6) listM35775P0.get(i12)).m35342p();
                List listM35052v = c9369j6.m35052v();
                int i13 = 0;
                while (true) {
                    if (i13 >= listM35052v.size()) {
                        break;
                    }
                    if ("_tcfd".equals(((C9454o6) listM35052v.get(i13)).m35298D())) {
                        String strM35300F = ((C9454o6) listM35052v.get(i13)).m35300F();
                        if (zM37621S && strM35300F.length() > 4) {
                            char[] charArray = strM35300F.toCharArray();
                            int i14 = 1;
                            while (true) {
                                if (i14 >= 64) {
                                    break;
                                }
                                if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i14)) {
                                    i11 = i14;
                                    break;
                                }
                                i14++;
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i11 | 1);
                            strM35300F = String.valueOf(charArray);
                        }
                        C9437n6 c9437n6M35295O = C9454o6.m35295O();
                        c9437n6M35295O.m35224w("_tcfd");
                        c9437n6M35295O.m35226y(strM35300F);
                        c9369j6.m35056z(i13, c9437n6M35295O);
                    } else {
                        i13++;
                    }
                }
                c9572v6.m35784U0(i12, c9369j6);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e2  */
    /* renamed from: n0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C10384b6 m37034n0(com.google.android.gms.measurement.internal.zzr r13) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10472ge.m37034n0(com.google.android.gms.measurement.internal.zzr):com.google.android.gms.measurement.internal.b6");
    }

    /* renamed from: o */
    public final void m37035o(C10384b6 c10384b6, C9572v6 c9572v6) {
        mo36888b().mo36698h();
        m37001O0();
        C9453o5 c9453o5M35547c0 = C9521s5.m35547c0();
        byte[] bArrM36764K = c10384b6.m36764K();
        if (bArrM36764K != null) {
            try {
                c9453o5M35547c0 = (C9453o5) C10552le.m37219W(c9453o5M35547c0, bArrM36764K);
            } catch (zzmq unused) {
                mo36887a().m37583r().m37557b("Failed to parse locally stored ad campaign info. appId", C10687u5.m37575x(c10384b6.m36811o0()));
            }
        }
        for (C9386k6 c9386k6 : c9572v6.m35775P0()) {
            if (c9386k6.m35090F().equals(Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN)) {
                String str = (String) C10552le.m37229v(c9386k6, "gclid", "");
                String str2 = (String) C10552le.m37229v(c9386k6, "gbraid", "");
                String str3 = (String) C10552le.m37229v(c9386k6, "gad_source", "");
                String[] strArrSplit = ((String) AbstractC10734x4.f32398i1.m37656b(null)).split(",");
                m36993K0();
                if (!C10552le.m37226s(c9386k6, strArrSplit).isEmpty()) {
                    long jLongValue = ((Long) C10552le.m37229v(c9386k6, "click_timestamp", 0L)).longValue();
                    if (jLongValue <= 0) {
                        jLongValue = c9386k6.m35092H();
                    }
                    if ("referrer API v2".equals(C10552le.m37228u(c9386k6, "_cis"))) {
                        if (jLongValue > c9453o5M35547c0.m35284J()) {
                            if (str.isEmpty()) {
                                c9453o5M35547c0.m35279E();
                            } else {
                                c9453o5M35547c0.m35278D(str);
                            }
                            if (str2.isEmpty()) {
                                c9453o5M35547c0.m35281G();
                            } else {
                                c9453o5M35547c0.m35280F(str2);
                            }
                            if (str3.isEmpty()) {
                                c9453o5M35547c0.m35283I();
                            } else {
                                c9453o5M35547c0.m35282H(str3);
                            }
                            c9453o5M35547c0.m35285K(jLongValue);
                            c9453o5M35547c0.m35288N();
                            c9453o5M35547c0.m35289O(m36988I(c9386k6));
                        }
                    } else if (jLongValue > c9453o5M35547c0.m35276B()) {
                        if (str.isEmpty()) {
                            c9453o5M35547c0.m35291w();
                        } else {
                            c9453o5M35547c0.m35290v(str);
                        }
                        if (str2.isEmpty()) {
                            c9453o5M35547c0.m35293y();
                        } else {
                            c9453o5M35547c0.m35292x(str2);
                        }
                        if (str3.isEmpty()) {
                            c9453o5M35547c0.m35275A();
                        } else {
                            c9453o5M35547c0.m35294z(str3);
                        }
                        c9453o5M35547c0.m35277C(jLongValue);
                        c9453o5M35547c0.m35286L();
                        c9453o5M35547c0.m35287M(m36988I(c9386k6));
                    }
                }
            }
        }
        if (!((C9521s5) c9453o5M35547c0.m35209r()).equals(C9521s5.m35548d0())) {
            c9572v6.m35811j0((C9521s5) c9453o5M35547c0.m35209r());
        }
        c10384b6.m36762J(((C9521s5) c9453o5M35547c0.m35209r()).m35036b());
        if (c10384b6.m36744A()) {
            m36984F0().m37510M0(c10384b6, false, false);
        }
        if (m36977B0().m37142H(null, AbstractC10734x4.f32395h1)) {
            m36984F0().m37488B0(c10384b6.m36811o0(), "_lgclid");
        }
    }

    /* renamed from: o0 */
    public final String m37036o0(zzr zzrVar) {
        try {
            return (String) mo36888b().m36703r(new CallableC10759yd(this, zzrVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e11) {
            mo36887a().m37580o().m37558c("Failed to get app instance id. appId", C10687u5.m37575x(zzrVar.f32580a), e11);
            return null;
        }
    }

    /* renamed from: p */
    public final String m37037p(C10546l8 c10546l8) {
        if (!c10546l8.m37203o(zzjj.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        m36999N0().m37442q0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* renamed from: p0 */
    public final List m37038p0(zzr zzrVar, Bundle bundle) {
        mo36888b().mo36698h();
        C9377je.m35061a();
        C10521k c10521kM36977B0 = m36977B0();
        String str = zzrVar.f32580a;
        if (!c10521kM36977B0.m37142H(str, AbstractC10734x4.f32353Q0) || str == null) {
            return new ArrayList();
        }
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("uriSources");
            long[] longArray = bundle.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    mo36887a().m37580o().m37556a("Uri sources and timestamps do not match");
                } else {
                    for (int i11 = 0; i11 < intArray.length; i11++) {
                        C10649s c10649sM36984F0 = m36984F0();
                        int i12 = intArray[i11];
                        long j11 = longArray[i11];
                        AbstractC13910m.m49329f(str);
                        c10649sM36984F0.mo36698h();
                        c10649sM36984F0.m37471j();
                        try {
                            int iDelete = c10649sM36984F0.m37549w0().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i12), String.valueOf(j11)});
                            C10655s5 c10655s5M37588w = c10649sM36984F0.f31753a.mo36887a().m37588w();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(iDelete).length() + 46);
                            sb2.append("Pruned ");
                            sb2.append(iDelete);
                            sb2.append(" trigger URIs. appId, source, timestamp");
                            c10655s5M37588w.m37559d(sb2.toString(), str, Integer.valueOf(i12), Long.valueOf(j11));
                        } catch (SQLiteException e11) {
                            c10649sM36984F0.f31753a.mo36887a().m37580o().m37558c("Error pruning trigger URIs. appId", C10687u5.m37575x(str), e11);
                        }
                    }
                }
            }
        }
        C10649s c10649sM36984F02 = m36984F0();
        String str2 = zzrVar.f32580a;
        AbstractC13910m.m49329f(str2);
        c10649sM36984F02.mo36698h();
        c10649sM36984F02.m37471j();
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = c10649sM36984F02.m37549w0().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str2}, null, null, "rowid", null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        arrayList.add(new zzog(string, cursorQuery.getLong(1), cursorQuery.getInt(2)));
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e12) {
                c10649sM36984F02.f31753a.mo36887a().m37580o().m37558c("Error querying trigger uris. appId", C10687u5.m37575x(str2), e12);
                arrayList = Collections.EMPTY_LIST;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return arrayList;
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: q */
    public final void m37039q(List list) {
        AbstractC13910m.m49324a(!list.isEmpty());
        if (this.f31740y != null) {
            mo36887a().m37580o().m37556a("Set uploading progress before finishing the previous upload");
        } else {
            this.f31740y = new ArrayList(list);
        }
    }

    /* renamed from: q0 */
    public final void m37040q0(String str, zzaf zzafVar) {
        mo36888b().mo36698h();
        m37001O0();
        C10649s c10649sM36984F0 = m36984F0();
        long j11 = zzafVar.f32536a;
        C10520je c10520jeM37534n = c10649sM36984F0.m37534n(j11);
        if (c10520jeM37534n == null) {
            mo36887a().m37583r().m37558c("[sgtm] Queued batch doesn't exist. appId, rowId", str, Long.valueOf(j11));
            return;
        }
        String strM37125e = c10520jeM37534n.m37125e();
        if (zzafVar.f32537b != zzlq.SUCCESS.zza()) {
            if (zzafVar.f32537b == zzlq.BACKOFF.zza()) {
                Map map = this.f31710E;
                C10440ee c10440ee = (C10440ee) map.get(strM37125e);
                if (c10440ee == null) {
                    c10440ee = new C10440ee(this);
                    map.put(strM37125e, c10440ee);
                } else {
                    c10440ee.m36927a();
                }
                mo36887a().m37588w().m37559d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str, strM37125e, Long.valueOf((c10440ee.m36929c() - mo36891e().currentTimeMillis()) / 1000));
            }
            C10649s c10649sM36984F02 = m36984F0();
            Long lValueOf = Long.valueOf(zzafVar.f32536a);
            c10649sM36984F02.m37548w(lValueOf);
            mo36887a().m37588w().m37558c("[sgtm] increased batch retry count after failed client upload. appId, rowId", str, lValueOf);
            return;
        }
        Map map2 = this.f31710E;
        if (map2.containsKey(strM37125e)) {
            map2.remove(strM37125e);
        }
        C10649s c10649sM36984F03 = m36984F0();
        Long lValueOf2 = Long.valueOf(j11);
        c10649sM36984F03.m37537q(lValueOf2);
        mo36887a().m37588w().m37558c("[sgtm] queued batch deleted after successful client upload. appId, rowId", str, lValueOf2);
        long j12 = zzafVar.f32538c;
        if (j12 > 0) {
            C10649s c10649sM36984F04 = m36984F0();
            c10649sM36984F04.mo36698h();
            c10649sM36984F04.m37471j();
            Long lValueOf3 = Long.valueOf(j12);
            AbstractC13910m.m49335l(lValueOf3);
            ContentValues contentValues = new ContentValues();
            contentValues.put("upload_type", Integer.valueOf(zzlr.GOOGLE_SIGNAL.zza()));
            C10433e7 c10433e7 = c10649sM36984F04.f31753a;
            contentValues.put("creation_timestamp", Long.valueOf(c10433e7.mo36891e().currentTimeMillis()));
            try {
                if (c10649sM36984F04.m37549w0().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j12), str, String.valueOf(zzlr.GOOGLE_SIGNAL_PENDING.zza())}) != 1) {
                    c10433e7.mo36887a().m37583r().m37558c("Google Signal pending batch not updated. appId, rowId", str, lValueOf3);
                }
                mo36887a().m37588w().m37558c("[sgtm] queued Google Signal batch updated. appId, signalRowId", str, Long.valueOf(zzafVar.f32538c));
                m37047u(str);
            } catch (SQLiteException e11) {
                c10649sM36984F04.f31753a.mo36887a().m37580o().m37559d("Failed to update google Signal pending batch. appid, rowId", str, Long.valueOf(j12), e11);
                throw e11;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.android.gms.measurement.internal.ge] */
    /* JADX WARN: Type inference failed for: r1v11, types: [long] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v24, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* renamed from: r */
    public final void m37041r() {
        SQLiteException e11;
        C10384b6 c10384b6M37508L0;
        mo36888b().mo36698h();
        m37001O0();
        this.f31737v = true;
        try {
            C10433e7 c10433e7 = this.f31727l;
            c10433e7.mo36889c();
            Boolean boolM37389x = c10433e7.m36881J().m37389x();
            if (boolM37389x == null) {
                mo36887a().m37583r().m37556a("Upload data called on the client side before use of service was decided");
            } else if (boolM37389x.booleanValue()) {
                mo36887a().m37580o().m37556a("Upload called in the client side when service should be used");
            } else if (this.f31730o > 0) {
                m37003Q();
            } else {
                mo36888b().mo36698h();
                if (this.f31740y != null) {
                    mo36887a().m37588w().m37556a("Uploading requested multiple times");
                } else if (m36983E0().m37698m()) {
                    ?? CurrentTimeMillis = mo36891e().currentTimeMillis();
                    Cursor cursor = null;
                    cursorRawQuery = null;
                    Cursor cursorRawQuery = null;
                    string = null;
                    string = null;
                    String string = null;
                    int iM37139E = m36977B0().m37139E(null, AbstractC10734x4.f32400j0);
                    m36977B0();
                    long jM37130n = CurrentTimeMillis - C10521k.m37130n();
                    for (int i11 = 0; i11 < iM37139E && m36994L(null, jM37130n); i11++) {
                    }
                    C9377je.m35061a();
                    mo36888b().mo36698h();
                    m37048u0();
                    long jM36933a = this.f31724i.f32088h.m36933a();
                    if (jM36933a != 0) {
                        mo36887a().m37587v().m37557b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(CurrentTimeMillis - jM36933a)));
                    }
                    String strM37539r = m36984F0().m37539r();
                    long j11 = -1;
                    if (TextUtils.isEmpty(strM37539r)) {
                        try {
                            this.f31706A = -1L;
                            C10649s c10649sM36984F0 = m36984F0();
                            m36977B0();
                            long jM37130n2 = CurrentTimeMillis - C10521k.m37130n();
                            c10649sM36984F0.mo36698h();
                            c10649sM36984F0.m37471j();
                            try {
                                CurrentTimeMillis = c10649sM36984F0.m37549w0().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jM37130n2)});
                            } catch (SQLiteException e12) {
                                e11 = e12;
                                CurrentTimeMillis = 0;
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursor == null) {
                                    throw th;
                                }
                                throw th;
                            }
                            try {
                                if (CurrentTimeMillis.moveToFirst()) {
                                    string = CurrentTimeMillis.getString(0);
                                } else {
                                    c10649sM36984F0.f31753a.mo36887a().m37588w().m37556a("No expired configs for apps with pending events");
                                }
                            } catch (SQLiteException e13) {
                                e11 = e13;
                                CurrentTimeMillis = CurrentTimeMillis;
                                c10649sM36984F0.f31753a.mo36887a().m37580o().m37557b("Error selecting expired configs", e11);
                                if (CurrentTimeMillis != 0) {
                                    CurrentTimeMillis.close();
                                }
                                if (!TextUtils.isEmpty(string)) {
                                    m36974A(c10384b6M37508L0);
                                }
                                this.f31737v = false;
                                m37005R();
                            }
                            CurrentTimeMillis.close();
                            if (!TextUtils.isEmpty(string) && (c10384b6M37508L0 = m36984F0().m37508L0(string)) != null) {
                                m36974A(c10384b6M37508L0);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = CurrentTimeMillis;
                        }
                    } else {
                        if (this.f31706A == -1) {
                            C10649s c10649sM36984F02 = m36984F0();
                            try {
                                try {
                                    cursorRawQuery = c10649sM36984F02.m37549w0().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                    if (cursorRawQuery.moveToFirst()) {
                                        j11 = cursorRawQuery.getLong(0);
                                    }
                                } catch (SQLiteException e14) {
                                    c10649sM36984F02.f31753a.mo36887a().m37580o().m37557b("Error querying raw events", e14);
                                    if (cursorRawQuery != null) {
                                    }
                                }
                                cursorRawQuery.close();
                                this.f31706A = j11;
                            } finally {
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                            }
                        }
                        m37043s(strM37539r, CurrentTimeMillis);
                    }
                } else {
                    mo36887a().m37588w().m37556a("Network not connected, ignoring upload request");
                    m37003Q();
                }
            }
            this.f31737v = false;
            m37005R();
        } catch (Throwable th4) {
            this.f31737v = false;
            m37005R();
            throw th4;
        }
    }

    /* renamed from: r0 */
    public final void m37042r0(boolean z11) {
        m37003Q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
    
        r22 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x045e A[PHI: r10 r16 r23
  0x045e: PHI (r10v39 java.util.List) = (r10v53 java.util.List), (r10v38 java.util.List) binds: [B:184:0x0484, B:176:0x045c] A[DONT_GENERATE, DONT_INLINE]
  0x045e: PHI (r16v7 java.util.List) = (r16v12 java.util.List), (r16v13 java.util.List) binds: [B:184:0x0484, B:176:0x045c] A[DONT_GENERATE, DONT_INLINE]
  0x045e: PHI (r23v12 android.database.Cursor) = (r23v18 android.database.Cursor), (r23v22 android.database.Cursor) binds: [B:184:0x0484, B:176:0x045c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b A[PHI: r0 r10 r23
  0x006b: PHI (r0v117 java.util.List) = (r0v8 java.util.List), (r0v141 java.util.List) binds: [B:108:0x022a, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r10v57 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v59 android.database.Cursor) binds: [B:108:0x022a, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r23v28 long) = (r23v2 long), (r23v29 long) binds: [B:108:0x022a, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:473:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:475:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:476:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37043s(java.lang.String r33, long r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10472ge.m37043s(java.lang.String, long):void");
    }

    /* renamed from: s0 */
    public final void m37044s0(String str, C10724wa c10724wa) {
        mo36888b().mo36698h();
        String str2 = this.f31712G;
        if (str2 == null || str2.equals(str) || c10724wa != null) {
            this.f31712G = str;
            this.f31711F = c10724wa;
        }
    }

    /* renamed from: t */
    public final boolean m37045t(String str, String str2) {
        C10384b6 c10384b6M37508L0 = m36984F0().m37508L0(str);
        if (c10384b6M37508L0 != null && m36999N0().m37417P(str, c10384b6M37508L0.m36805l0())) {
            this.f31710E.remove(str2);
            return true;
        }
        C10440ee c10440ee = (C10440ee) this.f31710E.get(str2);
        if (c10440ee == null) {
            return true;
        }
        return c10440ee.m36928b();
    }

    /* renamed from: t0 */
    public final /* synthetic */ void m37046t0(C10488he c10488he) {
        mo36888b().mo36698h();
        this.f31726k = new C10544l6(this);
        C10649s c10649s = new C10649s(this);
        c10649s.m37472k();
        this.f31718c = c10649s;
        m36977B0().m37159t((InterfaceC10505j) AbstractC13910m.m49335l(this.f31716a));
        C10630qc c10630qc = new C10630qc(this);
        c10630qc.m37472k();
        this.f31724i = c10630qc;
        C10425e c10425e = new C10425e(this);
        c10425e.m37472k();
        this.f31721f = c10425e;
        C10676ta c10676ta = new C10676ta(this);
        c10676ta.m37472k();
        this.f31723h = c10676ta;
        C10567md c10567md = new C10567md(this);
        c10567md.m37472k();
        this.f31720e = c10567md;
        this.f31719d = new C10400c6(this);
        if (this.f31733r != this.f31734s) {
            mo36887a().m37580o().m37558c("Not all upload components initialized", Integer.valueOf(this.f31733r), Integer.valueOf(this.f31734s));
        }
        this.f31728m.set(true);
        mo36887a().m37588w().m37556a("UploadController is now fully initialized");
    }

    /* renamed from: u */
    public final void m37047u(String str) {
        C9556u6 c9556u6M37124d;
        mo36888b().mo36698h();
        m37001O0();
        this.f31737v = true;
        try {
            C10433e7 c10433e7 = this.f31727l;
            c10433e7.mo36889c();
            Boolean boolM37389x = c10433e7.m36881J().m37389x();
            if (boolM37389x == null) {
                mo36887a().m37583r().m37556a("Upload data called on the client side before use of service was decided");
            } else if (boolM37389x.booleanValue()) {
                mo36887a().m37580o().m37556a("Upload called in the client side when service should be used");
            } else if (this.f31730o > 0) {
                m37003Q();
            } else if (!m36983E0().m37698m()) {
                mo36887a().m37588w().m37556a("Network not connected, ignoring upload request");
                m37003Q();
            } else if (m36984F0().m37536p(str)) {
                C10649s c10649sM36984F0 = m36984F0();
                AbstractC13910m.m49329f(str);
                c10649sM36984F0.mo36698h();
                c10649sM36984F0.m37471j();
                List listM37535o = c10649sM36984F0.m37535o(str, zzon.m37711i(zzlr.GOOGLE_SIGNAL), 1);
                C10520je c10520je = listM37535o.isEmpty() ? null : (C10520je) listM37535o.get(0);
                if (c10520je != null && (c9556u6M37124d = c10520je.m37124d()) != null) {
                    mo36887a().m37588w().m37559d("[sgtm] Uploading data from upload queue. appId, type, url", str, c10520je.m37126f(), c10520je.m37125e());
                    byte[] bArrM35036b = c9556u6M37124d.m35036b();
                    if (Log.isLoggable(mo36887a().m37590z(), 2)) {
                        mo36887a().m37588w().m37559d("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(bArrM35036b.length), m36993K0().m37236K(c9556u6M37124d));
                    }
                    C10663sd c10663sdM37121a = c10520je.m37121a();
                    this.f31736u = true;
                    m36983E0().m37699n(str, c10663sdM37121a, c9556u6M37124d, new C10727wd(this, str, c10520je));
                }
            } else {
                mo36887a().m37588w().m37557b("[sgtm] Upload queue has no batches for appId", str);
            }
            this.f31737v = false;
            m37005R();
        } catch (Throwable th2) {
            this.f31737v = false;
            m37005R();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000d, B:19:0x005b, B:22:0x0081, B:13:0x001f, B:15:0x0049, B:17:0x0053, B:18:0x0057), top: B:27:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37049v(java.lang.String r4, int r5, java.lang.Throwable r6, byte[] r7, com.google.android.gms.measurement.internal.C10520je r8) {
        /*
            r3 = this;
            com.google.android.gms.measurement.internal.a7 r0 = r3.mo36888b()
            r0.mo36698h()
            r3.m37001O0()
            r0 = 0
            if (r7 != 0) goto L13
            byte[] r7 = new byte[r0]     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r4 = move-exception
            goto L9c
        L13:
            r1 = 200(0xc8, float:2.8E-43)
            if (r5 == r1) goto L1d
            r1 = 204(0xcc, float:2.86E-43)
            if (r5 != r1) goto L5b
            r5 = 204(0xcc, float:2.86E-43)
        L1d:
            if (r6 != 0) goto L5b
            com.google.android.gms.measurement.internal.s r6 = r3.m36984F0()     // Catch: java.lang.Throwable -> L10
            long r7 = r8.m37123c()     // Catch: java.lang.Throwable -> L10
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L10
            r6.m37537q(r7)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.u5 r6 = r3.mo36887a()     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.s5 r6 = r6.m37588w()     // Catch: java.lang.Throwable -> L10
            java.lang.String r7 = "Successfully uploaded batch from upload queue. appId, status"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            r6.m37558c(r7, r4, r5)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.z5 r5 = r3.m36983E0()     // Catch: java.lang.Throwable -> L10
            boolean r5 = r5.m37698m()     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto L57
            com.google.android.gms.measurement.internal.s r5 = r3.m36984F0()     // Catch: java.lang.Throwable -> L10
            boolean r5 = r5.m37536p(r4)     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto L57
            r3.m37047u(r4)     // Catch: java.lang.Throwable -> L10
            goto L96
        L57:
            r3.m37003Q()     // Catch: java.lang.Throwable -> L10
            goto L96
        L5b:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L10
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L10
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> L10
            int r7 = r1.length()     // Catch: java.lang.Throwable -> L10
            r2 = 32
            int r7 = java.lang.Math.min(r2, r7)     // Catch: java.lang.Throwable -> L10
            java.lang.String r7 = r1.substring(r0, r7)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.u5 r1 = r3.mo36887a()     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.s5 r1 = r1.m37585t()     // Catch: java.lang.Throwable -> L10
            java.lang.String r2 = "Network upload failed. Will retry later. appId, status, error"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            if (r6 != 0) goto L81
            r6 = r7
        L81:
            r1.m37559d(r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.s r4 = r3.m36984F0()     // Catch: java.lang.Throwable -> L10
            long r5 = r8.m37123c()     // Catch: java.lang.Throwable -> L10
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            r4.m37548w(r5)     // Catch: java.lang.Throwable -> L10
            r3.m37003Q()     // Catch: java.lang.Throwable -> L10
        L96:
            r3.f31736u = r0
            r3.m37005R()
            return
        L9c:
            r3.f31736u = r0
            r3.m37005R()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10472ge.m37049v(java.lang.String, int, java.lang.Throwable, byte[], com.google.android.gms.measurement.internal.je):void");
    }

    /* renamed from: w */
    public final void m37050w(String str, boolean z11, Long l11, Long l12) {
        C10384b6 c10384b6M37508L0 = m36984F0().m37508L0(str);
        if (c10384b6M37508L0 != null) {
            c10384b6M37508L0.m36791e0(z11);
            c10384b6M37508L0.m36795g0(l11);
            c10384b6M37508L0.m36799i0(l12);
            if (c10384b6M37508L0.m36744A()) {
                m36984F0().m37510M0(c10384b6M37508L0, false, false);
            }
        }
    }

    /* renamed from: w0 */
    public final /* synthetic */ C10433e7 m37051w0() {
        return this.f31727l;
    }

    /* renamed from: x */
    public final void m37052x(String str, C9572v6 c9572v6) {
        int iM37220X;
        int iIndexOf;
        Set setM37608F = m36981D0().m37608F(str);
        if (setM37608F != null) {
            c9572v6.m35767L0(setM37608F);
        }
        if (m36981D0().m37612J(str)) {
            c9572v6.m35746B();
        }
        if (m36981D0().m37613K(str)) {
            String strM35835y = c9572v6.m35835y();
            if (!TextUtils.isEmpty(strM35835y) && (iIndexOf = strM35835y.indexOf(".")) != -1) {
                c9572v6.m35837z(strM35835y.substring(0, iIndexOf));
            }
        }
        if (m36981D0().m37614L(str) && (iM37220X = C10552le.m37220X(c9572v6, "_id")) != -1) {
            c9572v6.m35808h1(iM37220X);
        }
        if (m36981D0().m37615M(str)) {
            c9572v6.m35749C0();
        }
        if (m36981D0().m37616N(str)) {
            c9572v6.m35779S();
            if (m37019g(str).m37203o(zzjj.ANALYTICS_STORAGE)) {
                Map map = this.f31709D;
                C10424de c10424de = (C10424de) map.get(str);
                if (c10424de == null || c10424de.f31582b + m36977B0().m37138D(str, AbstractC10734x4.f32406l0) < mo36891e().elapsedRealtime()) {
                    c10424de = new C10424de(this, (byte[]) null);
                    map.put(str, c10424de);
                }
                c9572v6.m35769M0(c10424de.f31581a);
            }
        }
        if (m36981D0().m37617O(str)) {
            c9572v6.m35765K0();
        }
    }

    /* renamed from: x0 */
    public final /* synthetic */ Deque m37053x0() {
        return this.f31732q;
    }

    /* renamed from: y */
    public final void m37054y(String str, C9437n6 c9437n6, Bundle bundle, String str2) {
        List listM61916b = AbstractC19273g.m61916b("_o", "_sn", "_sc", "_si");
        long jM37164y = (C10616pe.m37396N(c9437n6.m35223v()) || C10616pe.m37396N(str)) ? m36977B0().m37164y(str2, true) : m36977B0().m37163x(str2, true);
        long jCodePointCount = c9437n6.m35225x().codePointCount(0, c9437n6.m35225x().length());
        C10616pe c10616peM36999N0 = m36999N0();
        String strM35223v = c9437n6.m35223v();
        m36977B0();
        String strM37441q = c10616peM36999N0.m37441q(strM35223v, 40, true);
        if (jCodePointCount <= jM37164y || listM61916b.contains(c9437n6.m35223v())) {
            return;
        }
        if ("_ev".equals(c9437n6.m35223v())) {
            bundle.putString("_ev", m36999N0().m37441q(c9437n6.m35225x(), m36977B0().m37164y(str2, true), true));
            return;
        }
        mo36887a().m37585t().m37558c("Param value is too long; discarded. Name, value length", strM37441q, Long.valueOf(jCodePointCount));
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", strM37441q);
                bundle.putLong("_el", jCodePointCount);
            }
        }
        bundle.remove(c9437n6.m35223v());
    }

    /* renamed from: y0 */
    public final /* synthetic */ void m37055y0(long j11) {
        this.f31714I = j11;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0072 A[Catch: all -> 0x0016, TryCatch #2 {all -> 0x0016, blocks: (B:4:0x0013, B:8:0x001b, B:16:0x0035, B:21:0x0081, B:20:0x0072, B:22:0x008d, B:24:0x00a4, B:27:0x00b7, B:29:0x00c5, B:31:0x00e5, B:73:0x0220, B:75:0x0233, B:77:0x023d, B:85:0x025d, B:79:0x0243, B:81:0x024d, B:83:0x0253, B:84:0x0257, B:86:0x0260, B:87:0x0267, B:30:0x00d8, B:88:0x0268), top: B:95:0x0013, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d A[Catch: all -> 0x0016, PHI: r0
  0x008d: PHI (r0v2 int) = (r0v0 int), (r0v37 int) binds: [B:9:0x0027, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0016, blocks: (B:4:0x0013, B:8:0x001b, B:16:0x0035, B:21:0x0081, B:20:0x0072, B:22:0x008d, B:24:0x00a4, B:27:0x00b7, B:29:0x00c5, B:31:0x00e5, B:73:0x0220, B:75:0x0233, B:77:0x023d, B:85:0x025d, B:79:0x0243, B:81:0x024d, B:83:0x0253, B:84:0x0257, B:86:0x0260, B:87:0x0267, B:30:0x00d8, B:88:0x0268), top: B:95:0x0013, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5 A[Catch: all -> 0x0016, SQLiteException -> 0x00b4, TryCatch #0 {SQLiteException -> 0x00b4, blocks: (B:24:0x00a4, B:27:0x00b7, B:29:0x00c5, B:31:0x00e5, B:73:0x0220, B:75:0x0233, B:77:0x023d, B:85:0x025d, B:79:0x0243, B:81:0x024d, B:83:0x0253, B:84:0x0257, B:86:0x0260, B:87:0x0267, B:30:0x00d8), top: B:93:0x00a4, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d8 A[Catch: all -> 0x0016, SQLiteException -> 0x00b4, TryCatch #0 {SQLiteException -> 0x00b4, blocks: (B:24:0x00a4, B:27:0x00b7, B:29:0x00c5, B:31:0x00e5, B:73:0x0220, B:75:0x0233, B:77:0x023d, B:85:0x025d, B:79:0x0243, B:81:0x024d, B:83:0x0253, B:84:0x0257, B:86:0x0260, B:87:0x0267, B:30:0x00d8), top: B:93:0x00a4, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fd A[Catch: all -> 0x0156, TryCatch #1 {all -> 0x0156, blocks: (B:32:0x00ec, B:33:0x00f5, B:35:0x00fd, B:37:0x0114, B:41:0x013e, B:43:0x0148, B:47:0x0159, B:48:0x015e, B:50:0x0164, B:52:0x017b, B:54:0x01a0, B:56:0x01bb, B:58:0x01de, B:59:0x01ef, B:60:0x01f3, B:62:0x01f9, B:63:0x0200, B:66:0x020d, B:68:0x0211, B:71:0x0218, B:72:0x0219), top: B:94:0x00ec, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0164 A[Catch: all -> 0x0156, TryCatch #1 {all -> 0x0156, blocks: (B:32:0x00ec, B:33:0x00f5, B:35:0x00fd, B:37:0x0114, B:41:0x013e, B:43:0x0148, B:47:0x0159, B:48:0x015e, B:50:0x0164, B:52:0x017b, B:54:0x01a0, B:56:0x01bb, B:58:0x01de, B:59:0x01ef, B:60:0x01f3, B:62:0x01f9, B:63:0x0200, B:66:0x020d, B:68:0x0211, B:71:0x0218, B:72:0x0219), top: B:94:0x00ec, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01bb A[Catch: all -> 0x0156, TryCatch #1 {all -> 0x0156, blocks: (B:32:0x00ec, B:33:0x00f5, B:35:0x00fd, B:37:0x0114, B:41:0x013e, B:43:0x0148, B:47:0x0159, B:48:0x015e, B:50:0x0164, B:52:0x017b, B:54:0x01a0, B:56:0x01bb, B:58:0x01de, B:59:0x01ef, B:60:0x01f3, B:62:0x01f9, B:63:0x0200, B:66:0x020d, B:68:0x0211, B:71:0x0218, B:72:0x0219), top: B:94:0x00ec, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f9 A[Catch: all -> 0x0156, TRY_LEAVE, TryCatch #1 {all -> 0x0156, blocks: (B:32:0x00ec, B:33:0x00f5, B:35:0x00fd, B:37:0x0114, B:41:0x013e, B:43:0x0148, B:47:0x0159, B:48:0x015e, B:50:0x0164, B:52:0x017b, B:54:0x01a0, B:56:0x01bb, B:58:0x01de, B:59:0x01ef, B:60:0x01f3, B:62:0x01f9, B:63:0x0200, B:66:0x020d, B:68:0x0211, B:71:0x0218, B:72:0x0219), top: B:94:0x00ec, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0243 A[Catch: all -> 0x0016, SQLiteException -> 0x00b4, TryCatch #0 {SQLiteException -> 0x00b4, blocks: (B:24:0x00a4, B:27:0x00b7, B:29:0x00c5, B:31:0x00e5, B:73:0x0220, B:75:0x0233, B:77:0x023d, B:85:0x025d, B:79:0x0243, B:81:0x024d, B:83:0x0253, B:84:0x0257, B:86:0x0260, B:87:0x0267, B:30:0x00d8), top: B:93:0x00a4, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0257 A[Catch: all -> 0x0016, SQLiteException -> 0x00b4, TryCatch #0 {SQLiteException -> 0x00b4, blocks: (B:24:0x00a4, B:27:0x00b7, B:29:0x00c5, B:31:0x00e5, B:73:0x0220, B:75:0x0233, B:77:0x023d, B:85:0x025d, B:79:0x0243, B:81:0x024d, B:83:0x0253, B:84:0x0257, B:86:0x0260, B:87:0x0267, B:30:0x00d8), top: B:93:0x00a4, outer: #2 }] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37056z(boolean r19, int r20, java.lang.Throwable r21, byte[] r22, java.lang.String r23, java.util.List r24) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10472ge.m37056z(boolean, int, java.lang.Throwable, byte[], java.lang.String, java.util.List):void");
    }
}
