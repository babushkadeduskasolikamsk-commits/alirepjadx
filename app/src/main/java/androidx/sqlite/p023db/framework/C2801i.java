package androidx.sqlite.p023db.framework;

import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3595e;

/* renamed from: androidx.sqlite.db.framework.i */
/* loaded from: classes.dex */
public final class C2801i implements InterfaceC3595e.c {
    @Override // p050c4.InterfaceC3595e.c
    /* renamed from: a */
    public InterfaceC3595e mo12983a(InterfaceC3595e.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new FrameworkSQLiteOpenHelper(configuration.f12359a, configuration.f12360b, configuration.f12361c, configuration.f12362d, configuration.f12363e);
    }
}
