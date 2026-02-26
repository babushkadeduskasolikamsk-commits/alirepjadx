package t20;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import o20.InterfaceC19559a;

/* renamed from: t20.r0 */
/* loaded from: classes5.dex */
public final class C21713r0 implements InterfaceC19559a {

    /* renamed from: a */
    public final /* synthetic */ Activity f64116a;

    public C21713r0(C21688f c21688f, Activity activity) {
        this.f64116a = activity;
    }

    @Override // o20.InterfaceC19559a
    /* renamed from: a */
    public final void mo22357a(IntentSender intentSender, int i11, Intent intent, int i12, int i13, int i14, Bundle bundle) throws IntentSender.SendIntentException {
        this.f64116a.startIntentSenderForResult(intentSender, i11, intent, i12, i13, i14);
    }
}
