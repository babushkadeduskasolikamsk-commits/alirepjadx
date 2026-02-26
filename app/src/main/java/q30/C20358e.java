package q30;

import android.os.Bundle;
import e10.C14118a;
import p315j$.util.Objects;

/* renamed from: q30.e */
/* loaded from: classes.dex */
public final class C20358e implements C14118a.a {

    /* renamed from: a */
    public final /* synthetic */ C20359f f59954a;

    public C20358e(C20359f c20359f) {
        Objects.requireNonNull(c20359f);
        this.f59954a = c20359f;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10626q8
    /* renamed from: a */
    public final void mo37464a(String str, String str2, Bundle bundle, long j11) {
        if (str == null || !AbstractC20355b.m65170c(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j11);
        bundle2.putBundle("params", bundle);
        this.f59954a.m65174a().mo64340a(3, bundle2);
    }
}
