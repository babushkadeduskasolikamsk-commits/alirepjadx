package p394ll;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import ia0.InterfaceC15348a;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p252h.AbstractC14982b;
import p483p3.AbstractC20042a;

/* renamed from: ll.i */
/* loaded from: classes4.dex */
public final class C18951i implements C2169q0.b {

    /* renamed from: a */
    public final Map f55286a;

    public C18951i(Map viewModelsMap) {
        Intrinsics.checkNotNullParameter(viewModelsMap, "viewModelsMap");
        this.f55286a = viewModelsMap;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        InterfaceC15348a interfaceC15348a = (InterfaceC15348a) this.f55286a.get(modelClass);
        AbstractC2165o0 abstractC2165o0 = interfaceC15348a != null ? (AbstractC2165o0) interfaceC15348a.get() : null;
        AbstractC2165o0 abstractC2165o02 = AbstractC14982b.m52392a(abstractC2165o0) ? abstractC2165o0 : null;
        return abstractC2165o02 == null ? AbstractC2171r0.m10416a(this, modelClass) : abstractC2165o02;
    }
}
