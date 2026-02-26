package a00;

import android.content.Context;
import com.google.android.gms.common.zzp;
import q00.BinderC20341b;

/* renamed from: a00.e0 */
/* loaded from: classes5.dex */
public final class C0016e0 {

    /* renamed from: a */
    public final String f22a;

    /* renamed from: b */
    public final boolean f23b;

    /* renamed from: c */
    public final boolean f24c;

    public /* synthetic */ C0016e0(String str, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, byte[] bArr) {
        this.f22a = str;
        this.f23b = z11;
        this.f24c = z14;
    }

    /* renamed from: a */
    public final boolean m38a() {
        return this.f24c;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.IBinder, q00.a] */
    /* renamed from: b */
    public final zzp m39b(Context context) {
        return new zzp(this.f22a, this.f23b, false, BinderC20341b.m65073D2(context), false, true, false);
    }
}
