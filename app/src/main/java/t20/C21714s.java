package t20;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.InterfaceC11201r0;

/* renamed from: t20.s */
/* loaded from: classes5.dex */
public final class C21714s implements InterfaceC11201r0 {

    /* renamed from: a */
    public final InterfaceC11201r0 f64117a;

    public C21714s(InterfaceC11201r0 interfaceC11201r0) {
        this.f64117a = interfaceC11201r0;
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11201r0, com.google.android.play.core.splitinstall.internal.InterfaceC11193n0
    public final /* bridge */ /* synthetic */ Object zza() {
        Context contextM69496a = ((C21694i) this.f64117a).m69496a();
        return new C21712r(contextM69496a, contextM69496a.getPackageName());
    }
}
