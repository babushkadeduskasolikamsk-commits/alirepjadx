package mtopsdk.common.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import mtopsdk.common.util.TBSdkLog;

/* renamed from: mtopsdk.common.util.a */
/* loaded from: classes3.dex */
public abstract class AbstractC19211a {

    /* renamed from: b */
    public Class f56041b;

    /* renamed from: c */
    public Class f56042c;

    /* renamed from: d */
    public String f56043d;

    /* renamed from: a */
    public volatile IInterface f56040a = null;

    /* renamed from: e */
    public final byte[] f56044e = new byte[0];

    /* renamed from: f */
    public volatile boolean f56045f = false;

    /* renamed from: g */
    public volatile boolean f56046g = false;

    /* renamed from: h */
    public ServiceConnection f56047h = new a();

    /* renamed from: mtopsdk.common.util.a$a */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (AbstractC19211a.this.f56044e) {
                try {
                    try {
                        if (TextUtils.isEmpty(AbstractC19211a.this.f56043d)) {
                            AbstractC19211a abstractC19211a = AbstractC19211a.this;
                            abstractC19211a.f56043d = abstractC19211a.f56041b.getSimpleName();
                        }
                        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m61550h("mtopsdk.AsyncServiceBinder", "[onServiceConnected] Service connected called. interfaceName =" + AbstractC19211a.this.f56043d);
                        }
                        for (Class<?> cls : AbstractC19211a.this.f56041b.getDeclaredClasses()) {
                            if (cls.getSimpleName().equals("Stub")) {
                                AbstractC19211a.this.f56040a = (IInterface) cls.getDeclaredMethod("asInterface", IBinder.class).invoke(cls, iBinder);
                            }
                        }
                    } catch (Exception unused) {
                        AbstractC19211a.this.f56045f = true;
                        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                            TBSdkLog.m61559q("mtopsdk.AsyncServiceBinder", "[onServiceConnected] Service bind failed. mBindFailed=" + AbstractC19211a.this.f56045f + ",interfaceName=" + AbstractC19211a.this.f56043d);
                        }
                    }
                    if (AbstractC19211a.this.f56040a != null) {
                        AbstractC19211a.this.f56045f = false;
                        AbstractC19211a.this.mo49586a();
                    }
                    AbstractC19211a.this.f56046g = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (AbstractC19211a.this.f56044e) {
                try {
                    try {
                        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                            if (TextUtils.isEmpty(AbstractC19211a.this.f56043d)) {
                                AbstractC19211a abstractC19211a = AbstractC19211a.this;
                                abstractC19211a.f56043d = abstractC19211a.f56041b.getSimpleName();
                            }
                            TBSdkLog.m61559q("mtopsdk.AsyncServiceBinder", "[onServiceDisconnected] Service disconnected called,interfaceName=" + AbstractC19211a.this.f56043d);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Exception unused) {
                }
                AbstractC19211a.this.f56040a = null;
                AbstractC19211a.this.f56046g = false;
            }
        }
    }

    public AbstractC19211a(Class cls, Class cls2) {
        this.f56041b = cls;
        this.f56042c = cls2;
    }

    /* renamed from: a */
    public abstract void mo49586a();

    /* renamed from: b */
    public void m61563b(Context context) {
        if (this.f56040a != null || context == null || this.f56045f || this.f56046g) {
            return;
        }
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.m61552j(logEnable)) {
            TBSdkLog.m61550h("mtopsdk.AsyncServiceBinder", "[asyncBind] mContext=" + context + ",mBindFailed= " + this.f56045f + ",mBinding=" + this.f56046g);
        }
        this.f56046g = true;
        try {
            if (TextUtils.isEmpty(this.f56043d)) {
                this.f56043d = this.f56041b.getSimpleName();
            }
            if (TBSdkLog.m61552j(logEnable)) {
                TBSdkLog.m61550h("mtopsdk.AsyncServiceBinder", "[asyncBind]try to bind service for " + this.f56043d);
            }
            Intent intent = new Intent(context.getApplicationContext(), (Class<?>) this.f56042c);
            intent.setAction(this.f56041b.getName());
            intent.setPackage(context.getPackageName());
            intent.addCategory("android.intent.category.DEFAULT");
            boolean zBindService = context.bindService(intent, this.f56047h, 1);
            if (TBSdkLog.m61552j(logEnable)) {
                TBSdkLog.m61550h("mtopsdk.AsyncServiceBinder", "[asyncBind]use intent bind service ret=" + zBindService + " for interfaceName=" + this.f56043d);
            }
            this.f56045f = !zBindService;
        } catch (Throwable th2) {
            this.f56045f = true;
            TBSdkLog.m61549g("mtopsdk.AsyncServiceBinder", "[asyncBind] use intent bind service failed. mBindFailed=" + this.f56045f + ",interfaceName = " + this.f56043d, th2);
        }
        if (this.f56045f) {
            this.f56046g = false;
        }
    }

    /* renamed from: c */
    public IInterface m61564c() {
        return this.f56040a;
    }
}
