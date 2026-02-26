package kw;

import com.fusion.InterfaceC8554b;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kw.i */
/* loaded from: classes.dex */
public final class C18799i {

    /* renamed from: a */
    public Object f54430a;

    /* renamed from: b */
    public final C18792b f54431b = new C18792b();

    public C18799i(Object obj) {
        this.f54430a = obj;
    }

    /* renamed from: a */
    public final Object m60489a(InterfaceC8554b context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f54431b.m60467b(context.mo32414e());
        return this.f54430a;
    }

    /* renamed from: b */
    public final void m60490b(Object obj) {
        this.f54430a = obj;
        this.f54431b.m60469d();
    }

    /* renamed from: c */
    public final void m60491c(Object obj) {
        if (Intrinsics.areEqual(this.f54430a, obj)) {
            return;
        }
        this.f54430a = obj;
        this.f54431b.m60469d();
    }
}
