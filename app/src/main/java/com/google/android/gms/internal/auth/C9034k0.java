package com.google.android.gms.internal.auth;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;

/* renamed from: com.google.android.gms.internal.auth.k0 */
/* loaded from: classes5.dex */
public final class C9034k0 extends AbstractC9060p0 {

    /* renamed from: l */
    public final /* synthetic */ C8978a4 f28651l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9034k0(C9040l0 c9040l0, String str, Object obj, boolean z11, C8978a4 c8978a4, byte[] bArr) {
        super(c9040l0, "getTokenRefactor__blocked_packages", obj, true, null);
        this.f28651l = c8978a4;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9060p0
    /* renamed from: a */
    public final Object mo34432a(Object obj) {
        try {
            return C9103x3.m34602m(Base64.decode((String) obj, 3));
        } catch (IOException | IllegalArgumentException unused) {
            Log.e("PhenotypeFlag", "Invalid byte[] value for " + super.m34478c() + ": " + ((String) obj));
            return null;
        }
    }
}
