package com.bumptech.glide.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.manager.InterfaceC8425b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import tv.AbstractC21940f;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.manager.q */
/* loaded from: classes.dex */
public final class C8440q {

    /* renamed from: d */
    public static volatile C8440q f26016d;

    /* renamed from: a */
    public final c f26017a;

    /* renamed from: b */
    public final Set f26018b = new HashSet();

    /* renamed from: c */
    public boolean f26019c;

    /* renamed from: com.bumptech.glide.manager.q$a */
    public class a implements AbstractC21940f.b {

        /* renamed from: a */
        public final /* synthetic */ Context f26020a;

        public a(Context context) {
            this.f26020a = context;
        }

        @Override // tv.AbstractC21940f.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f26020a.getSystemService("connectivity");
        }
    }

    /* renamed from: com.bumptech.glide.manager.q$b */
    public class b implements InterfaceC8425b.a {
        public b() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC8425b.a
        /* renamed from: a */
        public void mo31334a(boolean z11) {
            ArrayList arrayList;
            AbstractC21946l.m70056b();
            synchronized (C8440q.this) {
                arrayList = new ArrayList(C8440q.this.f26018b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC8425b.a) it.next()).mo31334a(z11);
            }
        }
    }

    /* renamed from: com.bumptech.glide.manager.q$c */
    public interface c {
        /* renamed from: a */
        boolean mo31793a();

        /* renamed from: b */
        void mo31794b();
    }

    /* renamed from: com.bumptech.glide.manager.q$d */
    public static final class d implements c {

        /* renamed from: a */
        public boolean f26023a;

        /* renamed from: b */
        public final InterfaceC8425b.a f26024b;

        /* renamed from: c */
        public final AbstractC21940f.b f26025c;

        /* renamed from: d */
        public final ConnectivityManager.NetworkCallback f26026d = new a();

        /* renamed from: com.bumptech.glide.manager.q$d$a */
        public class a extends ConnectivityManager.NetworkCallback {

            /* renamed from: com.bumptech.glide.manager.q$d$a$a, reason: collision with other inner class name */
            public class RunnableC23685a implements Runnable {

                /* renamed from: a */
                public final /* synthetic */ boolean f26028a;

                public RunnableC23685a(boolean z11) {
                    this.f26028a = z11;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.m31795a(this.f26028a);
                }
            }

            public a() {
            }

            /* renamed from: a */
            public void m31795a(boolean z11) {
                AbstractC21946l.m70056b();
                d dVar = d.this;
                boolean z12 = dVar.f26023a;
                dVar.f26023a = z11;
                if (z12 != z11) {
                    dVar.f26024b.mo31334a(z11);
                }
            }

            /* renamed from: b */
            public final void m31796b(boolean z11) {
                AbstractC21946l.m70077w(new RunnableC23685a(z11));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                m31796b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                m31796b(false);
            }
        }

        public d(AbstractC21940f.b bVar, InterfaceC8425b.a aVar) {
            this.f26025c = bVar;
            this.f26024b = aVar;
        }

        @Override // com.bumptech.glide.manager.C8440q.c
        /* renamed from: a */
        public boolean mo31793a() {
            this.f26023a = ((ConnectivityManager) this.f26025c.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.f26025c.get()).registerDefaultNetworkCallback(this.f26026d);
                return true;
            } catch (RuntimeException unused) {
                Log.isLoggable("ConnectivityMonitor", 5);
                return false;
            }
        }

        @Override // com.bumptech.glide.manager.C8440q.c
        /* renamed from: b */
        public void mo31794b() {
            ((ConnectivityManager) this.f26025c.get()).unregisterNetworkCallback(this.f26026d);
        }
    }

    /* renamed from: com.bumptech.glide.manager.q$e */
    /* loaded from: classes4.dex */
    public static final class e implements c {

        /* renamed from: g */
        public static final Executor f26030g = AsyncTask.SERIAL_EXECUTOR;

        /* renamed from: a */
        public final Context f26031a;

        /* renamed from: b */
        public final InterfaceC8425b.a f26032b;

        /* renamed from: c */
        public final AbstractC21940f.b f26033c;

        /* renamed from: d */
        public volatile boolean f26034d;

        /* renamed from: e */
        public volatile boolean f26035e;

        /* renamed from: f */
        public final BroadcastReceiver f26036f = new a();

        /* renamed from: com.bumptech.glide.manager.q$e$a */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                e.this.m31799e();
            }
        }

        /* renamed from: com.bumptech.glide.manager.q$e$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f26034d = eVar.m31797c();
                try {
                    e eVar2 = e.this;
                    eVar2.f26031a.registerReceiver(eVar2.f26036f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    e.this.f26035e = true;
                } catch (SecurityException unused) {
                    Log.isLoggable("ConnectivityMonitor", 5);
                    e.this.f26035e = false;
                }
            }
        }

        /* renamed from: com.bumptech.glide.manager.q$e$c */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (e.this.f26035e) {
                    e.this.f26035e = false;
                    e eVar = e.this;
                    eVar.f26031a.unregisterReceiver(eVar.f26036f);
                }
            }
        }

        /* renamed from: com.bumptech.glide.manager.q$e$d */
        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z11 = e.this.f26034d;
                e eVar = e.this;
                eVar.f26034d = eVar.m31797c();
                if (z11 != e.this.f26034d) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        boolean z12 = e.this.f26034d;
                    }
                    e eVar2 = e.this;
                    eVar2.m31798d(eVar2.f26034d);
                }
            }
        }

        /* renamed from: com.bumptech.glide.manager.q$e$e, reason: collision with other inner class name */
        public class RunnableC23686e implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ boolean f26041a;

            public RunnableC23686e(boolean z11) {
                this.f26041a = z11;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f26032b.mo31334a(this.f26041a);
            }
        }

        public e(Context context, AbstractC21940f.b bVar, InterfaceC8425b.a aVar) {
            this.f26031a = context.getApplicationContext();
            this.f26033c = bVar;
            this.f26032b = aVar;
        }

        @Override // com.bumptech.glide.manager.C8440q.c
        /* renamed from: a */
        public boolean mo31793a() {
            f26030g.execute(new b());
            return true;
        }

        @Override // com.bumptech.glide.manager.C8440q.c
        /* renamed from: b */
        public void mo31794b() {
            f26030g.execute(new c());
        }

        /* renamed from: c */
        public boolean m31797c() {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f26033c.get()).getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            } catch (RuntimeException unused) {
                Log.isLoggable("ConnectivityMonitor", 5);
                return true;
            }
        }

        /* renamed from: d */
        public void m31798d(boolean z11) {
            AbstractC21946l.m70077w(new RunnableC23686e(z11));
        }

        /* renamed from: e */
        public void m31799e() {
            f26030g.execute(new d());
        }
    }

    public C8440q(Context context) {
        AbstractC21940f.b bVarM70043a = AbstractC21940f.m70043a(new a(context));
        b bVar = new b();
        this.f26017a = Build.VERSION.SDK_INT >= 24 ? new d(bVarM70043a, bVar) : new e(context, bVarM70043a, bVar);
    }

    /* renamed from: a */
    public static C8440q m31787a(Context context) {
        if (f26016d == null) {
            synchronized (C8440q.class) {
                try {
                    if (f26016d == null) {
                        f26016d = new C8440q(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f26016d;
    }

    /* renamed from: b */
    public final void m31788b() {
        if (this.f26019c || this.f26018b.isEmpty()) {
            return;
        }
        this.f26019c = this.f26017a.mo31793a();
    }

    /* renamed from: c */
    public final void m31789c() {
        if (this.f26019c && this.f26018b.isEmpty()) {
            this.f26017a.mo31794b();
            this.f26019c = false;
        }
    }

    /* renamed from: d */
    public synchronized void m31790d(InterfaceC8425b.a aVar) {
        this.f26018b.add(aVar);
        m31788b();
    }

    /* renamed from: e */
    public synchronized void m31791e(InterfaceC8425b.a aVar) {
        this.f26018b.remove(aVar);
        m31789c();
    }
}
