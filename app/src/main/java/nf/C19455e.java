package nf;

import com.aliexpress.aer.core.feature.extractor.InterfaceC4874d;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: nf.e */
/* loaded from: classes.dex */
public final class C19455e {

    /* renamed from: a */
    public final InterfaceC19457g f57068a;

    /* renamed from: b */
    public final InterfaceC4874d f57069b;

    public C19455e(InterfaceC19457g source, InterfaceC4874d extractor) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        this.f57068a = source;
        this.f57069b = extractor;
    }

    /* renamed from: a */
    public final InterfaceC19457g m62392a() {
        return this.f57068a;
    }

    /* renamed from: b */
    public final Object m62393b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.f57068a.mo62388a().getString(key, null);
        if (string != null) {
            return this.f57069b.get(string);
        }
        return null;
    }
}
