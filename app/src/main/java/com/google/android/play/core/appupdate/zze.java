package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.ResultReceiver;
import i10.C15270j;

/* loaded from: classes5.dex */
final class zze extends ResultReceiver {

    /* renamed from: a */
    public final /* synthetic */ C15270j f34824a;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i11, Bundle bundle) {
        if (i11 == 1) {
            this.f34824a.m53171e(-1);
        } else if (i11 != 2) {
            this.f34824a.m53171e(1);
        } else {
            this.f34824a.m53171e(0);
        }
    }
}
