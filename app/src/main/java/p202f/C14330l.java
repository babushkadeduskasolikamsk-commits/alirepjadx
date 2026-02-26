package p202f;

import android.os.Handler;
import android.taobao.windvane.config.C0301a;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.C13871d;
import p142d0.InterfaceC13869b;

/* renamed from: f.l */
/* loaded from: classes.dex */
public class C14330l implements InterfaceC13869b {

    /* renamed from: b */
    public static boolean f42423b = false;

    /* renamed from: c */
    public static boolean f42424c = false;

    /* renamed from: d */
    public static boolean f42425d = false;

    /* renamed from: e */
    public static boolean f42426e = false;

    /* renamed from: f */
    public static boolean f42427f = false;

    /* renamed from: g */
    public static boolean f42428g = false;

    /* renamed from: h */
    public static boolean f42429h = false;

    /* renamed from: i */
    public static String f42430i = "";

    /* renamed from: j */
    public static long f42431j = -1;

    /* renamed from: k */
    public static HashSet f42432k = new HashSet();

    /* renamed from: l */
    public static HashSet f42433l = new HashSet();

    /* renamed from: a */
    public Handler f42434a;

    /* renamed from: f.l$a */
    /* loaded from: classes3.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f42435a;

        public a(String str) {
            this.f42435a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14330l.this.m50563e(this.f42435a);
        }
    }

    /* renamed from: f.l$b */
    public static class b {

        /* renamed from: a */
        public static final C14330l f42437a = new C14330l(null);
    }

    public /* synthetic */ C14330l(a aVar) {
        this();
    }

    /* renamed from: b */
    public static boolean m50551b() {
        if (!f42424c) {
            return false;
        }
        if (f42425d || f42426e) {
            return true;
        }
        return f42431j > 0 && System.currentTimeMillis() - f42431j > 3600000;
    }

    /* renamed from: c */
    public static boolean m50552c() {
        if (C0301a.f761b.f42354N && !TextUtils.isEmpty(f42430i)) {
            if (!f42423b) {
                f42423b = true;
                m50560p();
            }
            HashSet hashSet = f42432k;
            if (hashSet != null && hashSet.size() > 0) {
                return f42427f || f42428g || !f42424c;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static C14330l m50553f() {
        return b.f42437a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m50554i() {
        /*
            f.f r0 = android.taobao.windvane.config.C0301a.f761b
            boolean r1 = r0.f42354N
            java.lang.String r0 = r0.f42355O
            boolean r2 = p202f.C14330l.f42429h
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L14
            if (r1 != 0) goto L14
            p202f.C14330l.f42425d = r3
            p202f.C14330l.f42427f = r4
        L12:
            r4 = 1
            goto L1d
        L14:
            if (r2 != 0) goto L1d
            if (r1 == 0) goto L1d
            p202f.C14330l.f42425d = r3
            p202f.C14330l.f42427f = r3
            goto L12
        L1d:
            java.lang.String r2 = p202f.C14330l.f42430i
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L30
            p202f.C14330l.f42425d = r3
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L31
            p202f.C14330l.f42427f = r3
            goto L31
        L30:
            r3 = r4
        L31:
            p202f.C14330l.f42429h = r1
            p202f.C14330l.f42430i = r0
            if (r3 != 0) goto L3d
            boolean r0 = p202f.C14330l.f42423b
            if (r0 != 0) goto L3c
            goto L3d
        L3c:
            return
        L3d:
            m50560p()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p202f.C14330l.m50554i():void");
    }

    /* renamed from: j */
    public static void m50555j(String str) {
        if (TextUtils.isEmpty(str) || !str.equals(f42430i)) {
            return;
        }
        f42426e = true;
        f42428g = true;
        m50560p();
    }

    /* renamed from: k */
    public static HashSet m50556k() {
        return f42432k;
    }

    /* renamed from: l */
    public static void m50557l() {
        f42425d = false;
        f42426e = false;
    }

    /* renamed from: m */
    public static void m50558m() {
        f42427f = false;
        f42428g = false;
    }

    /* renamed from: o */
    public static void m50559o(boolean z11) {
        f42424c = z11;
        if (z11) {
            f42431j = System.currentTimeMillis();
        } else {
            f42431j = -1L;
        }
    }

    /* renamed from: p */
    public static void m50560p() {
        Object obj;
        if (!C0301a.f761b.f42354N || TextUtils.isEmpty(f42430i)) {
            f42432k = new HashSet();
            return;
        }
        C13870c c13870cM49180f = C13871d.m49175c().m49180f(6011, f42430i);
        if (c13870cM49180f.f41218a && (obj = c13870cM49180f.f41219b) != null && (obj instanceof HashSet)) {
            f42432k = (HashSet) obj;
            f42423b = true;
        }
    }

    /* renamed from: a */
    public void m50561a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.indexOf("#") > 0) {
            str = str.substring(0, str.indexOf("#"));
        }
        f42433l.add(str);
        m50566n(str);
    }

    /* renamed from: d */
    public boolean m50562d(String str) {
        if (!C0301a.f761b.f42356P || TextUtils.isEmpty(str)) {
            return false;
        }
        if (f42432k.isEmpty()) {
            return true;
        }
        Iterator it = f42432k.iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public void m50563e(String str) {
        if (str.indexOf("#") > 0) {
            str = str.substring(0, str.indexOf("#"));
        }
        f42433l.remove(str);
    }

    /* renamed from: g */
    public boolean m50564g(String str) {
        if (str.indexOf("#") > 0) {
            str = str.substring(0, str.indexOf("#"));
        }
        return f42433l.contains(str);
    }

    /* renamed from: h */
    public final void m50565h() {
        C13871d.m49175c().m49176a(this);
    }

    /* renamed from: n */
    public final void m50566n(String str) {
        if (f42433l.size() <= 0) {
            return;
        }
        if (this.f42434a == null) {
            this.f42434a = new Handler();
        }
        this.f42434a.postDelayed(new a(str), 10000L);
    }

    @Override // p142d0.InterfaceC13869b
    public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
        if (i11 == 6008) {
            m50555j((String) objArr[0]);
            return null;
        }
        if (i11 != 6012) {
            return null;
        }
        m50554i();
        return null;
    }

    public C14330l() {
        this.f42434a = null;
        m50565h();
    }
}
