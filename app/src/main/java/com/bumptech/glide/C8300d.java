package com.bumptech.glide;

import android.content.Context;
import androidx.collection.C1377a;
import com.bumptech.glide.C8302f;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.load.engine.C8355i;
import com.bumptech.glide.load.engine.bitmap_recycle.C8340e;
import com.bumptech.glide.load.engine.bitmap_recycle.C8344i;
import com.bumptech.glide.load.engine.bitmap_recycle.C8345j;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.manager.C8428e;
import com.bumptech.glide.manager.C8437n;
import com.bumptech.glide.manager.InterfaceC8426c;
import com.bumptech.glide.request.C8448g;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p249gv.C14968f;
import p249gv.C14969g;
import p249gv.C14971i;
import p249gv.InterfaceC14963a;
import p249gv.InterfaceC14970h;
import p278hv.ExecutorServiceC15209a;
import p474ov.AbstractC19976a;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.d */
/* loaded from: classes.dex */
public final class C8300d {

    /* renamed from: c */
    public C8355i f25505c;

    /* renamed from: d */
    public InterfaceC8339d f25506d;

    /* renamed from: e */
    public InterfaceC8337b f25507e;

    /* renamed from: f */
    public InterfaceC14970h f25508f;

    /* renamed from: g */
    public ExecutorServiceC15209a f25509g;

    /* renamed from: h */
    public ExecutorServiceC15209a f25510h;

    /* renamed from: i */
    public InterfaceC14963a.a f25511i;

    /* renamed from: j */
    public C14971i f25512j;

    /* renamed from: k */
    public InterfaceC8426c f25513k;

    /* renamed from: n */
    public C8437n.b f25516n;

    /* renamed from: o */
    public ExecutorServiceC15209a f25517o;

    /* renamed from: p */
    public boolean f25518p;

    /* renamed from: q */
    public List f25519q;

    /* renamed from: a */
    public final Map f25503a = new C1377a();

    /* renamed from: b */
    public final C8302f.a f25504b = new C8302f.a();

    /* renamed from: l */
    public int f25514l = 4;

    /* renamed from: m */
    public ComponentCallbacks2C8299c.a f25515m = new a();

    /* renamed from: com.bumptech.glide.d$a */
    public class a implements ComponentCallbacks2C8299c.a {
        public a() {
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C8299c.a
        public C8448g build() {
            return new C8448g();
        }
    }

    /* renamed from: com.bumptech.glide.d$b */
    public class b implements ComponentCallbacks2C8299c.a {

        /* renamed from: a */
        public final /* synthetic */ C8448g f25521a;

        public b(C8448g c8448g) {
            this.f25521a = c8448g;
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C8299c.a
        public C8448g build() {
            C8448g c8448g = this.f25521a;
            return c8448g != null ? c8448g : new C8448g();
        }
    }

    /* renamed from: com.bumptech.glide.d$c */
    public static final class c {
    }

    /* renamed from: com.bumptech.glide.d$d */
    public static final class d {
    }

    /* renamed from: a */
    public ComponentCallbacks2C8299c m31228a(Context context, List list, AbstractC19976a abstractC19976a) {
        if (this.f25509g == null) {
            this.f25509g = ExecutorServiceC15209a.m53044i();
        }
        if (this.f25510h == null) {
            this.f25510h = ExecutorServiceC15209a.m53042g();
        }
        if (this.f25517o == null) {
            this.f25517o = ExecutorServiceC15209a.m53040e();
        }
        if (this.f25512j == null) {
            this.f25512j = new C14971i.a(context).m52380a();
        }
        if (this.f25513k == null) {
            this.f25513k = new C8428e();
        }
        if (this.f25506d == null) {
            int iM52377b = this.f25512j.m52377b();
            if (iM52377b > 0) {
                this.f25506d = new C8345j(iM52377b);
            } else {
                this.f25506d = new C8340e();
            }
        }
        if (this.f25507e == null) {
            this.f25507e = new C8344i(this.f25512j.m52376a());
        }
        if (this.f25508f == null) {
            this.f25508f = new C14969g(this.f25512j.m52378d());
        }
        if (this.f25511i == null) {
            this.f25511i = new C14968f(context);
        }
        if (this.f25505c == null) {
            this.f25505c = new C8355i(this.f25508f, this.f25511i, this.f25510h, this.f25509g, ExecutorServiceC15209a.m53045j(), this.f25517o, this.f25518p);
        }
        List list2 = this.f25519q;
        if (list2 == null) {
            this.f25519q = Collections.EMPTY_LIST;
        } else {
            this.f25519q = Collections.unmodifiableList(list2);
        }
        return new ComponentCallbacks2C8299c(context, this.f25505c, this.f25508f, this.f25506d, this.f25507e, new C8437n(this.f25516n), this.f25513k, this.f25514l, this.f25515m, this.f25503a, this.f25519q, list, abstractC19976a, this.f25504b.m31246b());
    }

    /* renamed from: b */
    public C8300d m31229b(InterfaceC8339d interfaceC8339d) {
        this.f25506d = interfaceC8339d;
        return this;
    }

    /* renamed from: c */
    public C8300d m31230c(ComponentCallbacks2C8299c.a aVar) {
        this.f25515m = (ComponentCallbacks2C8299c.a) AbstractC21945k.m70053d(aVar);
        return this;
    }

    /* renamed from: d */
    public C8300d m31231d(C8448g c8448g) {
        return m31230c(new b(c8448g));
    }

    /* renamed from: e */
    public C8300d m31232e(InterfaceC14963a.a aVar) {
        this.f25511i = aVar;
        return this;
    }

    /* renamed from: f */
    public C8300d m31233f(InterfaceC14970h interfaceC14970h) {
        this.f25508f = interfaceC14970h;
        return this;
    }

    /* renamed from: g */
    public void m31234g(C8437n.b bVar) {
        this.f25516n = bVar;
    }
}
