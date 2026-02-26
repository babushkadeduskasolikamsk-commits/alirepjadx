package androidx.navigation;

import android.content.Context;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2178v;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.navigation.k */
/* loaded from: classes3.dex */
public class C2256k extends NavController {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2256k(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.navigation.NavController
    /* renamed from: h0 */
    public final void mo10610h0(InterfaceC2178v owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.mo10610h0(owner);
    }

    @Override // androidx.navigation.NavController
    /* renamed from: i0 */
    public final void mo10611i0(C2177u0 viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        super.mo10611i0(viewModelStore);
    }
}
