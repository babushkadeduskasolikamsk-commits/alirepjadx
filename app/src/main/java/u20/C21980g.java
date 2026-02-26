package u20;

import com.google.android.play.core.splitinstall.internal.C11195o0;
import com.google.android.play.core.splitinstall.internal.InterfaceC11201r0;
import java.io.File;
import t20.C21694i;
import t20.C21701l0;

/* renamed from: u20.g */
/* loaded from: classes5.dex */
public final class C21980g implements InterfaceC11201r0 {

    /* renamed from: a */
    public final InterfaceC11201r0 f65414a;

    /* renamed from: b */
    public final InterfaceC11201r0 f65415b;

    /* renamed from: c */
    public final InterfaceC11201r0 f65416c;

    /* renamed from: d */
    public final InterfaceC11201r0 f65417d;

    public C21980g(InterfaceC11201r0 interfaceC11201r0, InterfaceC11201r0 interfaceC11201r02, InterfaceC11201r0 interfaceC11201r03, InterfaceC11201r0 interfaceC11201r04) {
        this.f65414a = interfaceC11201r0;
        this.f65415b = interfaceC11201r02;
        this.f65416c = interfaceC11201r03;
        this.f65417d = interfaceC11201r04;
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11201r0, com.google.android.play.core.splitinstall.internal.InterfaceC11193n0
    public final /* bridge */ /* synthetic */ Object zza() {
        return new C21974a(((C21694i) this.f65414a).m69496a(), (File) this.f65415b.zza(), (C21701l0) this.f65416c.zza(), C11195o0.m40491a(this.f65417d));
    }
}
