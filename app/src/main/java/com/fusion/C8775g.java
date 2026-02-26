package com.fusion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.g */
/* loaded from: classes4.dex */
public final class C8775g {

    /* renamed from: e */
    public static final a f27107e = new a(null);

    /* renamed from: f */
    public static C8775g f27108f;

    /* renamed from: g */
    public static C8775g f27109g;

    /* renamed from: a */
    public final C8775g f27110a;

    /* renamed from: b */
    public boolean f27111b;

    /* renamed from: c */
    public boolean f27112c;

    /* renamed from: d */
    public final List f27113d;

    /* renamed from: com.fusion.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m32935a(InterfaceC8854o callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            C8775g c8775g = C8775g.f27108f;
            if (c8775g != null) {
                c8775g.m32931e(callback);
            } else {
                callback.mo32437b(false);
            }
        }

        /* renamed from: b */
        public final C8775g m32936b(boolean z11) {
            C8775g c8775g;
            C8775g c8775g2 = new C8775g(C8775g.f27108f, z11 || (C8775g.f27109g != null));
            if (z11 && (c8775g = C8775g.f27108f) != null) {
                c8775g.m32933g();
            }
            C8775g.f27108f = c8775g2;
            return c8775g2;
        }

        public a() {
        }
    }

    public C8775g(C8775g c8775g, boolean z11) {
        List list;
        this.f27110a = c8775g;
        this.f27111b = z11;
        this.f27113d = (c8775g == null || (list = c8775g.f27113d) == null) ? new ArrayList() : list;
    }

    /* renamed from: a */
    public final void m32930a() {
        if (f27108f == this) {
            C8775g c8775g = this.f27110a;
            if (c8775g != null) {
                c8775g.m32934h();
                f27108f = this.f27110a;
            } else {
                f27108f = null;
                Iterator it = this.f27113d.iterator();
                while (it.hasNext()) {
                    ((InterfaceC8854o) it.next()).mo32436a();
                }
            }
        }
    }

    /* renamed from: e */
    public final void m32931e(InterfaceC8854o callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.f27112c) {
            throw new IllegalArgumentException("Transaction has been aborted");
        }
        this.f27113d.add(callback);
    }

    /* renamed from: f */
    public final void m32932f() {
        if (this.f27112c) {
            throw new IllegalArgumentException("Transaction has been aborted");
        }
        if (f27108f != this) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C8775g c8775g = this.f27110a;
        if (c8775g != null) {
            f27108f = c8775g;
            return;
        }
        f27108f = null;
        C8775g c8775g2 = f27109g;
        f27109g = this;
        try {
            Iterator it = this.f27113d.iterator();
            while (it.hasNext()) {
                ((InterfaceC8854o) it.next()).mo32437b(this.f27111b);
            }
        } finally {
            f27109g = c8775g2;
        }
    }

    /* renamed from: g */
    public final void m32933g() {
        C8775g c8775g = this.f27110a;
        if (c8775g != null) {
            c8775g.m32933g();
        }
        this.f27111b = true;
    }

    /* renamed from: h */
    public final void m32934h() {
        this.f27112c = true;
    }
}
