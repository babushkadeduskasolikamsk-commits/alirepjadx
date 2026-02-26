package androidx.datastore.preferences.core;

import androidx.datastore.core.InterfaceC1757f;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes.dex */
public final class PreferenceDataStore implements InterfaceC1757f {

    /* renamed from: a */
    public final InterfaceC1757f f6623a;

    public PreferenceDataStore(InterfaceC1757f delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f6623a = delegate;
    }

    @Override // androidx.datastore.core.InterfaceC1757f
    /* renamed from: a */
    public Object mo7935a(Function2 function2, Continuation continuation) {
        return this.f6623a.mo7935a(new PreferenceDataStore$updateData$2(function2, null), continuation);
    }

    @Override // androidx.datastore.core.InterfaceC1757f
    public InterfaceC18294d getData() {
        return this.f6623a.getData();
    }
}
