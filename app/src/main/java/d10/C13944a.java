package d10;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.C10433e7;
import com.google.android.gms.measurement.internal.C10580na;
import d00.AbstractC13910m;
import java.util.List;
import java.util.Map;

/* renamed from: d10.a */
/* loaded from: classes5.dex */
public final class C13944a extends AbstractC13946c {

    /* renamed from: a */
    public final C10433e7 f41377a;

    /* renamed from: b */
    public final C10580na f41378b;

    public C13944a(C10433e7 c10433e7) {
        super(null);
        AbstractC13910m.m49335l(c10433e7);
        this.f41377a = c10433e7;
        this.f41378b = c10433e7.m36873B();
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: a */
    public final String mo37329a() {
        return this.f41378b.m37284Q();
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: b */
    public final String mo37330b() {
        return this.f41378b.m37285R();
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: c */
    public final void mo37331c(String str, String str2, Bundle bundle) {
        this.f41378b.m37310p(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: d */
    public final void mo37332d(Bundle bundle) {
        this.f41378b.m37280M(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: e */
    public final void mo37333e(String str) {
        C10433e7 c10433e7 = this.f41377a;
        c10433e7.m36884M().m37681j(str, c10433e7.mo36891e().elapsedRealtime());
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: f */
    public final void mo37334f(String str) {
        C10433e7 c10433e7 = this.f41377a;
        c10433e7.m36884M().m37680i(str, c10433e7.mo36891e().elapsedRealtime());
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: g */
    public final int mo37335g(String str) {
        this.f41378b.m37279L(str);
        return 25;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: h */
    public final long mo37336h() {
        return this.f41377a.m36874C().m37440p0();
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: i */
    public final String mo37337i() {
        return this.f41378b.m37271D();
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: j */
    public final String mo37338j() {
        return this.f41378b.m37271D();
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: k */
    public final Map mo37339k(String str, String str2, boolean z11) {
        return this.f41378b.m37270C(str, str2, z11);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: l */
    public final void mo37340l(String str, String str2, Bundle bundle) {
        this.f41377a.m36873B().m37282O(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10596oa
    /* renamed from: m */
    public final List mo37341m(String str, String str2) {
        return this.f41378b.m37283P(str, str2);
    }
}
