package com.p125uc.webview.export.internal.setup;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Reflection;
import com.p125uc.webview.export.cyclone.UCLogger;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.UCAsyncTask;
import com.p125uc.webview.export.internal.utility.Log;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentLinkedQueue;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class UCAsyncTask<RETURN_TYPE extends UCAsyncTask, CALLBACK_TYPE extends UCAsyncTask> implements Runnable {

    /* renamed from: p */
    private static final Boolean f39064p = Boolean.FALSE;

    /* renamed from: a */
    private UCAsyncTask f39065a;

    /* renamed from: b */
    private ConcurrentLinkedQueue<UCAsyncTask> f39066b;

    /* renamed from: c */
    private int f39067c;

    /* renamed from: d */
    private final Object f39068d;

    /* renamed from: e */
    private final Integer f39069e;

    /* renamed from: f */
    private final Boolean f39070f;

    /* renamed from: g */
    private boolean f39071g;

    /* renamed from: h */
    private boolean f39072h;

    /* renamed from: i */
    private final C13191bq f39073i;

    /* renamed from: j */
    private HandlerThread f39074j;

    /* renamed from: k */
    private Looper f39075k;

    /* renamed from: l */
    private Handler f39076l;

    /* renamed from: m */
    private String f39077m;
    public ConcurrentHashMap<String, ValueCallback<CALLBACK_TYPE>> mCallbacks;
    protected UCSetupException mException;
    protected UCSetupException mExtraException;
    protected boolean mHasStarted;
    protected int mPercent;

    /* renamed from: n */
    private long f39078n;

    /* renamed from: o */
    private Runnable f39079o;

    /* renamed from: q */
    private Vector<Pair<String, Pair<Long, Long>>> f39080q;

    /* renamed from: com.uc.webview.export.internal.setup.UCAsyncTask$a */
    public class C13144a<CB_TYPE extends UCAsyncTask<CB_TYPE, CB_TYPE>> implements ValueCallback<CB_TYPE> {
        public C13144a() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Object obj) {
            UCAsyncTask.this.callback(((UCAsyncTask) obj).getEvent());
        }
    }

    /* renamed from: com.uc.webview.export.internal.setup.UCAsyncTask$b */
    public class C13145b<CB_TYPE extends UCAsyncTask<CB_TYPE, CB_TYPE>> implements ValueCallback<CB_TYPE> {
        public C13145b() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Object obj) {
            UCAsyncTask.this.stop();
        }
    }

    public UCAsyncTask(Integer num) {
        this(num, Boolean.TRUE);
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m46985c(UCAsyncTask uCAsyncTask) {
        uCAsyncTask.f39071g = false;
        return false;
    }

    /* renamed from: e */
    public static /* synthetic */ int m46988e(UCAsyncTask uCAsyncTask) {
        int i11 = uCAsyncTask.f39067c + 1;
        uCAsyncTask.f39067c = i11;
        return i11;
    }

    /* renamed from: f */
    public static /* synthetic */ int m46989f(UCAsyncTask uCAsyncTask) {
        ConcurrentLinkedQueue<UCAsyncTask> concurrentLinkedQueue = uCAsyncTask.f39066b;
        if (concurrentLinkedQueue == null) {
            return 1;
        }
        return concurrentLinkedQueue.size() + uCAsyncTask.f39067c;
    }

    /* renamed from: h */
    public static /* synthetic */ long m46991h(UCAsyncTask uCAsyncTask) {
        uCAsyncTask.f39078n = 0L;
        return 0L;
    }

    /* renamed from: j */
    public static /* synthetic */ void m46993j(UCAsyncTask uCAsyncTask) {
        ConcurrentLinkedQueue<UCAsyncTask> concurrentLinkedQueue = uCAsyncTask.f39066b;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        Log.m47241d("UCAsyncTask", "clearSubTasks");
    }

    /* renamed from: n */
    public static /* synthetic */ void m46997n(UCAsyncTask uCAsyncTask) {
        uCAsyncTask.f39066b = null;
        Log.m47245i("UCAsyncTask", "cleanThread mLooper " + uCAsyncTask.f39075k);
        Looper looper = uCAsyncTask.f39075k;
        if (looper != null) {
            looper.quit();
            uCAsyncTask.f39075k = null;
        }
        uCAsyncTask.f39076l = null;
        HandlerThread handlerThread = uCAsyncTask.f39074j;
        if (handlerThread != null) {
            handlerThread.quit();
            uCAsyncTask.f39074j = null;
        }
        Log.m47241d("UCAsyncTask", "cleanThread");
    }

    public void callback(String str) {
        UCLogger uCLoggerCreate;
        UCLogger uCLoggerCreate2;
        StringBuilder sb2;
        String string;
        this.f39077m = str;
        try {
            UCSetupException exception = getException();
            if (!UCCore.EVENT_STAT.equals(str) && (uCLoggerCreate2 = UCLogger.create("d", "UCAsyncTask")) != null) {
                if (!"cost".equals(str)) {
                    sb2 = new StringBuilder("callback: ");
                    sb2.append(m46982a(m46978a()));
                    sb2.append(getClass().getSimpleName());
                    sb2.append(".");
                    sb2.append(str);
                    sb2.append(" ");
                    sb2.append(UCCore.EVENT_PROGRESS.equals(str) ? Integer.valueOf(getPercent()) : "");
                    string = (!UCCore.EVENT_EXCEPTION.equals(str) || exception == null) ? "" : exception.toString();
                } else if (f39064p.booleanValue()) {
                    Pair<String, Pair<Long, Long>> pairLastElement = this.f39080q.lastElement();
                    sb2 = new StringBuilder("callback: ");
                    sb2.append(m46982a(m46978a()));
                    sb2.append(getClass().getSimpleName());
                    sb2.append(".");
                    sb2.append(str);
                    sb2.append(" cost:");
                    sb2.append(String.format("%5s", ((Pair) pairLastElement.second).first));
                    sb2.append(" cost_cpu:");
                    sb2.append(String.format("%5s", ((Pair) pairLastElement.second).second));
                    sb2.append(" task:");
                    string = (String) pairLastElement.first;
                }
                sb2.append(string);
                uCLoggerCreate2.print(sb2.toString(), new Throwable[0]);
            }
            if (UCCore.EVENT_EXCEPTION.equals(str) && (this instanceof UCSetupTask) && exception != null && (uCLoggerCreate = UCLogger.create("e", "UCAsyncTask")) != null) {
                uCLoggerCreate.print("callback: exception: ", exception);
                if (exception != exception.getRootCause()) {
                    uCLoggerCreate.print("callback: rootCause: ", exception.getRootCause());
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        ValueCallback<CALLBACK_TYPE> callback = getCallback(str);
        if (callback instanceof WeakReference) {
            callback = (ValueCallback<CALLBACK_TYPE>) ((WeakReference) callback).get();
        }
        if (callback instanceof ValueCallback) {
            try {
                ((ValueCallback) callback).onReceiveValue(this);
            } catch (Throwable th3) {
                android.util.Log.e("UCAsyncTask", "callback exception", th3);
            }
        }
    }

    public final ValueCallback<CALLBACK_TYPE> getCallback(String str) {
        ConcurrentHashMap<String, ValueCallback<CALLBACK_TYPE>> concurrentHashMap = this.mCallbacks;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get(str);
    }

    public final Vector<Pair<String, Pair<Long, Long>>> getCosts() {
        return this.f39080q;
    }

    public final String getEvent() {
        return this.f39077m;
    }

    @Reflection
    public UCSetupException getException() {
        return this.mException;
    }

    @Reflection
    public UCSetupException getExtraException() {
        return this.mExtraException;
    }

    public UCAsyncTask getParent() {
        return this.f39065a;
    }

    public int getPercent() {
        return this.mPercent;
    }

    public final int getPriority() {
        return this.f39069e.intValue();
    }

    public boolean inThread() {
        return Thread.currentThread() == this.f39074j;
    }

    public boolean isPaused() {
        boolean zM47075a;
        UCAsyncTask uCAsyncTaskM46983b = m46983b();
        synchronized (uCAsyncTaskM46983b.f39073i) {
            zM47075a = uCAsyncTaskM46983b.f39073i.m47075a();
        }
        return zM47075a;
    }

    public boolean isStopped() {
        boolean z11;
        synchronized (this.f39073i) {
            z11 = this.f39072h;
        }
        return z11;
    }

    public RETURN_TYPE onEvent(String str, ValueCallback<CALLBACK_TYPE> valueCallback) {
        if (str != null) {
            if (this.mCallbacks == null) {
                synchronized (this) {
                    try {
                        if (this.mCallbacks == null) {
                            this.mCallbacks = new ConcurrentHashMap<>();
                        }
                    } finally {
                    }
                }
            }
            if (valueCallback == null) {
                this.mCallbacks.remove(str);
                return this;
            }
            this.mCallbacks.put(str, valueCallback);
        }
        return this;
    }

    public RETURN_TYPE pause() {
        UCAsyncTask uCAsyncTaskM46983b = m46983b();
        synchronized (uCAsyncTaskM46983b.f39073i) {
            try {
                if (!uCAsyncTaskM46983b.f39073i.m47075a()) {
                    uCAsyncTaskM46983b.f39071g = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public final RETURN_TYPE post(UCAsyncTask uCAsyncTask) {
        if (uCAsyncTask.f39065a != this) {
            throw new RuntimeException("Please use \"new UCAsyncTask(parentTask).start()\" instead of \"post(new UCAsyncTask())\" to add sub task.");
        }
        synchronized (this.f39068d) {
            try {
                if (this.f39066b == null) {
                    this.f39066b = new ConcurrentLinkedQueue<>();
                }
                this.f39066b.add(uCAsyncTask);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public RETURN_TYPE resume() {
        UCAsyncTask uCAsyncTaskM46983b = m46983b();
        synchronized (uCAsyncTaskM46983b.f39073i) {
            try {
                uCAsyncTaskM46983b.f39071g = false;
                if (uCAsyncTaskM46983b.f39073i.m47075a()) {
                    uCAsyncTaskM46983b.f39073i.m47074a(0, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.f39079o;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final RETURN_TYPE setCallbacks(ConcurrentHashMap<String, ValueCallback<CALLBACK_TYPE>> concurrentHashMap) {
        for (Map.Entry<String, ValueCallback<CALLBACK_TYPE>> entry : concurrentHashMap.entrySet()) {
            onEvent(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public void setException(UCSetupException uCSetupException) {
        this.mException = uCSetupException;
    }

    public void setExtraException(UCSetupException uCSetupException) {
        this.mExtraException = uCSetupException;
    }

    public final RETURN_TYPE setParent(UCAsyncTask uCAsyncTask) {
        this.f39065a = uCAsyncTask;
        return this;
    }

    public final void setPriority(int i11) throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(i11);
    }

    public RETURN_TYPE start() {
        HandlerThreadC13193bs handlerThreadC13193bs;
        synchronized (this.f39068d) {
            try {
                if (!this.mHasStarted || (this.f39065a == null && this.f39074j == null)) {
                    this.mHasStarted = true;
                    UCAsyncTask uCAsyncTask = this.f39065a;
                    if (uCAsyncTask != null) {
                        uCAsyncTask.post(this);
                    } else if (this.f39074j == null) {
                        C13233b.m47169a(225);
                        if (Looper.myLooper() == Looper.getMainLooper() || this.f39070f.booleanValue()) {
                            Log.m47245i("UCAsyncTask", "createThreadIfNeed Looper.myLooper() == Looper.getMainLooper ");
                            handlerThreadC13193bs = new HandlerThreadC13193bs(this, "UCAsyncTask_" + hashCode(), this.f39069e.intValue());
                        } else {
                            Log.m47245i("UCAsyncTask", "createThreadIfNeed myLooper " + Looper.myLooper());
                            if (Looper.myLooper() == null) {
                                Looper.prepare();
                                this.f39075k = Looper.myLooper();
                                Log.m47245i("UCAsyncTask", "createThreadIfNeed new myLooper " + this.f39075k);
                                m46979a(this.f39075k);
                                Looper.loop();
                                Log.m47245i("UCAsyncTask", "createThreadIfNeed Looper.loop after");
                            } else {
                                m46979a(Looper.myLooper());
                            }
                            handlerThreadC13193bs = null;
                        }
                        this.f39074j = handlerThreadC13193bs;
                        if (handlerThreadC13193bs != null) {
                            handlerThreadC13193bs.start();
                        }
                    } else {
                        C13233b.m47169a(225);
                        HandlerThread handlerThread = this.f39074j;
                        if (handlerThread != null) {
                            handlerThread.start();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public RETURN_TYPE stop() {
        synchronized (this.f39073i) {
            resume();
            this.f39072h = true;
        }
        return this;
    }

    public UCAsyncTask(Integer num, Boolean bool) {
        this.f39067c = 0;
        this.f39068d = new Object();
        this.f39071g = false;
        this.f39072h = false;
        this.f39073i = new C13191bq();
        this.f39078n = 0L;
        this.mHasStarted = false;
        this.f39080q = f39064p.booleanValue() ? new Vector<>() : null;
        this.f39069e = num;
        this.f39070f = bool;
    }

    /* renamed from: b */
    private UCAsyncTask m46983b() {
        UCAsyncTask<RETURN_TYPE, CALLBACK_TYPE> parent = this;
        while (parent.getParent() != null) {
            parent = parent.getParent();
        }
        return parent;
    }

    /* renamed from: a */
    private int m46978a() {
        int i11 = 0;
        for (UCAsyncTask parent = getParent(); parent != null; parent = parent.getParent()) {
            i11++;
        }
        return i11;
    }

    /* renamed from: a */
    private static String m46982a(int i11) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i12 = i11 - 1;
            if (i11 > 0) {
                sb2.append("    ");
                i11 = i12;
            } else {
                return sb2.toString();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Handler m46979a(Looper looper) {
        C13233b.m47169a(506);
        HandlerC13192br handlerC13192br = new HandlerC13192br(this, looper);
        this.f39076l = handlerC13192br;
        handlerC13192br.post(this);
        C13233b.m47169a(507);
        return this.f39076l;
    }

    public UCAsyncTask(Runnable runnable) {
        this((Integer) 0);
        this.f39079o = runnable;
    }

    public UCAsyncTask(UCAsyncTask uCAsyncTask) {
        this((Runnable) null);
        setParent(uCAsyncTask);
    }

    public final RETURN_TYPE start(long j11) {
        this.f39078n = j11;
        return (RETURN_TYPE) start();
    }
}
