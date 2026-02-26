package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.utility.C13262n;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.uc.webview.export.internal.setup.ae */
/* loaded from: classes5.dex */
public class C13152ae {

    /* renamed from: b */
    private static final String f39105b = "ae";

    /* renamed from: c */
    private static C13152ae f39106c;

    /* renamed from: a */
    protected ConcurrentHashMap<b, c> f39107a;

    /* renamed from: com.uc.webview.export.internal.setup.ae$a */
    public class a<V, T> implements Callable<V> {

        /* renamed from: a */
        ValueCallback<T> f39108a;

        /* renamed from: b */
        Callable<V> f39109b;

        public a(Callable<V> callable, ValueCallback<T> valueCallback) {
            this.f39108a = valueCallback;
            this.f39109b = callable;
        }

        @Override // java.util.concurrent.Callable
        public final V call() throws Exception {
            V vCall;
            UCSetupException uCSetupException = null;
            try {
                vCall = this.f39109b.call();
            } catch (UCSetupException e11) {
                vCall = null;
                uCSetupException = e11;
            } catch (Throwable th2) {
                UCSetupException uCSetupException2 = new UCSetupException(3003, th2);
                vCall = null;
                uCSetupException = uCSetupException2;
            }
            if (uCSetupException == null) {
                return vCall;
            }
            ValueCallback<T> valueCallback = this.f39108a;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(uCSetupException);
            }
            return (V) Integer.valueOf(e.f39134b);
        }
    }

    /* renamed from: com.uc.webview.export.internal.setup.ae$b */
    public enum b {
        SETUP_GLOBAL,
        CHECK_OLD_KERNEL,
        VERIFY_SDK_SHELL,
        VERIFY_CORE_JAR,
        LOAD_SDK_SHELL,
        CHECK_VERSION,
        CHECK_SO,
        CHECK_PAK,
        INIT_SDK_SETTINGS,
        SETUP_CORE_FACTORY,
        INIT_UCMOBILE_WEBKIT,
        SETUP_PRINT_LOG
    }

    /* renamed from: com.uc.webview.export.internal.setup.ae$c */
    public class c {

        /* renamed from: a */
        public b f39124a;

        /* renamed from: b */
        public int f39125b;

        /* renamed from: f */
        public ValueCallback<Object> f39129f;

        /* renamed from: e */
        public Future<?> f39128e = null;

        /* renamed from: c */
        public volatile int f39126c = f.f39136a;

        /* renamed from: d */
        public volatile Object f39127d = Integer.valueOf(e.f39133a);

        /* JADX WARN: Multi-variable type inference failed */
        public c(int i11, UCAsyncTask uCAsyncTask, Future<?> future) {
            this.f39125b = i11;
            this.f39124a = uCAsyncTask;
            this.f39129f = future;
        }

        public final String toString() {
            String string = this.f39124a.toString();
            Integer numValueOf = Integer.valueOf(this.f39125b);
            Integer numValueOf2 = Integer.valueOf(this.f39126c);
            Object obj = this.f39127d;
            Future<?> future = this.f39128e;
            return String.format("Task name: %s, policy: %d, status: %d, result: %s, future: %s", string, numValueOf, numValueOf2, obj, future != null ? future.toString() : "");
        }
    }

    /* renamed from: com.uc.webview.export.internal.setup.ae$d */
    public static class d {

        /* renamed from: a */
        public static int f39131a = 0;

        /* renamed from: b */
        public static int f39132b = 1;
    }

    /* renamed from: com.uc.webview.export.internal.setup.ae$e */
    public static class e {

        /* renamed from: a */
        public static int f39133a = -2;

        /* renamed from: b */
        public static int f39134b = -1;

        /* renamed from: c */
        public static int f39135c;
    }

    /* renamed from: com.uc.webview.export.internal.setup.ae$f */
    public static class f {

        /* renamed from: a */
        public static int f39136a = -1;

        /* renamed from: b */
        public static int f39137b = 1;

        /* renamed from: c */
        public static int f39138c = 2;
    }

    private C13152ae() {
        if (this.f39107a == null) {
            this.f39107a = new ConcurrentHashMap<>();
        }
    }

    /* renamed from: a */
    public static C13152ae m47002a() {
        if (f39106c == null) {
            synchronized (C13152ae.class) {
                try {
                    if (f39106c == null) {
                        f39106c = new C13152ae();
                    }
                } finally {
                }
            }
        }
        return f39106c;
    }

    /* renamed from: c */
    private c m47004c(Runnable runnable) {
        if (runnable == null) {
            return null;
        }
        for (Map.Entry<b, c> entry : this.f39107a.entrySet()) {
            if (entry.getValue().f39128e.equals(runnable)) {
                return entry.getValue();
            }
        }
        return null;
    }

    /* renamed from: b */
    public final void m47010b(Runnable runnable) {
        c cVarM47004c = m47004c(runnable);
        if (cVarM47004c != null) {
            try {
                cVarM47004c.f39126c = f.f39138c;
                cVarM47004c.f39127d = cVarM47004c.f39128e.get();
                ValueCallback<Object> valueCallback = cVarM47004c.f39129f;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(cVarM47004c);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m47006a(b bVar) {
        this.f39107a.remove(bVar);
    }

    /* renamed from: b */
    public final Object m47009b(b bVar) {
        c cVar = this.f39107a.get(bVar);
        if (cVar != null) {
            Integer num = (Integer) cVar.f39127d;
            if (num.intValue() == e.f39133a) {
                num = (Integer) m47003a(cVar);
            }
            if (num.equals(Integer.valueOf(e.f39135c))) {
                return num;
            }
            throw new UCSetupException(4032, String.format("task %s failed. result: %d", bVar.toString(), cVar.f39127d));
        }
        throw new UCSetupException(4033, String.format("没有找到%s任务", bVar.toString()));
    }

    /* renamed from: a */
    private static Object m47003a(c cVar) {
        try {
            return cVar.f39128e.get();
        } catch (Exception e11) {
            throw new UCSetupException(4032, e11);
        }
    }

    /* renamed from: a */
    public final void m47008a(b[] bVarArr) throws UCSetupException {
        for (int i11 = 0; i11 <= 0; i11++) {
            m47009b(bVarArr[0]);
        }
    }

    /* renamed from: a */
    public final void m47007a(Runnable runnable) {
        c cVarM47004c = m47004c(runnable);
        if (cVarM47004c != null) {
            try {
                cVarM47004c.f39126c = f.f39137b;
                ValueCallback<Object> valueCallback = cVarM47004c.f39129f;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(cVarM47004c);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final c m47005a(int i11, b bVar, Callable<?> callable, ValueCallback<Object> valueCallback) throws Exception {
        C13233b.m47169a(bVar.ordinal() + 400);
        c cVar = new c(i11, bVar, valueCallback);
        if ((i11 & d.f39132b) != 0) {
            try {
                cVar.f39126c = f.f39137b;
                callable.call();
                cVar.f39126c = f.f39138c;
                valueCallback.onReceiveValue(cVar);
                return null;
            } catch (Exception e11) {
                throw new UCSetupException(e11);
            }
        }
        cVar.f39128e = C13262n.m47366a(callable);
        this.f39107a.put(cVar.f39124a, cVar);
        return cVar;
    }
}
