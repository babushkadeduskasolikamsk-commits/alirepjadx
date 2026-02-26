package q30;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.AbstractC10562m8;
import com.google.common.collect.ImmutableSet;
import e10.C14118a;
import p315j$.util.Objects;

/* renamed from: q30.c */
/* loaded from: classes5.dex */
public final class C20356c implements C14118a.a {

    /* renamed from: a */
    public final /* synthetic */ C20357d f59949a;

    public C20356c(C20357d c20357d) {
        Objects.requireNonNull(c20357d);
        this.f59949a = c20357d;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10626q8
    /* renamed from: a */
    public final void mo37464a(String str, String str2, Bundle bundle, long j11) {
        C20357d c20357d = this.f59949a;
        if (c20357d.f59950a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            ImmutableSet immutableSet = AbstractC20355b.f59943a;
            String strM37250a = AbstractC10562m8.m37250a(str2);
            if (strM37250a != null) {
                str2 = strM37250a;
            }
            bundle2.putString("events", str2);
            c20357d.m65173a().mo64340a(2, bundle2);
        }
    }
}
