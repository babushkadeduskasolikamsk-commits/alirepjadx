package androidx.view;

import android.os.Bundle;
import androidx.view.Lifecycle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.savedstate.d */
/* loaded from: classes.dex */
public final class C2769d {

    /* renamed from: d */
    public static final a f9937d = new a(null);

    /* renamed from: a */
    public final InterfaceC2770e f9938a;

    /* renamed from: b */
    public final C2768c f9939b;

    /* renamed from: c */
    public boolean f9940c;

    /* renamed from: androidx.savedstate.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C2769d m13086a(InterfaceC2770e owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new C2769d(owner, null);
        }

        public a() {
        }
    }

    public /* synthetic */ C2769d(InterfaceC2770e interfaceC2770e, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2770e);
    }

    /* renamed from: a */
    public static final C2769d m13081a(InterfaceC2770e interfaceC2770e) {
        return f9937d.m13086a(interfaceC2770e);
    }

    /* renamed from: b */
    public final C2768c m13082b() {
        return this.f9939b;
    }

    /* renamed from: c */
    public final void m13083c() {
        Lifecycle lifecycleMo1133U1 = this.f9938a.mo1133U1();
        if (lifecycleMo1133U1.mo10258b() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycleMo1133U1.mo10257a(new Recreator(this.f9938a));
        this.f9939b.m13076e(lifecycleMo1133U1);
        this.f9940c = true;
    }

    /* renamed from: d */
    public final void m13084d(Bundle bundle) {
        if (!this.f9940c) {
            m13083c();
        }
        Lifecycle lifecycleMo1133U1 = this.f9938a.mo1133U1();
        if (!lifecycleMo1133U1.mo10258b().isAtLeast(Lifecycle.State.STARTED)) {
            this.f9939b.m13077f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycleMo1133U1.mo10258b()).toString());
    }

    /* renamed from: e */
    public final void m13085e(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.f9939b.m13078g(outBundle);
    }

    public C2769d(InterfaceC2770e interfaceC2770e) {
        this.f9938a = interfaceC2770e;
        this.f9939b = new C2768c();
    }
}
