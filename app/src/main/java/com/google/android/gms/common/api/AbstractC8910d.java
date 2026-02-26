package com.google.android.gms.common.api;

import a00.C0013d;
import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import androidx.collection.C1377a;
import b00.C3158h;
import b00.C3173k2;
import b00.C3197q2;
import b00.C3203s0;
import b00.InterfaceC3146e;
import b00.InterfaceC3178m;
import b00.InterfaceC3194q;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.internal.AbstractC8917a;
import d00.AbstractC13910m;
import d00.C13883d;
import f10.AbstractC14399d;
import f10.C14396a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.google.android.gms.common.api.d */
/* loaded from: classes.dex */
public abstract class AbstractC8910d {

    /* renamed from: a */
    public static final Set f28164a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: com.google.android.gms.common.api.d$a */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a */
        public Account f28165a;

        /* renamed from: d */
        public int f28168d;

        /* renamed from: e */
        public View f28169e;

        /* renamed from: f */
        public String f28170f;

        /* renamed from: g */
        public String f28171g;

        /* renamed from: i */
        public final Context f28173i;

        /* renamed from: k */
        public C3158h f28175k;

        /* renamed from: m */
        public c f28177m;

        /* renamed from: n */
        public Looper f28178n;

        /* renamed from: b */
        public final Set f28166b = new HashSet();

        /* renamed from: c */
        public final Set f28167c = new HashSet();

        /* renamed from: h */
        public final Map f28172h = new C1377a();

        /* renamed from: j */
        public final Map f28174j = new C1377a();

        /* renamed from: l */
        public int f28176l = -1;

        /* renamed from: o */
        public C0013d f28179o = C0013d.m8p();

        /* renamed from: p */
        public C8907a.a f28180p = AbstractC14399d.f42609c;

        /* renamed from: q */
        public final ArrayList f28181q = new ArrayList();

        /* renamed from: r */
        public final ArrayList f28182r = new ArrayList();

        public a(Context context) {
            this.f28173i = context;
            this.f28178n = context.getMainLooper();
            this.f28170f = context.getPackageName();
            this.f28171g = context.getClass().getName();
        }

        /* renamed from: a */
        public a m34062a(C8907a c8907a) {
            AbstractC13910m.m49336m(c8907a, "Api must not be null");
            this.f28174j.put(c8907a, null);
            List listMo34021a = ((C8907a.e) AbstractC13910m.m49336m(c8907a.m34015a(), "Base client builder must not be null")).mo34021a(null);
            this.f28167c.addAll(listMo34021a);
            this.f28166b.addAll(listMo34021a);
            return this;
        }

        /* renamed from: b */
        public a m34063b(b bVar) {
            AbstractC13910m.m49336m(bVar, "Listener must not be null");
            this.f28181q.add(bVar);
            return this;
        }

        /* renamed from: c */
        public a m34064c(c cVar) {
            AbstractC13910m.m49336m(cVar, "Listener must not be null");
            this.f28182r.add(cVar);
            return this;
        }

        /* renamed from: d */
        public AbstractC8910d m34065d() {
            Map map = this.f28174j;
            AbstractC13910m.m49325b(!map.isEmpty(), "must call addApi() to add at least one API");
            C13883d c13883dM34066e = m34066e();
            Map mapM49257h = c13883dM34066e.m49257h();
            C1377a c1377a = new C1377a();
            C1377a c1377a2 = new C1377a();
            ArrayList arrayList = new ArrayList();
            C8907a c8907a = null;
            boolean z11 = false;
            for (C8907a c8907a2 : map.keySet()) {
                Object obj = map.get(c8907a2);
                boolean z12 = mapM49257h.get(c8907a2) != null;
                c1377a.put(c8907a2, Boolean.valueOf(z12));
                C3197q2 c3197q2 = new C3197q2(c8907a2, z12);
                arrayList.add(c3197q2);
                C8907a.a aVar = (C8907a.a) AbstractC13910m.m49335l(c8907a2.m34016b());
                C8907a.f fVarMo34020d = aVar.mo34020d(this.f28173i, this.f28178n, c13883dM34066e, obj, c3197q2, c3197q2);
                c1377a2.put(c8907a2.m34017c(), fVarMo34020d);
                if (aVar.m34022b() == 1) {
                    z11 = obj != null;
                }
                if (fVarMo34020d.mo34024c()) {
                    if (c8907a != null) {
                        String strM34018d = c8907a2.m34018d();
                        String strM34018d2 = c8907a.m34018d();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strM34018d).length() + 21 + String.valueOf(strM34018d2).length());
                        sb2.append(strM34018d);
                        sb2.append(" cannot be used with ");
                        sb2.append(strM34018d2);
                        throw new IllegalStateException(sb2.toString());
                    }
                    c8907a = c8907a2;
                }
            }
            if (c8907a != null) {
                if (z11) {
                    String strM34018d3 = c8907a.m34018d();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(strM34018d3).length() + 82);
                    sb3.append("With using ");
                    sb3.append(strM34018d3);
                    sb3.append(", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                    throw new IllegalStateException(sb3.toString());
                }
                AbstractC13910m.m49341r(this.f28165a == null, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", c8907a.m34018d());
                AbstractC13910m.m49341r(this.f28166b.equals(this.f28167c), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", c8907a.m34018d());
            }
            C3203s0 c3203s0 = new C3203s0(this.f28173i, new ReentrantLock(), this.f28178n, c13883dM34066e, this.f28179o, this.f28180p, c1377a, this.f28181q, this.f28182r, c1377a2, this.f28176l, C3203s0.m14817r(c1377a2.values(), true), arrayList);
            synchronized (AbstractC8910d.f28164a) {
                AbstractC8910d.f28164a.add(c3203s0);
            }
            if (this.f28176l >= 0) {
                C3173k2.m14743t(this.f28175k).m14746u(this.f28176l, c3203s0, this.f28177m);
            }
            return c3203s0;
        }

        /* renamed from: e */
        public final C13883d m34066e() {
            C14396a c14396a = C14396a.f42597j;
            Map map = this.f28174j;
            C8907a c8907a = AbstractC14399d.f42613g;
            if (map.containsKey(c8907a)) {
                c14396a = (C14396a) map.get(c8907a);
            }
            return new C13883d(this.f28165a, this.f28166b, this.f28172h, this.f28168d, this.f28169e, this.f28170f, this.f28171g, c14396a, false);
        }
    }

    /* renamed from: com.google.android.gms.common.api.d$b */
    public interface b extends InterfaceC3146e {
    }

    /* renamed from: com.google.android.gms.common.api.d$c */
    public interface c extends InterfaceC3178m {
    }

    /* renamed from: h */
    public static Set m34060h() {
        Set set = f28164a;
        synchronized (set) {
        }
        return set;
    }

    /* renamed from: d */
    public abstract void mo14819d();

    /* renamed from: e */
    public abstract void mo14820e();

    /* renamed from: f */
    public abstract void mo14821f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: g */
    public abstract AbstractC8917a mo14732g(AbstractC8917a abstractC8917a);

    /* renamed from: i */
    public abstract Looper mo14733i();

    /* renamed from: j */
    public boolean mo14822j(InterfaceC3194q interfaceC3194q) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: k */
    public void mo14823k() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public abstract void mo14824l(c cVar);

    /* renamed from: m */
    public abstract void mo14825m(c cVar);
}
