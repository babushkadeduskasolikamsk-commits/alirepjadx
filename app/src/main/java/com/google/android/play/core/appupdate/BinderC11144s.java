package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.play.core.install.InstallException;
import i10.C15270j;
import n20.C19358p;

/* renamed from: com.google.android.play.core.appupdate.s */
/* loaded from: classes5.dex */
public final class BinderC11144s extends AbstractBinderC11143r {

    /* renamed from: i */
    public final String f34807i;

    /* renamed from: j */
    public final /* synthetic */ C11145t f34808j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC11144s(C11145t c11145t, C15270j c15270j, String str) {
        super(c11145t, new C19358p("OnRequestInstallCallback"), c15270j);
        this.f34808j = c11145t;
        this.f34807i = str;
    }

    @Override // com.google.android.play.core.appupdate.AbstractBinderC11143r, n20.InterfaceC19355m
    /* renamed from: I1 */
    public final void mo40407I1(Bundle bundle) {
        super.mo40407I1(bundle);
        if (bundle.getInt("error.code", -2) != 0) {
            this.f34805g.m53170d(new InstallException(bundle.getInt("error.code", -2)));
        } else {
            this.f34805g.m53171e(C11145t.m40411d(this.f34808j, bundle, this.f34807i));
        }
    }
}
