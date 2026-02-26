package p188ei;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ei.f */
/* loaded from: classes.dex */
public final class C14263f extends AbstractC14260c {

    /* renamed from: a */
    public final String f42096a;

    /* renamed from: b */
    public final Function1 f42097b;

    /* renamed from: c */
    public final String f42098c;

    public C14263f(String key, Function1 extractor) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        this.f42096a = key;
        this.f42097b = extractor;
        this.f42098c = key;
    }

    @Override // p188ei.InterfaceC14259b
    /* renamed from: a */
    public boolean mo21493a() {
        return ((Boolean) this.f42097b.invoke(this.f42096a)).booleanValue();
    }

    @Override // p188ei.InterfaceC14259b
    public String getName() {
        return this.f42098c;
    }
}
