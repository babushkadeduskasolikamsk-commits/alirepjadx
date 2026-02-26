package p206f3;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.InterfaceC1754c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: f3.b */
/* loaded from: classes.dex */
public final class C14408b implements InterfaceC1754c {

    /* renamed from: a */
    public final Function1 f42645a;

    public C14408b(Function1 produceNewData) {
        Intrinsics.checkNotNullParameter(produceNewData, "produceNewData");
        this.f42645a = produceNewData;
    }

    @Override // androidx.datastore.core.InterfaceC1754c
    /* renamed from: a */
    public Object mo7996a(CorruptionException corruptionException, Continuation continuation) {
        return this.f42645a.invoke(corruptionException);
    }
}
