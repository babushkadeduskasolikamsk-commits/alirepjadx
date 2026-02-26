package com.adjust.sdk.sig;

import android.content.Context;
import android.util.Log;

/* loaded from: classes.dex */
class NativeLibHelper implements InterfaceC3958a {
    static {
        try {
            System.loadLibrary("signer");
        } catch (UnsatisfiedLinkError e11) {
            Log.e("NativeLibHelper", "Signer Library could not be loaded: " + e11.getMessage());
        }
    }

    private native void nOnResume();

    private native byte[] nSign(Context context, Object obj, byte[] bArr, int i11);

    /* renamed from: a */
    public final void m16578a() {
        nOnResume();
    }

    /* renamed from: a */
    public final byte[] m16579a(Context context, Object obj, byte[] bArr, int i11) {
        return nSign(context, obj, bArr, i11);
    }
}
