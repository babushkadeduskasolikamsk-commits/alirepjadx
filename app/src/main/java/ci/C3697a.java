package ci;

import com.aliexpress.aer.core.feature.extractor.AndroidEnableExtractor;
import com.aliexpress.aer.core.feature.extractor.InterfaceC4873c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.a */
/* loaded from: classes.dex */
public final class C3697a {

    /* renamed from: a */
    public final C3698b f12623a;

    /* renamed from: b */
    public final InterfaceC4873c f12624b;

    public C3697a(C3698b firebaseFlag, InterfaceC4873c extractor) {
        Intrinsics.checkNotNullParameter(firebaseFlag, "firebaseFlag");
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        this.f12623a = firebaseFlag;
        this.f12624b = extractor;
    }

    /* renamed from: a */
    public final InterfaceC4873c m16005a() {
        return this.f12624b;
    }

    /* renamed from: b */
    public final C3698b m16006b() {
        return this.f12623a;
    }

    public /* synthetic */ C3697a(C3698b c3698b, InterfaceC4873c interfaceC4873c, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3698b, (i11 & 2) != 0 ? AndroidEnableExtractor.f17371a : interfaceC4873c);
    }
}
