package androidx.room.support;

import java.io.File;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3595e;

/* renamed from: androidx.room.support.n */
/* loaded from: classes3.dex */
public final class C2728n implements InterfaceC3595e.c {

    /* renamed from: a */
    public final String f9878a;

    /* renamed from: b */
    public final File f9879b;

    /* renamed from: c */
    public final Callable f9880c;

    /* renamed from: d */
    public final InterfaceC3595e.c f9881d;

    public C2728n(String str, File file, Callable callable, InterfaceC3595e.c delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f9878a = str;
        this.f9879b = file;
        this.f9880c = callable;
        this.f9881d = delegate;
    }

    @Override // p050c4.InterfaceC3595e.c
    /* renamed from: a */
    public InterfaceC3595e mo12983a(InterfaceC3595e.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C2727m(configuration.f12359a, this.f9878a, this.f9879b, this.f9880c, configuration.f12361c.f12357a, this.f9881d.mo12983a(configuration));
    }
}
