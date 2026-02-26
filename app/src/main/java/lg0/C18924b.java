package lg0;

import android.content.Context;
import jg0.InterfaceC17506e;
import jg0.InterfaceC17507f;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: lg0.b */
/* loaded from: classes3.dex */
public final class C18924b implements InterfaceC17506e {
    @Override // jg0.InterfaceC17506e
    /* renamed from: a */
    public final void mo57212a(Context context, byte[] bArr, String apiKey, InterfaceC17507f jwsServiceCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(jwsServiceCallback, "jwsServiceCallback");
        jwsServiceCallback.onFailure(new UnsupportedOperationException("Not implemented."));
    }
}
