package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.p117my.tracker.ads.AdEvent;
import com.p117my.tracker.miniapps.MiniAppEvent;
import com.p117my.tracker.obfuscated.AbstractC12719t;
import com.p117my.tracker.obfuscated.C12684k0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.KotlinVersion;
import org.json.JSONObject;

/* renamed from: com.my.tracker.obfuscated.m */
/* loaded from: classes.dex */
public final class C12691m {

    /* renamed from: b */
    final C12732w0 f38074b;

    /* renamed from: c */
    final Context f38075c;

    /* renamed from: d */
    final a f38076d;

    /* renamed from: e */
    C12656e0 f38077e;

    /* renamed from: a */
    final Map<Integer, Long> f38073a = new HashMap();

    /* renamed from: f */
    long f38078f = 0;

    /* renamed from: com.my.tracker.obfuscated.m$a */
    public interface a {
        /* renamed from: a */
        void mo45939a();

        /* renamed from: a */
        void mo45940a(String str);
    }

    /* renamed from: com.my.tracker.obfuscated.m$b */
    public interface b {
        /* renamed from: a */
        void mo46230a(List<C12712r0> list);
    }

    private C12691m(C12732w0 c12732w0, a aVar, Context context) {
        this.f38074b = c12732w0;
        this.f38076d = aVar;
        this.f38075c = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C12691m m46140a(C12732w0 c12732w0, a aVar, Context context) {
        return new C12691m(c12732w0, aVar, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m46176e() {
        if (m46163a(this.f38077e)) {
            return;
        }
        m46224c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m46178f() {
        if (this.f38077e != null) {
            C12728v0.m46443b("EventTracker error: tracker has already been initialized");
            return;
        }
        C12656e0 c12656e0M46009a = C12656e0.m46009a(this.f38074b, this.f38075c);
        this.f38077e = c12656e0M46009a;
        if (m46163a(c12656e0M46009a)) {
            return;
        }
        this.f38078f = C12688l0.m46097a(this.f38075c).m46123j();
        m46217b();
    }

    /* renamed from: b */
    public void m46217b() {
        int iM46474f;
        C12656e0 c12656e0 = this.f38077e;
        if (c12656e0 == null) {
            return;
        }
        if (c12656e0.m46010a() != 0 || ((iM46474f = this.f38074b.m46474f()) > 0 && C12724u0.m46431a() - this.f38078f <= iM46474f)) {
            m46224c();
        }
    }

    /* renamed from: c */
    public void m46224c() {
        if (this.f38077e == null) {
            return;
        }
        this.f38076d.mo45939a();
        AbstractC12719t.b<String> bVarM46039c = this.f38077e.m46039c();
        if (bVarM46039c == null) {
            return;
        }
        String strM46423a = bVarM46039c.m46423a();
        if (TextUtils.isEmpty(strM46423a)) {
            return;
        }
        this.f38076d.mo45940a(strM46423a);
    }

    /* renamed from: d */
    public void m46227d() {
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.v1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38381a.m46178f();
            }
        });
    }

    /* renamed from: g */
    public void m46229g() {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.d2
            @Override // java.lang.Runnable
            public final void run() {
                this.f37957a.m46143a(jM46431a);
            }
        });
    }

    /* renamed from: a */
    private static Map<String, String> m46141a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        return new HashMap(map);
    }

    /* renamed from: b */
    public void m46218b(final float f11) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.z1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38431a.m46165b(jCurrentTimeMillis, f11);
            }
        });
    }

    /* renamed from: c */
    public void m46225c(final float f11) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.h2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38011a.m46173c(jCurrentTimeMillis, f11);
            }
        });
    }

    /* renamed from: d */
    public void m46228d(Map<String, String> map) {
        final long jM46431a = C12724u0.m46431a();
        final Map<String, String> mapM46141a = m46141a(map);
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.s1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38348a.m46170b(mapM46141a, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m46173c(long j11, float f11) {
        if (m46163a(this.f38077e) || m46162a(29, j11)) {
            return;
        }
        long j12 = (long) (f11 * 1000.0f);
        this.f38077e.m46040c(j12, C12724u0.m46433b(j11));
    }

    /* renamed from: a */
    public void m46200a() {
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.j2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38053a.m46176e();
            }
        });
    }

    /* renamed from: b */
    public void m46219b(final float f11, final float f12, final float f13) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.m2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38089a.m46166b(jCurrentTimeMillis, f11, f12, f13);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m46165b(long j11, float f11) {
        if (m46163a(this.f38077e) || m46162a(28, j11)) {
            return;
        }
        long j12 = (long) (f11 * 1000.0f);
        this.f38077e.m46033b(j12, C12724u0.m46433b(j11));
    }

    /* renamed from: a */
    public void m46201a(final float f11) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.p1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38293a.m46144a(jCurrentTimeMillis, f11);
            }
        });
    }

    /* renamed from: c */
    public void m46226c(Map<String, String> map) {
        final long jM46431a = C12724u0.m46431a();
        final Map<String, String> mapM46141a = m46141a(map);
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.t1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38358a.m46158a(mapM46141a, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m46166b(long j11, float f11, float f12, float f13) {
        if (m46163a(this.f38077e) || m46162a(26, j11)) {
            return;
        }
        long jM46433b = C12724u0.m46433b(j11);
        this.f38077e.m46034b((long) (f11 * 1000.0f), (long) (f12 * 1000.0f), (long) (f13 * 1000.0f), jM46433b);
    }

    /* renamed from: a */
    public void m46202a(final float f11, final float f12, final float f13) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.p2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38296a.m46145a(jCurrentTimeMillis, f11, f12, f13);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m46167b(b bVar) {
        bVar.mo46230a(m46163a(this.f38077e) ? Collections.EMPTY_LIST : this.f38077e.m46030b());
    }

    /* renamed from: a */
    public void m46203a(final int i11, Map<String, String> map) {
        final long jM46431a = C12724u0.m46431a();
        final Map<String, String> mapM46141a = m46141a(map);
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.y1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38421a.m46157a(mapM46141a, i11, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46142a(int i11, byte[] bArr, boolean z11, boolean z12, long j11, Runnable runnable) {
        if (!m46163a(this.f38077e) && this.f38077e.m46015a(i11, bArr, z11, z12, j11)) {
            m46217b();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: b */
    public void m46220b(final String str) {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.a2
            @Override // java.lang.Runnable
            public final void run() {
                this.f37879a.m46151a(str, jM46431a);
            }
        });
    }

    /* renamed from: a */
    public void m46204a(final int i11, final byte[] bArr, final boolean z11, final boolean z12, final Runnable runnable) {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.r1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38324a.m46142a(i11, bArr, z11, z12, jM46431a, runnable);
            }
        });
    }

    /* renamed from: b */
    public void m46221b(final String str, final String str2, final long j11, final long j12) {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.w1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38402a.m46169b(str, str2, j11, j12, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46143a(long j11) {
        if (m46163a(this.f38077e)) {
            return;
        }
        boolean zM46041d = this.f38077e.m46041d(j11, C12688l0.m46097a(this.f38075c).m46127l());
        if (this.f38077e.m46016a(j11)) {
            zM46041d = true;
        }
        if (zM46041d) {
            m46224c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m46169b(String str, String str2, long j11, long j12, long j13) {
        if (!m46163a(this.f38077e) && this.f38077e.m46036b(str, str2, j11, j12, j13)) {
            m46217b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46144a(long j11, float f11) {
        if (m46163a(this.f38077e) || m46162a(25, j11)) {
            return;
        }
        long j12 = (long) (f11 * 1000.0f);
        this.f38077e.m46017a(j12, C12724u0.m46433b(j11));
    }

    /* renamed from: b */
    public void m46222b(final String str, final String str2, Map<String, String> map) {
        final long jM46431a = C12724u0.m46431a();
        final Map<String, String> mapM46141a = m46141a(map);
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.c2
            @Override // java.lang.Runnable
            public final void run() {
                this.f37941a.m46171b(mapM46141a, str, str2, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46145a(long j11, float f11, float f12, float f13) {
        if (m46163a(this.f38077e) || m46162a(27, j11)) {
            return;
        }
        long jM46433b = C12724u0.m46433b(j11);
        this.f38077e.m46018a((long) (f11 * 1000.0f), (long) (f12 * 1000.0f), (long) (f13 * 1000.0f), jM46433b);
    }

    /* renamed from: b */
    public void m46223b(final List<C12712r0> list) {
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.q1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38314a.m46156a(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m46170b(Map map, long j11) {
        if (m46163a(this.f38077e) || m46172b((Map<String, String>) map) || !this.f38077e.m46038b((Map<String, String>) map, j11)) {
            return;
        }
        m46217b();
    }

    /* renamed from: a */
    public void m46205a(final long j11, final String str, final C12684k0.a aVar) {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.f2
            @Override // java.lang.Runnable
            public final void run() {
                this.f37989a.m46146a(j11, str, aVar, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46146a(long j11, String str, C12684k0.a aVar, long j12) {
        if (!m46163a(this.f38077e) && this.f38077e.m46019a(j11, str, aVar, j12)) {
            C12688l0.m46097a(this.f38075c).m46107b(j12);
            this.f38078f = j12;
            m46217b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m46171b(Map map, String str, String str2, long j11) {
        if (m46163a(this.f38077e) || m46172b((Map<String, String>) map) || !this.f38077e.m46037b(str, str2, (Map<String, String>) map, j11)) {
            return;
        }
        m46217b();
    }

    /* renamed from: b */
    public static boolean m46172b(Map<String, String> map) {
        if (map == null) {
            return false;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (m46164a(entry.getKey()) || m46164a(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m46206a(final AdEvent adEvent) {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.o2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38286a.m46147a(adEvent, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46147a(AdEvent adEvent, long j11) {
        if (!m46163a(this.f38077e) && this.f38077e.m46020a(adEvent, j11)) {
            m46217b();
        }
    }

    /* renamed from: a */
    public void m46207a(final MiniAppEvent miniAppEvent) {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.i2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38018a.m46148a(miniAppEvent, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46148a(MiniAppEvent miniAppEvent, long j11) {
        if (m46163a(this.f38077e) || m46164a(miniAppEvent.name) || m46172b(miniAppEvent.eventParams) || !this.f38077e.m46021a(miniAppEvent, j11)) {
            return;
        }
        m46217b();
    }

    /* renamed from: a */
    public void m46208a(final b bVar) {
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.e2
            @Override // java.lang.Runnable
            public final void run() {
                this.f37979a.m46167b(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46149a(b bVar, List list) {
        if (m46163a(this.f38077e)) {
            bVar.mo46230a(Collections.EMPTY_LIST);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f38077e.m46011a((C12712r0) it.next());
        }
        bVar.mo46230a(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46151a(String str, long j11) {
        if (!m46163a(this.f38077e) && this.f38077e.m46023a(str, j11)) {
            m46217b();
        }
    }

    /* renamed from: a */
    public void m46209a(final String str, final String str2) {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.l2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38069a.m46152a(str, str2, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46152a(String str, String str2, long j11) {
        if (!m46163a(this.f38077e) && this.f38077e.m46024a(str, str2, j11)) {
            m46217b();
        }
    }

    /* renamed from: a */
    public void m46210a(final String str, final String str2, final long j11, final long j12) {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.b2
            @Override // java.lang.Runnable
            public final void run() {
                this.f37901a.m46153a(str, str2, j11, j12, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46153a(String str, String str2, long j11, long j12, long j13) {
        if (!m46163a(this.f38077e) && this.f38077e.m46025a(str, str2, j11, j12, j13)) {
            m46217b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46154a(String str, String str2, long j11, Runnable runnable) {
        if (m46163a(this.f38077e)) {
            return;
        }
        if (this.f38077e.m46035b(str, str2, j11)) {
            m46217b();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public void m46211a(final String str, final String str2, final Runnable runnable) {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.o1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38281a.m46154a(str, str2, jM46431a, runnable);
            }
        });
    }

    /* renamed from: a */
    public void m46212a(final String str, final String str2, final String str3, final String str4, final String str5) {
        final long jM46431a = C12724u0.m46431a();
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.n2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38246a.m46155a(str, str2, str3, str4, str5, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46155a(String str, String str2, String str3, String str4, String str5, long j11) {
        if (!m46163a(this.f38077e) && this.f38077e.m46026a(str, str2, str3, str4, str5, j11)) {
            C12688l0.m46097a(this.f38075c).m46107b(j11);
            this.f38078f = j11;
            m46217b();
        }
    }

    /* renamed from: a */
    public void m46213a(final String str, final String str2, Map<String, String> map) {
        final long jM46431a = C12724u0.m46431a();
        final Map<String, String> mapM46141a = m46141a(map);
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.k2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38060a.m46160a(mapM46141a, str, str2, jM46431a);
            }
        });
    }

    /* renamed from: a */
    public void m46214a(final String str, Map<String, String> map) {
        final long jM46431a = C12724u0.m46431a();
        final Map<String, String> mapM46141a = m46141a(map);
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.g2
            @Override // java.lang.Runnable
            public final void run() {
                this.f37999a.m46159a(mapM46141a, str, jM46431a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46156a(List list) {
        if (m46163a(this.f38077e)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C12712r0 c12712r0 = (C12712r0) it.next();
            this.f38077e.m46022a(c12712r0, (Map<String, String>) null);
            this.f38077e.m46032b(c12712r0);
        }
        m46217b();
    }

    /* renamed from: a */
    public void m46215a(final List<C12712r0> list, final b bVar) {
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.x1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38414a.m46149a(bVar, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46157a(Map map, int i11, long j11) {
        if (m46163a(this.f38077e) || m46172b((Map<String, String>) map) || !this.f38077e.m46013a(i11, (Map<String, String>) map, j11)) {
            return;
        }
        m46217b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46158a(Map map, long j11) {
        if (m46163a(this.f38077e) || m46172b((Map<String, String>) map) || !this.f38077e.m46029a((Map<String, String>) map, j11)) {
            return;
        }
        m46217b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46159a(Map map, String str, long j11) {
        if (m46163a(this.f38077e) || m46172b((Map<String, String>) map) || m46164a(str) || !this.f38077e.m46028a(str, (Map<String, String>) map, j11)) {
            return;
        }
        m46217b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46160a(Map map, String str, String str2, long j11) {
        if (m46163a(this.f38077e) || m46172b((Map<String, String>) map) || !this.f38077e.m46027a(str, str2, (Map<String, String>) map, j11)) {
            return;
        }
        m46217b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46161a(Map map, JSONObject jSONObject, String str, long j11, JSONObject jSONObject2, Map map2) {
        if (m46163a(this.f38077e) || m46172b((Map<String, String>) map)) {
            return;
        }
        if (this.f38077e.m46022a(C12712r0.m46397a(jSONObject, str, j11).m46399a(jSONObject2), (Map<String, String>) map2)) {
            m46217b();
        }
    }

    /* renamed from: a */
    public void m46216a(final JSONObject jSONObject, final JSONObject jSONObject2, final String str, final Map<String, String> map) {
        final long jM46431a = C12724u0.m46431a();
        final Map<String, String> mapM46141a = m46141a(map);
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.u1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38364a.m46161a(mapM46141a, jSONObject2, str, jM46431a, jSONObject, map);
            }
        });
    }

    /* renamed from: a */
    private boolean m46162a(int i11, long j11) {
        Long l11 = this.f38073a.get(Integer.valueOf(i11));
        if (l11 == null || j11 - l11.longValue() >= 800) {
            this.f38073a.put(Integer.valueOf(i11), Long.valueOf(j11));
            return false;
        }
        C12728v0.m46439a(String.format(Locale.ENGLISH, "EventTracker: event with type %d was throttled", Integer.valueOf(i11)));
        return true;
    }

    /* renamed from: a */
    public static boolean m46163a(C12656e0 c12656e0) {
        if (c12656e0 != null) {
            return false;
        }
        C12728v0.m46443b("EventTracker error: repository is null");
        return true;
    }

    /* renamed from: a */
    public static boolean m46164a(String str) {
        if (str == null || str.length() <= 255) {
            return false;
        }
        C12728v0.m46443b("EventTracker error: length of the string " + str + " is more than " + KotlinVersion.MAX_COMPONENT_VALUE + ", event ignored");
        return true;
    }
}
