package ru.mail.libverify.p573h;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.Messenger;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.p573h.HandlerC21132b;
import ru.mail.libverify.p573h.HandlerC21134d;
import ru.mail.libverify.p573h.HandlerC21141k;

/* renamed from: ru.mail.libverify.h.f */
/* loaded from: classes6.dex */
public final class C21136f {

    /* renamed from: a */
    public final Context f62823a;

    /* renamed from: b */
    public final C21094q f62824b;

    /* renamed from: c */
    public final b f62825c;

    /* renamed from: d */
    public final HashMap f62826d = new HashMap();

    /* renamed from: e */
    public Timer f62827e = null;

    /* renamed from: ru.mail.libverify.h.f$a */
    public enum a {
        Initial,
        Connected,
        Completed,
        Failed
    }

    /* renamed from: ru.mail.libverify.h.f$b */
    public interface b {
        /* renamed from: a */
        void mo67722a(c cVar);
    }

    /* renamed from: ru.mail.libverify.h.f$c */
    public enum c {
        OK,
        READY_SERVICE_FOUND,
        FAILED_TO_FIND_READY_SERVICE,
        FAILED_TO_FIND_TARGET_SESSION,
        CONNECTION_TIMEOUT_EXPIRED,
        GENERAL_FAILURE
    }

    /* renamed from: ru.mail.libverify.h.f$d */
    public class d implements ServiceConnection {

        /* renamed from: a */
        public AbstractHandlerC21131a f62829a;

        /* renamed from: b */
        public final ResolveInfo f62830b;

        /* renamed from: ru.mail.libverify.h.f$d$a */
        public class a {
            public a() {
            }

