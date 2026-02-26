package com.google.firebase.sessions;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import com.google.firebase.sessions.C12295d0;
import com.google.firebase.sessions.settings.SessionsSettings;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import p315j$.util.Objects;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0002\r\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m57991d2 = {"Lcom/google/firebase/sessions/SessionLifecycleService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "Landroid/os/Messenger;", "a", "(Landroid/content/Intent;)Landroid/os/Messenger;", "Landroid/os/HandlerThread;", "Landroid/os/HandlerThread;", "getHandlerThread$com_google_firebase_firebase_sessions", "()Landroid/os/HandlerThread;", "handlerThread", "Lcom/google/firebase/sessions/SessionLifecycleService$b;", "b", "Lcom/google/firebase/sessions/SessionLifecycleService$b;", "messageHandler", "c", "Landroid/os/Messenger;", "messenger", "d", "com.google.firebase-firebase-sessions"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class SessionLifecycleService extends Service {

    /* renamed from: a, reason: from kotlin metadata */
    public final HandlerThread handlerThread = new HandlerThread("FirebaseSessions_HandlerThread");

    /* renamed from: b, reason: from kotlin metadata */
    public HandlerC12285b messageHandler;

    /* renamed from: c, reason: from kotlin metadata */
    public Messenger messenger;

    /* renamed from: com.google.firebase.sessions.SessionLifecycleService$b */
    public static final class HandlerC12285b extends Handler {

        /* renamed from: a */
        public boolean f36917a;

        /* renamed from: b */
        public long f36918b;

        /* renamed from: c */
        public final ArrayList f36919c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC12285b(Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.f36919c = new ArrayList();
        }

        /* renamed from: a */
        public final void m44390a() throws RemoteException {
            InterfaceC12291b0.f36939a.m44423a().mo44368a(C12295d0.f37010f.m44444a().m44443c());
            for (Messenger it : new ArrayList(this.f36919c)) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                m44395f(it);
            }
        }

        /* renamed from: b */
        public final void m44391b(Message message) {
            message.getWhen();
            this.f36918b = message.getWhen();
        }

        /* renamed from: c */
        public final void m44392c(Message message) throws RemoteException {
            this.f36919c.add(message.replyTo);
            Messenger messenger = message.replyTo;
            Intrinsics.checkNotNullExpressionValue(messenger, "msg.replyTo");
            m44395f(messenger);
            Objects.toString(message.replyTo);
            message.getWhen();
            this.f36919c.size();
        }

        /* renamed from: d */
        public final void m44393d(Message message) throws RemoteException {
            message.getWhen();
            if (!this.f36917a) {
                this.f36917a = true;
                m44396g();
            } else if (m44394e(message.getWhen())) {
                m44396g();
            }
            this.f36918b = message.getWhen();
        }

        /* renamed from: e */
        public final boolean m44394e(long j11) {
            return j11 - this.f36918b > Duration.m75667getInWholeMillisecondsimpl(SessionsSettings.f37060c.m44508a().m44503b());
        }

        /* renamed from: f */
        public final void m44395f(Messenger messenger) throws RemoteException {
            try {
                if (this.f36917a) {
                    m44397h(messenger, C12295d0.f37010f.m44444a().m44443c().m44561b());
                    return;
                }
                String strMo44358a = InterfaceC12338w.f37098a.m44556a().mo44358a();
                if (strMo44358a != null) {
                    m44397h(messenger, strMo44358a);
                }
            } catch (IllegalStateException unused) {
            }
        }

        /* renamed from: g */
        public final void m44396g() throws RemoteException {
            try {
                C12295d0.a aVar = C12295d0.f37010f;
                aVar.m44444a().m44441a();
                m44390a();
                InterfaceC12338w.f37098a.m44556a().mo44359b(aVar.m44444a().m44443c().m44561b());
            } catch (IllegalStateException unused) {
            }
        }

        /* renamed from: h */
        public final void m44397h(Messenger messenger, String str) throws RemoteException {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("SessionUpdateExtra", str);
                Message messageObtain = Message.obtain(null, 3, 0, 0);
                messageObtain.setData(bundle);
                messenger.send(messageObtain);
            } catch (DeadObjectException unused) {
                Objects.toString(messenger);
                this.f36919c.remove(messenger);
            } catch (Exception unused2) {
                Objects.toString(messenger);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws RemoteException {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (this.f36918b > msg.getWhen()) {
                msg.getWhen();
                return;
            }
            int i11 = msg.what;
            if (i11 == 1) {
                m44393d(msg);
                return;
            }
            if (i11 == 2) {
                m44391b(msg);
            } else if (i11 == 4) {
                m44392c(msg);
            } else {
                msg.toString();
                super.handleMessage(msg);
            }
        }
    }

    /* renamed from: a */
    public final Messenger m44389a(Intent intent) {
        return Build.VERSION.SDK_INT >= 33 ? (Messenger) intent.getParcelableExtra("ClientCallbackMessenger", Messenger.class) : (Messenger) intent.getParcelableExtra("ClientCallbackMessenger");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (intent == null) {
            return null;
        }
        intent.getAction();
        Messenger messengerM44389a = m44389a(intent);
        if (messengerM44389a != null) {
            Message messageObtain = Message.obtain(null, 4, 0, 0);
            messageObtain.replyTo = messengerM44389a;
            HandlerC12285b handlerC12285b = this.messageHandler;
            if (handlerC12285b != null) {
                handlerC12285b.sendMessage(messageObtain);
            }
        }
        Messenger messenger = this.messenger;
        if (messenger != null) {
            return messenger.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.handlerThread.start();
        Looper looper = this.handlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "handlerThread.looper");
        this.messageHandler = new HandlerC12285b(looper);
        this.messenger = new Messenger(this.messageHandler);
        Process.myPid();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.handlerThread.quit();
    }
}
