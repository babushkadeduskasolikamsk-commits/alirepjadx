package android.taobao.windvane.extra.jsbridge;

import android.content.Context;
import com.taobao.accs.base.TaoBaseService;
import p142d0.C13871d;
import p235g0.AbstractC14671l;

/* loaded from: classes3.dex */
public class WVACCSService extends TaoBaseService {

    /* renamed from: a */
    public Context f798a = null;

    @Override // com.taobao.accs.base.AccsDataListener
    public void onBind(String str, int i11, TaoBaseService.ExtraInfo extraInfo) {
        AbstractC14671l.m51719a("CallbackService", "onBind");
    }

    @Override // com.taobao.accs.base.TaoBaseService, com.taobao.accs.base.AccsDataListener
    public void onConnected(TaoBaseService.ConnectInfo connectInfo) {
        C13871d.m49175c().m49178d(5002);
        AbstractC14671l.m51719a("CallbackService", "onConnected");
    }

    @Override // com.taobao.accs.base.TaoBaseService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f798a = this;
        AbstractC14671l.m51719a("CallbackService", "onCreate");
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51727i("CallbackService", "serviceId : " + str + " dataId :" + str3);
        }
        C13871d.m49175c().m49180f(5001, str, bArr);
    }

    @Override // com.taobao.accs.base.TaoBaseService, com.taobao.accs.base.AccsDataListener
    public void onDisconnected(TaoBaseService.ConnectInfo connectInfo) {
        C13871d.m49175c().m49178d(5003);
        AbstractC14671l.m51719a("CallbackService", "onDisconnected");
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onResponse(String str, String str2, int i11, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        AbstractC14671l.m51719a("CallbackService", "onResponse");
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onSendData(String str, String str2, int i11, TaoBaseService.ExtraInfo extraInfo) {
        AbstractC14671l.m51719a("CallbackService", "onSendData");
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onUnbind(String str, int i11, TaoBaseService.ExtraInfo extraInfo) {
        AbstractC14671l.m51719a("CallbackService", "onCreate");
    }
}
