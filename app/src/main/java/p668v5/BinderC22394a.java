package p668v5;

import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC3065a;
import anetwork.channel.aidl.InterfaceC3067c;
import anetwork.channel.aidl.InterfaceC3068d;
import anetwork.channel.statist.StatisticData;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p010a6.C0123d;
import p601s5.AbstractC21430c;
import p616t5.InterfaceC21758d;
import p616t5.InterfaceC21759e;
import p616t5.InterfaceC21761g;
import p616t5.InterfaceC21762h;

/* renamed from: v5.a */
/* loaded from: classes3.dex */
public class BinderC22394a extends InterfaceC3065a.a implements InterfaceC21759e, InterfaceC21758d, InterfaceC21761g {

    /* renamed from: a */
    public BinderC22399f f66529a;

    /* renamed from: g */
    public int f66530g;

    /* renamed from: h */
    public String f66531h;

    /* renamed from: i */
    public Map f66532i;

    /* renamed from: j */
    public StatisticData f66533j;

    /* renamed from: k */
    public CountDownLatch f66534k = new CountDownLatch(1);

    /* renamed from: l */
    public CountDownLatch f66535l = new CountDownLatch(1);

    /* renamed from: m */
    public InterfaceC3067c f66536m;

    /* renamed from: n */
    public C0123d f66537n;

    public BinderC22394a(int i11) {
        this.f66530g = i11;
        this.f66531h = AbstractC21430c.m68800b(i11);
    }

    /* renamed from: C2 */
    public final RemoteException m71380C2(String str) {
        return new RemoteException(str);
    }

    /* renamed from: D2 */
    public void m71381D2(InterfaceC3067c interfaceC3067c) {
        this.f66536m = interfaceC3067c;
    }

    /* renamed from: E2 */
    public final void m71382E2(CountDownLatch countDownLatch) throws RemoteException {
        try {
            if (countDownLatch.await(this.f66537n.m410g() + 1000, TimeUnit.MILLISECONDS)) {
                return;
            }
            InterfaceC3067c interfaceC3067c = this.f66536m;
            if (interfaceC3067c != null) {
                interfaceC3067c.cancel(true);
            }
            throw m71380C2("wait time out");
        } catch (InterruptedException unused) {
            throw m71380C2("thread interrupt");
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC3065a
    /* renamed from: M1 */
    public InterfaceC3068d mo14410M1() {
        m71382E2(this.f66535l);
        return this.f66529a;
    }

    @Override // anetwork.channel.aidl.InterfaceC3065a
    public void cancel() {
        InterfaceC3067c interfaceC3067c = this.f66536m;
        if (interfaceC3067c != null) {
            interfaceC3067c.cancel(true);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC3065a
    public int getStatusCode() {
        m71382E2(this.f66534k);
        return this.f66530g;
    }

    @Override // anetwork.channel.aidl.InterfaceC3065a
    /* renamed from: i */
    public StatisticData mo14411i() {
        return this.f66533j;
    }

    @Override // anetwork.channel.aidl.InterfaceC3065a
    /* renamed from: j */
    public String mo14412j() throws RemoteException {
        m71382E2(this.f66534k);
        return this.f66531h;
    }

    @Override // anetwork.channel.aidl.InterfaceC3065a
    /* renamed from: k */
    public Map mo14413k() throws RemoteException {
        m71382E2(this.f66534k);
        return this.f66532i;
    }

    @Override // p616t5.InterfaceC21758d
    public void onFinished(InterfaceC21762h interfaceC21762h, Object obj) {
        this.f66530g = interfaceC21762h.mo14374a();
        this.f66531h = interfaceC21762h.mo14377j() != null ? interfaceC21762h.mo14377j() : AbstractC21430c.m68800b(this.f66530g);
        this.f66533j = interfaceC21762h.mo14376i();
        BinderC22399f binderC22399f = this.f66529a;
        if (binderC22399f != null) {
            binderC22399f.m71393E2();
        }
        this.f66535l.countDown();
        this.f66534k.countDown();
    }

    @Override // p616t5.InterfaceC21761g
    public boolean onResponseCode(int i11, Map map, Object obj) {
        this.f66530g = i11;
        this.f66531h = AbstractC21430c.m68800b(i11);
        this.f66532i = map;
        this.f66534k.countDown();
        return false;
    }

    @Override // p616t5.InterfaceC21759e
    /* renamed from: u */
    public void mo69599u(InterfaceC3068d interfaceC3068d, Object obj) {
        this.f66529a = (BinderC22399f) interfaceC3068d;
        this.f66535l.countDown();
    }

    public BinderC22394a(C0123d c0123d) {
        this.f66537n = c0123d;
    }
}
