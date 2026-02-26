package t20;

import android.app.Activity;
import com.google.android.play.core.splitinstall.internal.InterfaceC11193n0;
import java.util.Set;

/* renamed from: t20.f0 */
/* loaded from: classes5.dex */
public final class C21689f0 implements InterfaceC21678a {

    /* renamed from: a */
    public final InterfaceC11193n0 f64076a;

    /* renamed from: b */
    public final InterfaceC11193n0 f64077b;

    /* renamed from: c */
    public final InterfaceC11193n0 f64078c;

    public C21689f0(InterfaceC11193n0 interfaceC11193n0, InterfaceC11193n0 interfaceC11193n02, InterfaceC11193n0 interfaceC11193n03) {
        this.f64076a = interfaceC11193n0;
        this.f64077b = interfaceC11193n02;
        this.f64078c = interfaceC11193n03;
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: a */
    public final void mo69472a(InterfaceC21684d interfaceC21684d) {
        m69493e().mo69472a(interfaceC21684d);
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: b */
    public final Set mo69473b() {
        return m69493e().mo69473b();
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: c */
    public final boolean mo69474c(AbstractC21682c abstractC21682c, Activity activity, int i11) {
        return m69493e().mo69474c(abstractC21682c, activity, i11);
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: d */
    public final Set mo69475d() {
        return m69493e().mo69475d();
    }

    /* renamed from: e */
    public final InterfaceC21678a m69493e() {
        return this.f64078c.zza() != null ? (InterfaceC21678a) this.f64077b.zza() : (InterfaceC21678a) this.f64076a.zza();
    }
}
