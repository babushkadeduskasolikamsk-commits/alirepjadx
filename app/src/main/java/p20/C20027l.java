package p20;

import android.content.Context;

/* renamed from: p20.l */
/* loaded from: classes5.dex */
public final class C20027l implements InterfaceC20030o {

    /* renamed from: a */
    public Context f58751a;

    public /* synthetic */ C20027l(AbstractC20026k abstractC20026k) {
    }

    /* renamed from: a */
    public final C20027l m64314a(Context context) {
        context.getClass();
        this.f58751a = context;
        return this;
    }

    @Override // p20.InterfaceC20030o
    /* renamed from: b */
    public final C20029n mo64315b() {
        Context context = this.f58751a;
        if (context != null) {
            return new C20029n(context, null);
        }
        throw new IllegalStateException(String.valueOf(Context.class.getCanonicalName()).concat(" must be set"));
    }
}
