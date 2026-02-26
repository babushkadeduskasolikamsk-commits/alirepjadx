package p767y2;

import android.os.Handler;
import android.os.Process;
import androidx.core.util.InterfaceC1607b;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: y2.d */
/* loaded from: classes3.dex */
public abstract class AbstractC23110d {

    /* renamed from: y2.d$a */
    public static class a implements ThreadFactory {

        /* renamed from: a */
        public String f68529a;

        /* renamed from: b */
        public int f68530b;

        /* renamed from: y2.d$a$a, reason: collision with other inner class name */
        public static class C23857a extends Thread {

            /* renamed from: a */
            public final int f68531a;

            public C23857a(Runnable runnable, String str, int i11) {
                super(runnable, str);
                this.f68531a = i11;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(this.f68531a);
                super.run();
            }
        }

        public a(String str, int i11) {
            this.f68529a = str;
            this.f68530b = i11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C23857a(runnable, this.f68529a, this.f68530b);
        }
    }

    /* renamed from: y2.d$b */
    public static class b implements Runnable {

        /* renamed from: a */
        public Callable f68532a;

        /* renamed from: b */
        public InterfaceC1607b f68533b;

        /* renamed from: c */
        public Handler f68534c;

        /* renamed from: y2.d$b$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC1607b f68535a;

            /* renamed from: b */
            public final /* synthetic */ Object f68536b;

            public a(InterfaceC1607b interfaceC1607b, Object obj) {
                this.f68535a = interfaceC1607b;
                this.f68536b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f68535a.accept(this.f68536b);
            }
        }

        public b(Handler handler, Callable callable, InterfaceC1607b interfaceC1607b) {
            this.f68532a = callable;
            this.f68533b = interfaceC1607b;
            this.f68534c = handler;
        }

        @Override // java.lang.Runnable
        public void run() throws Exception {
            Object objCall;
            try {
                objCall = this.f68532a.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f68534c.post(new a(this.f68533b, objCall));
        }
    }

    /* renamed from: a */
    public static ThreadPoolExecutor m73109a(String str, int i11, int i12) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i12, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i11));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* renamed from: b */
    public static void m73110b(Executor executor, Callable callable, InterfaceC1607b interfaceC1607b) {
        executor.execute(new b(AbstractC23107a.m73101a(), callable, interfaceC1607b));
    }

    /* renamed from: c */
    public static Object m73111c(ExecutorService executorService, Callable callable, int i11) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i11, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e11) {
            throw e11;
        } catch (ExecutionException e12) {
            throw new RuntimeException(e12);
        } catch (TimeoutException unused) {
            throw new InterruptedException(MtopJSBridge.MtopJSParam.TIMEOUT);
        }
    }
}
