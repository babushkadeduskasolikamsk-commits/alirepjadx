package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.core.C2880b;
import androidx.window.layout.InterfaceC2900j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.layout.k */
/* loaded from: classes3.dex */
public final class C2901k implements InterfaceC2900j {

    /* renamed from: d */
    public static final a f10511d = new a(null);

    /* renamed from: a */
    public final C2880b f10512a;

    /* renamed from: b */
    public final b f10513b;

    /* renamed from: c */
    public final InterfaceC2900j.b f10514c;

    /* renamed from: androidx.window.layout.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m13664a(C2880b bounds) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            if (bounds.m13588d() == 0 && bounds.m13585a() == 0) {
                throw new IllegalArgumentException("Bounds must be non zero");
            }
            if (bounds.m13586b() != 0 && bounds.m13587c() != 0) {
                throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
            }
        }

        public a() {
        }
    }

    /* renamed from: androidx.window.layout.k$b */
    public static final class b {

        /* renamed from: b */
        public static final a f10515b = new a(null);

        /* renamed from: c */
        public static final b f10516c = new b("FOLD");

        /* renamed from: d */
        public static final b f10517d = new b("HINGE");

        /* renamed from: a */
        public final String f10518a;

        /* renamed from: androidx.window.layout.k$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final b m13667a() {
                return b.f10516c;
            }

            /* renamed from: b */
            public final b m13668b() {
                return b.f10517d;
            }

            public a() {
            }
        }

        public b(String str) {
            this.f10518a = str;
        }

        public String toString() {
            return this.f10518a;
        }
    }

    public C2901k(C2880b featureBounds, b type, InterfaceC2900j.b state) {
        Intrinsics.checkNotNullParameter(featureBounds, "featureBounds");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.f10512a = featureBounds;
        this.f10513b = type;
        this.f10514c = state;
        f10511d.m13664a(featureBounds);
    }

    @Override // androidx.window.layout.InterfaceC2900j
    /* renamed from: a */
    public boolean mo13661a() {
        b bVar = this.f10513b;
        b.a aVar = b.f10515b;
        if (Intrinsics.areEqual(bVar, aVar.m13668b())) {
            return true;
        }
        return Intrinsics.areEqual(this.f10513b, aVar.m13667a()) && Intrinsics.areEqual(m13663c(), InterfaceC2900j.b.f10509d);
    }

    @Override // androidx.window.layout.InterfaceC2900j
    /* renamed from: b */
    public InterfaceC2900j.a mo13662b() {
        return this.f10512a.m13588d() > this.f10512a.m13585a() ? InterfaceC2900j.a.f10505d : InterfaceC2900j.a.f10504c;
    }

    /* renamed from: c */
    public InterfaceC2900j.b m13663c() {
        return this.f10514c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C2901k.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        }
        C2901k c2901k = (C2901k) obj;
        return Intrinsics.areEqual(this.f10512a, c2901k.f10512a) && Intrinsics.areEqual(this.f10513b, c2901k.f10513b) && Intrinsics.areEqual(m13663c(), c2901k.m13663c());
    }

    @Override // androidx.window.layout.InterfaceC2895e
    public Rect getBounds() {
        return this.f10512a.m13590f();
    }

    public int hashCode() {
        return (((this.f10512a.hashCode() * 31) + this.f10513b.hashCode()) * 31) + m13663c().hashCode();
    }

    public String toString() {
        return ((Object) C2901k.class.getSimpleName()) + " { " + this.f10512a + ", type=" + this.f10513b + ", state=" + m13663c() + " }";
    }
}
