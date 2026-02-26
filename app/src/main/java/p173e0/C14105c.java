package p173e0;

import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p235g0.AbstractC14671l;

/* renamed from: e0.c */
/* loaded from: classes3.dex */
public class C14105c {

    /* renamed from: c */
    public static String f41687c = "WVThreadPool";

    /* renamed from: d */
    public static final int f41688d;

    /* renamed from: e */
    public static final int f41689e;

    /* renamed from: f */
    public static final int f41690f;

    /* renamed from: g */
    public static C14105c f41691g;

    /* renamed from: a */
    public ExecutorService f41692a = null;

    /* renamed from: b */
    public LinkedHashMap f41693b = new LinkedHashMap(f41689e - 1);

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f41688d = iAvailableProcessors;
        f41689e = iAvailableProcessors + 1;
        f41690f = (iAvailableProcessors * 2) + 1;
    }

    /* renamed from: d */
    public static C14105c m49823d() {
        if (f41691g == null) {
            synchronized (C14105c.class) {
                try {
                    if (f41691g == null) {
                        f41691g = new C14105c();
                    }
                } finally {
                }
            }
        }
        return f41691g;
    }

    /* renamed from: a */
    public void m49824a(Runnable runnable) {
        m49825b(runnable, null);
    }

    /* renamed from: b */
    public void m49825b(Runnable runnable, String str) {
        if (this.f41692a == null) {
            int i11 = f41689e;
            this.f41692a = new ThreadPoolExecutor(i11, f41690f, 500L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(i11));
        }
        if (runnable == null) {
            AbstractC14671l.m51739u(f41687c, "execute task is null.");
            return;
        }
        m49827e();
        if (TextUtils.isEmpty(str)) {
            this.f41692a.execute(runnable);
        } else if (this.f41693b.size() == 0 || this.f41693b.size() != f41689e - 1 || this.f41693b.containsKey(str)) {
            Future future = (Future) this.f41693b.put(str, this.f41692a.submit(runnable));
            if (future != null) {
                future.cancel(true);
            }
            AbstractC14671l.m51719a(f41687c, "overlap the same name task:[" + str + "]");
        } else {
            String str2 = (String) this.f41693b.keySet().toArray()[0];
            Future future2 = (Future) this.f41693b.remove(str2);
            if (future2 != null) {
                future2.cancel(true);
            }
            this.f41693b.put(str, this.f41692a.submit(runnable));
            AbstractC14671l.m51719a(f41687c, "remove first task:[" + str2 + "]");
        }
        AbstractC14671l.m51719a(f41687c, "activeTask count after:" + ((ThreadPoolExecutor) this.f41692a).getActiveCount());
    }

    /* renamed from: c */
    public ExecutorService m49826c() {
        if (this.f41692a == null) {
            int i11 = f41689e;
            this.f41692a = new ThreadPoolExecutor(i11, f41690f, 500L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(i11));
        }
        return this.f41692a;
    }

    /* renamed from: e */
    public final void m49827e() {
        if (this.f41693b.size() == 0) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(((ThreadPoolExecutor) this.f41692a).getActiveCount());
        for (Map.Entry entry : this.f41693b.entrySet()) {
            if (!((Future) entry.getValue()).isDone()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.f41693b.clear();
        this.f41693b.putAll(linkedHashMap);
    }
}
