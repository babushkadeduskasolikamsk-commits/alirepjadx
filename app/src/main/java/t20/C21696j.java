package t20;

import com.google.android.play.core.splitinstall.internal.InterfaceC11201r0;
import java.io.File;
import u20.C21976c;

/* renamed from: t20.j */
/* loaded from: classes5.dex */
public final class C21696j implements InterfaceC11201r0 {

    /* renamed from: a */
    public final InterfaceC11201r0 f64088a;

    public C21696j(InterfaceC11201r0 interfaceC11201r0) {
        this.f64088a = interfaceC11201r0;
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11201r0, com.google.android.play.core.splitinstall.internal.InterfaceC11193n0
    public final /* bridge */ /* synthetic */ Object zza() {
        File file = (File) this.f64088a.zza();
        if (file == null) {
            return null;
        }
        return C21976c.m70154a(file);
    }
}
