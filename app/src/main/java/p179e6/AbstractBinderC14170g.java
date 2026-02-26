package p179e6;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC3065a;
import anetwork.channel.aidl.InterfaceC3067c;
import anetwork.channel.aidl.InterfaceC3068d;
import anetwork.channel.aidl.InterfaceC3069e;
import anetwork.channel.aidl.InterfaceC3070f;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableRequest;
import anetwork.channel.http.NetworkSdkSetting;
import java.io.ByteArrayOutputStream;
import p010a6.C0122c;
import p010a6.C0123d;
import p033b5.C3288a;
import p033b5.C3289b;
import p601s5.AbstractC21441n;
import p668v5.BinderC22394a;
import p668v5.BinderC22398e;
import p668v5.BinderC22400g;

/* renamed from: e6.g */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC14170g extends InterfaceC3070f.a {

    /* renamed from: a */
    public int f41905a = 1;

    public AbstractBinderC14170g(Context context) {
        NetworkSdkSetting.init(context);
    }

    @Override // anetwork.channel.aidl.InterfaceC3070f
    /* renamed from: A1 */
    public NetworkResponse mo14427A1(ParcelableRequest parcelableRequest) {
        return m50120C2(parcelableRequest);
    }

    /* renamed from: B2 */
    public final InterfaceC3067c m50119B2(C0123d c0123d, InterfaceC3069e interfaceC3069e) {
        return new BinderC22398e(new C14171h(c0123d, new C0122c(interfaceC3069e, c0123d)).m50124d());
    }

    /* renamed from: C2 */
    public final NetworkResponse m50120C2(ParcelableRequest parcelableRequest) {
        NetworkResponse networkResponse = new NetworkResponse();
        try {
            BinderC22394a binderC22394a = (BinderC22394a) mo14428G0(parcelableRequest);
            InterfaceC3068d interfaceC3068dMo14410M1 = binderC22394a.mo14410M1();
            if (interfaceC3068dMo14410M1 != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(interfaceC3068dMo14410M1.length() > 0 ? interfaceC3068dMo14410M1.length() : 1024);
                C3288a c3288aM14941c = C3289b.m14939a().m14941c(2048);
                while (true) {
                    int i11 = interfaceC3068dMo14410M1.read(c3288aM14941c.m14934c());
                    if (i11 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(c3288aM14941c.m14934c(), 0, i11);
                }
                networkResponse.m14388c(byteArrayOutputStream.toByteArray());
            }
            int statusCode = binderC22394a.getStatusCode();
            if (statusCode < 0) {
                networkResponse.m14388c(null);
            } else {
                networkResponse.m14389d(binderC22394a.mo14413k());
            }
            networkResponse.m14392g(statusCode);
            networkResponse.m14391f(binderC22394a.mo14411i());
            return networkResponse;
        } catch (RemoteException e11) {
            networkResponse.m14392g(-103);
            String message = e11.getMessage();
            if (!TextUtils.isEmpty(message)) {
                networkResponse.m14390e(AbstractC21441n.m68856e(networkResponse.mo14394j(), "|", message));
            }
            return networkResponse;
        } catch (Exception unused) {
            networkResponse.m14392g(-201);
            return networkResponse;
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC3070f
    /* renamed from: G0 */
    public InterfaceC3065a mo14428G0(ParcelableRequest parcelableRequest) throws RemoteException {
        try {
            C0123d c0123d = new C0123d(parcelableRequest, this.f41905a, true);
            BinderC22394a binderC22394a = new BinderC22394a(c0123d);
            binderC22394a.m71381D2(m50119B2(c0123d, new BinderC22400g(binderC22394a, null, null)));
            return binderC22394a;
        } catch (Exception e11) {
            ALog.m14358d("anet.UnifiedNetworkDelegate", "asyncSend failed", parcelableRequest.f11211m, e11, new Object[0]);
            throw new RemoteException(e11.getMessage());
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC3070f
    /* renamed from: U */
    public InterfaceC3067c mo14429U(ParcelableRequest parcelableRequest, InterfaceC3069e interfaceC3069e) throws RemoteException {
        try {
            return m50119B2(new C0123d(parcelableRequest, this.f41905a, false), interfaceC3069e);
        } catch (Exception e11) {
            ALog.m14358d("anet.UnifiedNetworkDelegate", "asyncSend failed", parcelableRequest.f11211m, e11, new Object[0]);
            throw new RemoteException(e11.getMessage());
        }
    }
}
