package p668v5;

import android.os.Handler;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.InterfaceC3068d;
import anetwork.channel.aidl.InterfaceC3069e;
import anetwork.channel.aidl.ParcelableHeader;
import p616t5.InterfaceC21758d;
import p616t5.InterfaceC21759e;
import p616t5.InterfaceC21760f;
import p616t5.InterfaceC21761g;
import p616t5.InterfaceC21764j;

/* renamed from: v5.g */
/* loaded from: classes3.dex */
public class BinderC22400g extends InterfaceC3069e.a {

    /* renamed from: a */
    public InterfaceC21764j f66557a;

    /* renamed from: g */
    public Handler f66558g;

    /* renamed from: h */
    public Object f66559h;

    /* renamed from: i */
    public byte f66560i;

    /* renamed from: v5.g$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ byte f66561a;

        /* renamed from: b */
        public final /* synthetic */ Object f66562b;

        public a(byte b11, Object obj) {
            this.f66561a = b11;
            this.f66562b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            BinderC22400g.this.m71396D2(this.f66561a, this.f66562b);
        }
    }

    public BinderC22400g(InterfaceC21764j interfaceC21764j, Handler handler, Object obj) {
        this.f66560i = (byte) 0;
        this.f66557a = interfaceC21764j;
        if (interfaceC21764j != null) {
            if (InterfaceC21758d.class.isAssignableFrom(interfaceC21764j.getClass())) {
                this.f66560i = (byte) (this.f66560i | 1);
            }
            if (InterfaceC21760f.class.isAssignableFrom(interfaceC21764j.getClass())) {
                this.f66560i = (byte) (this.f66560i | 2);
            }
            if (InterfaceC21761g.class.isAssignableFrom(interfaceC21764j.getClass())) {
                this.f66560i = (byte) (this.f66560i | 4);
            }
            if (InterfaceC21759e.class.isAssignableFrom(interfaceC21764j.getClass())) {
                this.f66560i = (byte) (this.f66560i | 8);
            }
        }
        this.f66558g = handler;
        this.f66559h = obj;
    }

    @Override // anetwork.channel.aidl.InterfaceC3069e
    /* renamed from: B */
    public void mo14421B(InterfaceC3068d interfaceC3068d) {
        if ((this.f66560i & 8) != 0) {
            m71395C2((byte) 8, interfaceC3068d);
        }
    }

    /* renamed from: C2 */
    public final void m71395C2(byte b11, Object obj) {
        Handler handler = this.f66558g;
        if (handler == null) {
            m71396D2(b11, obj);
        } else {
            handler.post(new a(b11, obj));
        }
    }

    /* renamed from: D2 */
    public final void m71396D2(byte b11, Object obj) {
        try {
            if (b11 == 4) {
                ParcelableHeader parcelableHeader = (ParcelableHeader) obj;
                ((InterfaceC21761g) this.f66557a).onResponseCode(parcelableHeader.m14403b(), parcelableHeader.m14402a(), this.f66559h);
                if (ALog.m14361g(1)) {
                    ALog.m14357c("anet.ParcelableNetworkListenerWrapper", "[onResponseCode]" + parcelableHeader, null, new Object[0]);
                    return;
                }
                return;
            }
            if (b11 == 2) {
                DefaultProgressEvent defaultProgressEvent = (DefaultProgressEvent) obj;
                if (defaultProgressEvent != null) {
                    defaultProgressEvent.m14383d(this.f66559h);
                }
                ((InterfaceC21760f) this.f66557a).onDataReceived(defaultProgressEvent, this.f66559h);
                if (ALog.m14361g(1)) {
                    ALog.m14357c("anet.ParcelableNetworkListenerWrapper", "[onDataReceived]" + defaultProgressEvent, null, new Object[0]);
                    return;
                }
                return;
            }
            if (b11 != 1) {
                if (b11 == 8) {
                    ((InterfaceC21759e) this.f66557a).mo69599u((InterfaceC3068d) obj, this.f66559h);
                    if (ALog.m14361g(1)) {
                        ALog.m14357c("anet.ParcelableNetworkListenerWrapper", "[onInputStreamReceived]", null, new Object[0]);
                        return;
                    }
                    return;
                }
                return;
            }
            DefaultFinishEvent defaultFinishEvent = (DefaultFinishEvent) obj;
            if (defaultFinishEvent != null) {
                defaultFinishEvent.m14375c(this.f66559h);
            }
            ((InterfaceC21758d) this.f66557a).onFinished(defaultFinishEvent, this.f66559h);
            if (ALog.m14361g(1)) {
                ALog.m14357c("anet.ParcelableNetworkListenerWrapper", "[onFinished]" + defaultFinishEvent, null, new Object[0]);
            }
        } catch (Exception unused) {
            ALog.m14359e("anet.ParcelableNetworkListenerWrapper", "dispatchCallback error", null, new Object[0]);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC3069e
    /* renamed from: F */
    public void mo14422F(DefaultFinishEvent defaultFinishEvent) {
        if ((this.f66560i & 1) != 0) {
            m71395C2((byte) 1, defaultFinishEvent);
        }
        this.f66557a = null;
        this.f66559h = null;
        this.f66558g = null;
    }

    @Override // anetwork.channel.aidl.InterfaceC3069e
    /* renamed from: X */
    public byte mo14423X() {
        return this.f66560i;
    }

    @Override // anetwork.channel.aidl.InterfaceC3069e
    /* renamed from: X0 */
    public void mo14424X0(DefaultProgressEvent defaultProgressEvent) {
        if ((this.f66560i & 2) != 0) {
            m71395C2((byte) 2, defaultProgressEvent);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC3069e
    /* renamed from: v0 */
    public boolean mo14425v0(int i11, ParcelableHeader parcelableHeader) {
        if ((this.f66560i & 4) == 0) {
            return false;
        }
        m71395C2((byte) 4, parcelableHeader);
        return false;
    }
}
