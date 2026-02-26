package p668v5;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.InterfaceC3065a;
import anetwork.channel.aidl.InterfaceC3066b;
import anetwork.channel.aidl.InterfaceC3070f;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableRequest;
import java.util.concurrent.Future;
import p009a5.AbstractC0115a;
import p034b6.BinderC3303b;
import p240g5.AbstractC14749a;
import p616t5.InterfaceC21757c;
import p616t5.InterfaceC21764j;
import p616t5.InterfaceC21766l;
import p616t5.InterfaceC21767m;
import p733x5.AbstractC22916b;
import p805z5.BinderC23335b;

/* renamed from: v5.c */
/* loaded from: classes.dex */
public abstract class AbstractC22396c implements InterfaceC21757c {

    /* renamed from: d */
    public static String f66540d = "anet.NetworkProxy";

    /* renamed from: a */
    public volatile InterfaceC3070f f66541a = null;

    /* renamed from: b */
    public int f66542b;

    /* renamed from: c */
    public Context f66543c;

    public AbstractC22396c(Context context, int i11) {
        this.f66543c = context;
        this.f66542b = i11;
    }

    @Override // p616t5.InterfaceC21757c
    /* renamed from: a */
    public Future mo69597a(InterfaceC21766l interfaceC21766l, Object obj, Handler handler, InterfaceC21764j interfaceC21764j) {
        ALog.m14360f(f66540d, "networkProxy asyncSend", interfaceC21766l.mo440t(), new Object[0]);
        m71387e(interfaceC21766l);
        m71386d(Looper.myLooper() != Looper.getMainLooper());
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC21766l);
        BinderC22400g binderC22400g = (interfaceC21764j == null && handler == null) ? null : new BinderC22400g(interfaceC21764j, handler, obj);
        if (parcelableRequest.f11202d == null) {
            if (binderC22400g != null) {
                try {
                    binderC22400g.mo14422F(new DefaultFinishEvent(-102));
                } catch (RemoteException unused) {
                }
            }
            return new FutureC22395b(new NetworkResponse(-102));
        }
        try {
            return new FutureC22395b(this.f66541a.mo14429U(parcelableRequest, binderC22400g));
        } catch (Throwable th2) {
            if (binderC22400g != null) {
                try {
                    binderC22400g.mo14422F(new DefaultFinishEvent(-102));
                } catch (RemoteException unused2) {
                }
            }
            m71388f(th2, "[asyncSend]call asyncSend exception");
            return new FutureC22395b(new NetworkResponse(-103));
        }
    }

    @Override // p616t5.InterfaceC21757c
    /* renamed from: b */
    public InterfaceC21767m mo69598b(InterfaceC21766l interfaceC21766l, Object obj) {
        ALog.m14360f(f66540d, "networkProxy syncSend", interfaceC21766l.mo440t(), new Object[0]);
        m71387e(interfaceC21766l);
        m71386d(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC21766l);
        if (parcelableRequest.f11202d == null) {
            return new NetworkResponse(-102);
        }
        try {
            return this.f66541a.mo14427A1(parcelableRequest);
        } catch (Throwable th2) {
            m71388f(th2, "[syncSend]call syncSend method failed.");
            return new NetworkResponse(-103);
        }
    }

    /* renamed from: c */
    public InterfaceC3065a m71385c(InterfaceC21766l interfaceC21766l, Object obj) {
        ALog.m14360f(f66540d, "networkProxy getConnection", interfaceC21766l.mo440t(), new Object[0]);
        m71387e(interfaceC21766l);
        m71386d(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC21766l);
        if (parcelableRequest.f11202d == null) {
            return new BinderC22394a(-102);
        }
        try {
            return this.f66541a.mo14428G0(parcelableRequest);
        } catch (Throwable th2) {
            m71388f(th2, "[getConnection]call getConnection method failed.");
            return new BinderC22394a(-103);
        }
    }

    /* renamed from: d */
    public final void m71386d(boolean z11) {
        if (this.f66541a != null) {
            return;
        }
        if (AbstractC22916b.m72613l()) {
            boolean zM14186j = AbstractC3018e.m14186j();
            if (AbstractC22916b.m72608g() && zM14186j) {
                AbstractC22401h.m71399c(this.f66543c, false);
                if (AbstractC22401h.f66566c && this.f66541a == null) {
                    this.f66541a = this.f66542b == 1 ? new BinderC23335b(this.f66543c) : new BinderC3303b(this.f66543c);
                    ALog.m14360f(f66540d, "[initDelegateInstance] getNetworkInstance when binding service", null, new Object[0]);
                    return;
                } else {
                    m71389g(this.f66542b);
                    if (this.f66541a != null) {
                        return;
                    }
                }
            } else {
                AbstractC22401h.m71399c(this.f66543c, z11);
                m71389g(this.f66542b);
                if (this.f66541a != null) {
                    return;
                }
            }
        }
        synchronized (this) {
            try {
                if (this.f66541a == null) {
                    if (ALog.m14361g(2)) {
                        ALog.m14360f(f66540d, "[getLocalNetworkInstance]", null, new Object[0]);
                    }
                    this.f66541a = new BinderC3303b(this.f66543c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public final void m71387e(InterfaceC21766l interfaceC21766l) {
        if (interfaceC21766l == null) {
            return;
        }
        interfaceC21766l.mo426f("f-netReqStart", String.valueOf(System.currentTimeMillis()));
        String strMo441u = interfaceC21766l.mo441u("f-traceId");
        if (TextUtils.isEmpty(strMo441u)) {
            strMo441u = AbstractC14749a.m51904a().mo51908c();
        }
        interfaceC21766l.mo426f("f-traceId", strMo441u);
    }

    /* renamed from: f */
    public final void m71388f(Throwable th2, String str) {
        ALog.m14358d(f66540d, null, str, th2, new Object[0]);
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-103, null, "rt");
        exceptionStatistic.exceptionStack = th2.toString();
        AbstractC0115a.m388b().mo392c(exceptionStatistic);
    }

    /* renamed from: g */
    public final synchronized void m71389g(int i11) {
        try {
            if (this.f66541a != null) {
                return;
            }
            if (ALog.m14361g(2)) {
                ALog.m14360f(f66540d, "[tryGetRemoteNetworkInstance] type=" + i11, null, new Object[0]);
            }
            InterfaceC3066b interfaceC3066bM71398b = AbstractC22401h.m71398b();
            if (interfaceC3066bM71398b != null) {
                try {
                    this.f66541a = interfaceC3066bM71398b.get(i11);
                } catch (Throwable th2) {
                    m71388f(th2, "[tryGetRemoteNetworkInstance]get RemoteNetwork Delegate failed.");
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
