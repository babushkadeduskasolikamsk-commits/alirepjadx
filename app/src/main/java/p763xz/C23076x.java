package p763xz;

import android.os.Bundle;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.AbstractC8910d;
import p506q3.AbstractC20352a;
import p542r3.AbstractC20649c;

/* renamed from: xz.x */
/* loaded from: classes5.dex */
public final class C23076x implements AbstractC20352a.a {

    /* renamed from: a */
    public final /* synthetic */ SignInHubActivity f68449a;

    public /* synthetic */ C23076x(SignInHubActivity signInHubActivity, AbstractC23075w abstractC23075w) {
        this.f68449a = signInHubActivity;
    }

    @Override // p506q3.AbstractC20352a.a
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo62485a(AbstractC20649c abstractC20649c, Object obj) {
        SignInHubActivity signInHubActivity = this.f68449a;
        signInHubActivity.setResult(signInHubActivity.f28096D, signInHubActivity.f28097E);
        this.f68449a.finish();
    }

    @Override // p506q3.AbstractC20352a.a
    /* renamed from: b */
    public final AbstractC20649c mo62486b(int i11, Bundle bundle) {
        return new C23058f(this.f68449a, AbstractC8910d.m34060h());
    }

    @Override // p506q3.AbstractC20352a.a
    /* renamed from: c */
    public final void mo62487c(AbstractC20649c abstractC20649c) {
    }
}
