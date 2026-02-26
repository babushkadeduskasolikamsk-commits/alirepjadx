package p832zz;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cloudmessaging.zzt;
import d00.AbstractC13910m;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import m00.C19009a;
import z00.HandlerC23294f;

/* renamed from: zz.u */
/* loaded from: classes.dex */
public final class ServiceConnectionC23483u implements ServiceConnection {

    /* renamed from: c */
    public C23484v f69944c;

    /* renamed from: f */
    public final /* synthetic */ C23488z f69947f;

    /* renamed from: a */
    public int f69942a = 0;

    /* renamed from: b */
    public final Messenger f69943b = new Messenger(new HandlerC23294f(Looper.getMainLooper(), new Handler.Callback() { // from class: zz.r
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i11 = message.arg1;
            Log.isLoggable("MessengerIpcClient", 3);
            ServiceConnectionC23483u serviceConnectionC23483u = this.f69939a;
            synchronized (serviceConnectionC23483u) {
                try {
                    AbstractC23486x abstractC23486x = (AbstractC23486x) serviceConnectionC23483u.f69946e.get(i11);
                    if (abstractC23486x == null) {
                        return true;
                    }
                    serviceConnectionC23483u.f69946e.remove(i11);
                    serviceConnectionC23483u.m74249f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        abstractC23486x.m74254c(new zzt(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    abstractC23486x.mo74252a(data);
                    return true;
                } finally {
                }
            }
        }
    }));

    /* renamed from: d */
    public final Queue f69945d = new ArrayDeque();

    /* renamed from: e */
    public final SparseArray f69946e = new SparseArray();

    public /* synthetic */ ServiceConnectionC23483u(C23488z c23488z, AbstractC23482t abstractC23482t) {
        this.f69947f = c23488z;
    }

    /* renamed from: a */
    public final synchronized void m74244a(int i11, String str) {
        m74245b(i11, str, null);
    }

    /* renamed from: b */
    public final synchronized void m74245b(int i11, String str, Throwable th2) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i12 = this.f69942a;
            if (i12 == 0) {
                throw new IllegalStateException();
            }
            if (i12 != 1 && i12 != 2) {
                if (i12 != 3) {
                    return;
                }
                this.f69942a = 4;
                return;
            }
            Log.isLoggable("MessengerIpcClient", 2);
            this.f69942a = 4;
            C19009a.m60967b().m60972c(this.f69947f.f69955a, this);
            zzt zztVar = new zzt(i11, str, th2);
            Iterator it = this.f69945d.iterator();
            while (it.hasNext()) {
                ((AbstractC23486x) it.next()).m74254c(zztVar);
            }
            this.f69945d.clear();
            for (int i13 = 0; i13 < this.f69946e.size(); i13++) {
                ((AbstractC23486x) this.f69946e.valueAt(i13)).m74254c(zztVar);
            }
            this.f69946e.clear();
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: c */
    public final void m74246c() {
        this.f69947f.f69956b.execute(new Runnable() { // from class: zz.o
            @Override // java.lang.Runnable
            public final void run() {
                final AbstractC23486x abstractC23486x;
                while (true) {
                    final ServiceConnectionC23483u serviceConnectionC23483u = this.f69936a;
                    synchronized (serviceConnectionC23483u) {
                        try {
                            if (serviceConnectionC23483u.f69942a != 2) {
                                return;
                            }
                            if (serviceConnectionC23483u.f69945d.isEmpty()) {
                                serviceConnectionC23483u.m74249f();
                                return;
                            } else {
                                abstractC23486x = (AbstractC23486x) serviceConnectionC23483u.f69945d.poll();
                                serviceConnectionC23483u.f69946e.put(abstractC23486x.f69950a, abstractC23486x);
                                serviceConnectionC23483u.f69947f.f69956b.schedule(new Runnable() { // from class: zz.s
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        serviceConnectionC23483u.m74248e(abstractC23486x.f69950a);
                                    }
                                }, 30L, TimeUnit.SECONDS);
                            }
                        } finally {
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(abstractC23486x));
                    }
                    C23488z c23488z = serviceConnectionC23483u.f69947f;
                    Messenger messenger = serviceConnectionC23483u.f69943b;
                    int i11 = abstractC23486x.f69952c;
                    Context context = c23488z.f69955a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i11;
                    messageObtain.arg1 = abstractC23486x.f69950a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", abstractC23486x.mo74253b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", abstractC23486x.f69953d);
                    messageObtain.setData(bundle);
                    try {
                        serviceConnectionC23483u.f69944c.m74251a(messageObtain);
                    } catch (RemoteException e11) {
                        serviceConnectionC23483u.m74244a(2, e11.getMessage());
                    }
                }
            }
        });
    }

    /* renamed from: d */
    public final synchronized void m74247d() {
        if (this.f69942a == 1) {
            m74244a(1, "Timed out while binding");
        }
    }

    /* renamed from: e */
    public final synchronized void m74248e(int i11) {
        AbstractC23486x abstractC23486x = (AbstractC23486x) this.f69946e.get(i11);
        if (abstractC23486x != null) {
            this.f69946e.remove(i11);
            abstractC23486x.m74254c(new zzt(3, "Timed out waiting for response", null));
            m74249f();
        }
    }

    /* renamed from: f */
    public final synchronized void m74249f() {
        if (this.f69942a == 2 && this.f69945d.isEmpty() && this.f69946e.size() == 0) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.f69942a = 3;
            C19009a.m60967b().m60972c(this.f69947f.f69955a, this);
        }
    }

    /* renamed from: g */
    public final synchronized boolean m74250g(AbstractC23486x abstractC23486x) {
        int i11 = this.f69942a;
        if (i11 != 0) {
            if (i11 == 1) {
                this.f69945d.add(abstractC23486x);
                return true;
            }
            if (i11 != 2) {
                return false;
            }
            this.f69945d.add(abstractC23486x);
            m74246c();
            return true;
        }
        this.f69945d.add(abstractC23486x);
        AbstractC13910m.m49339p(this.f69942a == 0);
        Log.isLoggable("MessengerIpcClient", 2);
        this.f69942a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (C19009a.m60967b().m60971a(this.f69947f.f69955a, intent, this, 1)) {
                this.f69947f.f69956b.schedule(new Runnable() { // from class: zz.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f69937a.m74247d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                m74244a(0, "Unable to bind to service");
            }
        } catch (SecurityException e11) {
            m74245b(0, "Unable to bind to service", e11);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        Log.isLoggable("MessengerIpcClient", 2);
        this.f69947f.f69956b.execute(new Runnable() { // from class: zz.n
            @Override // java.lang.Runnable
            public final void run() {
                ServiceConnectionC23483u serviceConnectionC23483u = this.f69934a;
                IBinder iBinder2 = iBinder;
                synchronized (serviceConnectionC23483u) {
                    if (iBinder2 == null) {
                        serviceConnectionC23483u.m74244a(0, "Null service connection");
                        return;
                    }
                    try {
                        serviceConnectionC23483u.f69944c = new C23484v(iBinder2);
                        serviceConnectionC23483u.f69942a = 2;
                        serviceConnectionC23483u.m74246c();
                    } catch (RemoteException e11) {
                        serviceConnectionC23483u.m74244a(0, e11.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("MessengerIpcClient", 2);
        this.f69947f.f69956b.execute(new Runnable() { // from class: zz.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f69938a.m74244a(2, "Service disconnected");
            }
        });
    }
}
