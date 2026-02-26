package p420n1;

import androidx.core.util.InterfaceC1607b;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n1.t */
/* loaded from: classes3.dex */
public class C19328t implements InterfaceC1607b {

    /* renamed from: a */
    public InterfaceC1607b f56621a;

    /* renamed from: a */
    public void m62029a(InterfaceC1607b interfaceC1607b) {
        this.f56621a = interfaceC1607b;
    }

    @Override // androidx.core.util.InterfaceC1607b
    public void accept(Object obj) {
        Intrinsics.checkNotNull(this.f56621a, "Listener is not set.");
        this.f56621a.accept(obj);
    }
}
