package mtopsdk.xstate;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import dc0.AbstractC14010b;
import ec0.InterfaceC14220a;
import mtopsdk.common.util.TBSdkLog;

/* loaded from: classes3.dex */
public class XStateService extends Service {

    /* renamed from: a */
    public InterfaceC14220a.a f56289a = null;

    /* renamed from: b */
    public Object f56290b = new Object();

    /* renamed from: mtopsdk.xstate.XStateService$a */
    /* loaded from: classes6.dex */
    public class BinderC19235a extends InterfaceC14220a.a {
        public BinderC19235a() {
        }

        @Override // ec0.InterfaceC14220a
        /* renamed from: U1 */
        public void mo50277U1() {
            AbstractC14010b.m49592f();
        }

        @Override // ec0.InterfaceC14220a
        public String getValue(String str) {
            return AbstractC14010b.m49588b(str);
        }

        @Override // ec0.InterfaceC14220a
        public void init() {
            AbstractC14010b.m49589c(XStateService.this.getBaseContext());
        }

        @Override // ec0.InterfaceC14220a
        /* renamed from: m0 */
        public void mo50278m0(String str, String str2) {
            AbstractC14010b.m49591e(str, str2);
        }

        @Override // ec0.InterfaceC14220a
        /* renamed from: x0 */
        public String mo50279x0(String str) {
            return AbstractC14010b.m49590d(str);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        synchronized (this.f56290b) {
            try {
                if (this.f56289a == null) {
                    BinderC19235a binderC19235a = new BinderC19235a();
                    this.f56289a = binderC19235a;
                    try {
                        binderC19235a.init();
                    } catch (RemoteException e11) {
                        TBSdkLog.m61549g("mtopsdk.XStateService", "[onBind]init() exception", e11);
                    } catch (Throwable th2) {
                        TBSdkLog.m61549g("mtopsdk.XStateService", "[onBind]init() error", th2);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.XStateService", "[onBind] XStateService  stub= " + this.f56289a.hashCode());
        }
        return this.f56289a;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        synchronized (this.f56290b) {
            try {
                InterfaceC14220a.a aVar = this.f56289a;
                if (aVar != null) {
                    try {
                        try {
                            aVar.mo50277U1();
                        } catch (Throwable th2) {
                            TBSdkLog.m61549g("mtopsdk.XStateService", "[onDestroy]unInit() error", th2);
                        }
                    } catch (RemoteException e11) {
                        TBSdkLog.m61549g("mtopsdk.XStateService", "[onDestroy]unInit() exception", e11);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        return 2;
    }
}
