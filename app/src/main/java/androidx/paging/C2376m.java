package androidx.paging;

import androidx.paging.DataSource;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.m */
/* loaded from: classes3.dex */
public final class C2376m implements DataSource.InterfaceC2283d, FunctionAdapter {

    /* renamed from: a */
    public final /* synthetic */ Function0 f8528a;

    public C2376m(Function0 function0) {
        this.f8528a = function0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof DataSource.InterfaceC2283d) && (obj instanceof FunctionAdapter) && Intrinsics.areEqual(this.f8528a, ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public Function getFunctionDelegate() {
        return this.f8528a;
    }

    public int hashCode() {
        return this.f8528a.hashCode();
    }
}
