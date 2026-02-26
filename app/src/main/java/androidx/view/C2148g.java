package androidx.view;

import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2148g implements InterfaceC2143d0, FunctionAdapter {

    /* renamed from: a */
    public final /* synthetic */ Function1 f7809a;

    public C2148g(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f7809a = function;
    }

    @Override // androidx.view.InterfaceC2143d0
    /* renamed from: a */
    public final /* synthetic */ void mo3238a(Object obj) {
        this.f7809a.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC2143d0) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.f7809a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
