package io.appmetrica.analytics.networktasks.internal;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import io.appmetrica.analytics.networktasks.impl.C16810d;
import io.appmetrica.analytics.networktasks.impl.C16812f;
import io.appmetrica.analytics.networktasks.impl.C16813g;
import io.appmetrica.analytics.networktasks.impl.RunnableC16814h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes6.dex */
public class NetworkCore extends InterruptionSafeThread {

    /* renamed from: a */
    private final LinkedBlockingQueue f49099a;

    /* renamed from: b */
    private final Object f49100b;

    /* renamed from: c */
    private final Object f49101c;

    /* renamed from: d */
    private volatile C16810d f49102d;

    /* renamed from: e */
    private final C16813g f49103e;

    public NetworkCore() {
        this(new C16813g());
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        NetworkTask networkTask = null;
        while (isRunning()) {
            try {
                synchronized (this.f49101c) {
                }
                this.f49102d = (C16810d) this.f49099a.take();
                networkTask = this.f49102d.f49069a;
                Executor executor = networkTask.getExecutor();
                this.f49103e.getClass();
                executor.execute(new RunnableC16814h(networkTask, this, new C16812f()));
                synchronized (this.f49101c) {
                    this.f49102d = null;
                    networkTask.onTaskFinished();
                    networkTask.onTaskRemoved();
                }
            } catch (InterruptedException unused) {
                synchronized (this.f49101c) {
                    try {
                        this.f49102d = null;
                        if (networkTask != null) {
                            networkTask.onTaskFinished();
                            networkTask.onTaskRemoved();
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                synchronized (this.f49101c) {
                    try {
                        this.f49102d = null;
                        if (networkTask != null) {
                            networkTask.onTaskFinished();
                            networkTask.onTaskRemoved();
                        }
                        throw th2;
                    } finally {
                    }
                }
            }
        }
    }

    public void startTask(NetworkTask networkTask) {
        synchronized (this.f49100b) {
            try {
                C16810d c16810d = new C16810d(networkTask);
                if (isRunning() && !this.f49099a.contains(c16810d) && !c16810d.equals(this.f49102d) && networkTask.onTaskAdded()) {
                    this.f49099a.offer(c16810d);
                }
            } finally {
            }
        }
    }

    public void stopTasks() {
        synchronized (this.f49101c) {
            try {
                C16810d c16810d = this.f49102d;
                if (c16810d != null) {
                    c16810d.f49069a.onTaskRemoved();
                }
                ArrayList arrayList = new ArrayList(this.f49099a.size());
                this.f49099a.drainTo(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C16810d) it.next()).f49069a.onTaskRemoved();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public NetworkCore(C16813g c16813g) {
        this.f49099a = new LinkedBlockingQueue();
        this.f49100b = new Object();
        this.f49101c = new Object();
        this.f49103e = c16813g;
    }
}
