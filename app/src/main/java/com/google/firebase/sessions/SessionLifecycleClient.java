package com.google.firebase.sessions;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.InterfaceC18512v1;

/* loaded from: classes5.dex */
public final class SessionLifecycleClient {

    /* renamed from: f */
    public static final C12281a f36905f = new C12281a(null);

    /* renamed from: a */
    public final CoroutineContext f36906a;

    /* renamed from: b */
    public Messenger f36907b;

    /* renamed from: c */
    public boolean f36908c;

    /* renamed from: d */
    public final LinkedBlockingDeque f36909d;

    /* renamed from: e */
    public final ServiceConnectionC12282b f36910e;

    public static final class ClientUpdateHandler extends Handler {

        /* renamed from: a */
        public final CoroutineContext f36911a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClientUpdateHandler(CoroutineContext backgroundDispatcher) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
            this.f36911a = backgroundDispatcher;
        }

        /* renamed from: a */
        public final void m44388a(String str) {
            AbstractC18431j.m59116d(AbstractC18452o0.m59180a(this.f36911a), null, null, new SessionLifecycleClient$ClientUpdateHandler$handleSessionUpdate$1(str, null), 3, null);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            String string;
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what != 3) {
                msg.toString();
                super.handleMessage(msg);
                return;
            }
            Bundle data = msg.getData();
            if (data == null || (string = data.getString("SessionUpdateExtra")) == null) {
                string = "";
            }
            m44388a(string);
        }
    }

    /* renamed from: com.google.firebase.sessions.SessionLifecycleClient$a */
    public static final class C12281a {
        public /* synthetic */ C12281a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C12281a() {
        }
    }

    /* renamed from: com.google.firebase.sessions.SessionLifecycleClient$b */
    public static final class ServiceConnectionC12282b implements ServiceConnection {
        public ServiceConnectionC12282b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            SessionLifecycleClient.this.f36909d.size();
            SessionLifecycleClient.this.f36907b = new Messenger(iBinder);
            SessionLifecycleClient.this.f36908c = true;
            SessionLifecycleClient sessionLifecycleClient = SessionLifecycleClient.this;
            sessionLifecycleClient.m44386o(sessionLifecycleClient.m44381j());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SessionLifecycleClient.this.f36907b = null;
            SessionLifecycleClient.this.f36908c = false;
        }
    }

    public SessionLifecycleClient(CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f36906a = backgroundDispatcher;
        this.f36909d = new LinkedBlockingDeque(20);
        this.f36910e = new ServiceConnectionC12282b();
    }

    /* renamed from: h */
    public final void m44379h() {
        m44385n(2);
    }

    /* renamed from: i */
    public final void m44380i(InterfaceC12301g0 sessionLifecycleServiceBinder) {
        Intrinsics.checkNotNullParameter(sessionLifecycleServiceBinder, "sessionLifecycleServiceBinder");
        sessionLifecycleServiceBinder.mo44461a(new Messenger(new ClientUpdateHandler(this.f36906a)), this.f36910e);
    }

    /* renamed from: j */
    public final List m44381j() {
        ArrayList arrayList = new ArrayList();
        this.f36909d.drainTo(arrayList);
        return arrayList;
    }

    /* renamed from: k */
    public final void m44382k() {
        m44385n(1);
    }

    /* renamed from: l */
    public final Message m44383l(List list, int i11) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((Message) obj2).what == i11) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long when = ((Message) next).getWhen();
                do {
                    Object next2 = it.next();
                    long when2 = ((Message) next2).getWhen();
                    if (when < when2) {
                        next = next2;
                        when = when2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (Message) obj;
    }

    /* renamed from: m */
    public final void m44384m(Message message) {
        if (!this.f36909d.offer(message)) {
            int i11 = message.what;
        } else {
            int i12 = message.what;
            this.f36909d.size();
        }
    }

    /* renamed from: n */
    public final void m44385n(int i11) {
        List listM44381j = m44381j();
        Message messageObtain = Message.obtain(null, i11, 0, 0);
        Intrinsics.checkNotNullExpressionValue(messageObtain, "obtain(null, messageCode, 0, 0)");
        listM44381j.add(messageObtain);
        m44386o(listM44381j);
    }

    /* renamed from: o */
    public final InterfaceC18512v1 m44386o(List list) {
        return AbstractC18431j.m59116d(AbstractC18452o0.m59180a(this.f36906a), null, null, new SessionLifecycleClient$sendLifecycleEvents$1(this, list, null), 3, null);
    }

    /* renamed from: p */
    public final void m44387p(Message message) throws RemoteException {
        if (this.f36907b == null) {
            m44384m(message);
            return;
        }
        try {
            int i11 = message.what;
            Messenger messenger = this.f36907b;
            if (messenger != null) {
                messenger.send(message);
            }
        } catch (RemoteException unused) {
            int i12 = message.what;
            m44384m(message);
        }
    }
}