            /* renamed from: a */
            public final void m67989a(boolean z11) {
                AbstractC15131a.m52863l("IpcMessageClient", "onServiceConnected postDataToService result = %b", Boolean.valueOf(z11));
                d.this.m67988b();
                synchronized (C21136f.this) {
                    try {
                        d dVar = d.this;
                        C21136f.this.f62826d.put(dVar, z11 ? a.Completed : a.Failed);
                        C21136f.this.m67985m(false);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        /* renamed from: a */
        public final synchronized void m67987a() {
            AbstractHandlerC21131a abstractHandlerC21131a = this.f62829a;
            if (abstractHandlerC21131a != null) {
                abstractHandlerC21131a.m67966a();
                this.f62829a = null;
            }
        }

        /* renamed from: b */
        public final synchronized void m67988b() {
            AbstractC15131a.m52863l("IpcMessageClient", "unbind service %s", this.f62830b.toString());
            try {
                C21136f.this.f62823a.unbindService(this);
            } catch (Throwable th2) {
                AbstractC15131a.m52858g("IpcMessageClient", "failed to unbind service", th2);
            }
            m67987a();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (this.f62829a == null || iBinder == null) {
                AbstractC15131a.m52859h("IpcMessageClient", "onServiceConnected connected %s, but connection had been already stopped or binder is null", this.f62830b.toString());
                return;
            }
            AbstractC15131a.m52863l("IpcMessageClient", "onServiceConnected connected %s", this.f62830b.toString());
            AbstractHandlerC21131a abstractHandlerC21131a = this.f62829a;
            Messenger messenger = new Messenger(iBinder);
            a aVar = new a();
            synchronized (abstractHandlerC21131a) {
                try {
                    if (abstractHandlerC21131a.f62809b != null) {
                        throw new IllegalStateException("can't call postDataToService twice");
                    }
                    abstractHandlerC21131a.f62809b = messenger;
                    abstractHandlerC21131a.f62808a = aVar;
                    abstractHandlerC21131a.mo67969d();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            AbstractC15131a.m52863l("IpcMessageClient", "onServiceDisconnected disconnected %s", this.f62830b.toString());
            m67987a();
            synchronized (C21136f.this) {
                C21136f.this.f62826d.put(this, a.Failed);
                C21136f.this.m67985m(false);
            }
        }

        public d(ResolveInfo resolveInfo, AbstractHandlerC21131a abstractHandlerC21131a) {
            this.f62830b = resolveInfo;
            this.f62829a = abstractHandlerC21131a;
        }
    }

    public C21136f(Context context, C21094q c21094q, b bVar) {
        this.f62823a = context;
        this.f62824b = c21094q;
        this.f62825c = bVar;
    }

    /* renamed from: g */
    public static /* synthetic */ int m67979g(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
        return Long.compare(new File(resolveInfo2.serviceInfo.applicationInfo.sourceDir).lastModified(), new File(resolveInfo.serviceInfo.applicationInfo.sourceDir).lastModified());
    }

    /* renamed from: h */
    public final void m67980h() {
        m67984l(new HandlerC21134d.b(this.f62824b, this.f62823a, HandlerC21134d.c.STARTED), null);
    }

    /* renamed from: i */
    public final void m67981i(ResolveInfo resolveInfo, InterfaceC21135e interfaceC21135e) {
        AbstractC15131a.m52863l("IpcMessageClient", "connectToService try binding to %s", resolveInfo.toString());
        try {
            Intent intent = new Intent();
            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
            intent.setClassName(serviceInfo.packageName, serviceInfo.name);
            d dVar = new d(resolveInfo, interfaceC21135e.mo67971b());
            if (!this.f62823a.bindService(intent, dVar, 1)) {
                AbstractC15131a.m52859h("IpcMessageClient", "connectToService failed to bind to %s", resolveInfo.toString());
            } else {
                this.f62826d.put(dVar, a.Initial);
                AbstractC15131a.m52863l("IpcMessageClient", "connectToService bound to %s", resolveInfo.toString());
            }
        } catch (SecurityException e11) {
            AbstractC15131a.m52860i("IpcMessageClient", e11, "connectToService failed to bind to %s", resolveInfo.toString());
        }
    }

    /* renamed from: j */
    public final void m67982j(String str, long j11) {
        m67984l(new HandlerC21132b.a(this.f62824b, str, j11), null);
    }

    /* renamed from: k */
    public final void m67983k(String str, String str2, String str3) {
        m67984l(new HandlerC21141k.a(this.f62824b, str, str2), str3);
    }

    /* renamed from: l */
    public final synchronized void m67984l(InterfaceC21135e interfaceC21135e, String str) {
        String packageName;
        boolean zIsEmpty;
        List<ResolveInfo> listQueryIntentServices;
        AbstractC15131a.m52863l("IpcMessageClient", "connectAndPostData target package = %s", str);
        this.f62826d.clear();
        try {
            Intent intent = new Intent(interfaceC21135e.mo67970a().getName());
            packageName = this.f62823a.getPackageName();
            zIsEmpty = TextUtils.isEmpty(str);
            listQueryIntentServices = this.f62823a.getPackageManager().queryIntentServices(intent, 0);
            Collections.sort(listQueryIntentServices, new Comparator() { // from class: ru.mail.libverify.h.i
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C21136f.m67979g((ResolveInfo) obj, (ResolveInfo) obj2);
                }
            });
            AbstractC15131a.m52855d("IpcMessageClient", "connectAndPostData found services count %d", Integer.valueOf(listQueryIntentServices.size()));
        } catch (Exception e11) {
            AbstractC15131a.m52858g("IpcMessageClient", "connectAndPostData", e11);
            Timer timer = this.f62827e;
            if (timer != null) {
                timer.cancel();
                this.f62827e = null;
            }
            AbstractC15131a.m52855d("IpcMessageClient", "unbind %d connections", Integer.valueOf(this.f62826d.size()));
            Iterator it = this.f62826d.keySet().iterator();
            while (it.hasNext()) {
                ((d) it.next()).m67988b();
            }
            this.f62825c.mo67722a(c.GENERAL_FAILURE);
        }
        if (listQueryIntentServices.size() == 0) {
            this.f62825c.mo67722a(c.FAILED_TO_FIND_READY_SERVICE);
            return;
        }
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            boolean zEquals = TextUtils.equals(packageName, resolveInfo.serviceInfo.packageName);
            boolean z11 = zIsEmpty || TextUtils.equals(str, resolveInfo.serviceInfo.packageName);
            if (!zEquals && z11) {
                Timer timer2 = this.f62827e;
                if (timer2 != null) {
                    timer2.cancel();
                    this.f62827e = null;
                }
                if (this.f62827e == null) {
                    this.f62827e = new Timer("IpcMessageClient.connectionTimer");
                }
                this.f62827e.schedule(new C21138h(this), 1000L);
                m67981i(resolveInfo, interfaceC21135e);
            }
        }
        if (this.f62826d.isEmpty()) {
            this.f62825c.mo67722a(c.FAILED_TO_FIND_READY_SERVICE);
        } else {
            this.f62825c.mo67722a(c.READY_SERVICE_FOUND);
        }
    }

    /* renamed from: m */
    public final void m67985m(boolean z11) {
        if (this.f62826d.isEmpty()) {
            return;
        }
        boolean z12 = true;
        boolean z13 = false;
        for (a aVar : this.f62826d.values()) {
            z12 &= aVar != a.Initial;
            z13 |= aVar == a.Completed;
        }
        if (z11) {
            this.f62825c.mo67722a(z13 ? c.OK : c.CONNECTION_TIMEOUT_EXPIRED);
            this.f62826d.clear();
        } else if (z12) {
            if (z13) {
                this.f62825c.mo67722a(c.OK);
            } else {
                this.f62825c.mo67722a(c.FAILED_TO_FIND_TARGET_SESSION);
            }
            this.f62826d.clear();
        }
    }

    /* renamed from: n */
    public final void m67986n() {
        m67984l(new HandlerC21134d.b(this.f62824b, this.f62823a, HandlerC21134d.c.STOPPED), null);
    }
}
