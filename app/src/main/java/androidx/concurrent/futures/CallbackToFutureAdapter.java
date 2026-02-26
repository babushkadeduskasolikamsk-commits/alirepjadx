package androidx.concurrent.futures;

import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public abstract class CallbackToFutureAdapter {

    public static final class FutureGarbageCollectedException extends Throwable {
        public FutureGarbageCollectedException(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: androidx.concurrent.futures.CallbackToFutureAdapter$a */
    public static final class C1421a {

        /* renamed from: a */
        public Object f4869a;

        /* renamed from: b */
        public C1423c f4870b;

        /* renamed from: c */
        public C1426b f4871c = C1426b.m5640w();

        /* renamed from: d */
        public boolean f4872d;

        /* renamed from: a */
        public void m5630a(Runnable runnable, Executor executor) {
            C1426b c1426b = this.f4871c;
            if (c1426b != null) {
                c1426b.mo5612b(runnable, executor);
            }
        }

        /* renamed from: b */
        public void m5631b() {
            this.f4869a = null;
            this.f4870b = null;
            this.f4871c.mo5618s(null);
        }

        /* renamed from: c */
        public boolean m5632c(Object obj) {
            this.f4872d = true;
            C1423c c1423c = this.f4870b;
            boolean z11 = c1423c != null && c1423c.m5637c(obj);
            if (z11) {
                m5634e();
            }
            return z11;
        }

        /* renamed from: d */
        public boolean m5633d() {
            this.f4872d = true;
            C1423c c1423c = this.f4870b;
            boolean z11 = c1423c != null && c1423c.m5636a(true);
            if (z11) {
                m5634e();
            }
            return z11;
        }

        /* renamed from: e */
        public final void m5634e() {
            this.f4869a = null;
            this.f4870b = null;
            this.f4871c = null;
        }

        /* renamed from: f */
        public boolean m5635f(Throwable th2) {
            this.f4872d = true;
            C1423c c1423c = this.f4870b;
            boolean z11 = c1423c != null && c1423c.m5638d(th2);
            if (z11) {
                m5634e();
            }
            return z11;
        }

        public void finalize() {
            C1426b c1426b;
            C1423c c1423c = this.f4870b;
            if (c1423c != null && !c1423c.isDone()) {
                c1423c.m5638d(new FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f4869a));
            }
            if (this.f4872d || (c1426b = this.f4871c) == null) {
                return;
            }
            c1426b.mo5618s(null);
        }
    }

    /* renamed from: androidx.concurrent.futures.CallbackToFutureAdapter$b */
    public interface InterfaceC1422b {
        /* renamed from: a */
        Object mo2729a(C1421a c1421a);
    }

    /* renamed from: androidx.concurrent.futures.CallbackToFutureAdapter$c */
    public static final class C1423c implements InterfaceFutureC11769o {

        /* renamed from: a */
        public final WeakReference f4873a;

        /* renamed from: b */
        public final AbstractResolvableFuture f4874b = new a();

        /* renamed from: androidx.concurrent.futures.CallbackToFutureAdapter$c$a */
        public class a extends AbstractResolvableFuture {
            public a() {
            }

            @Override // androidx.concurrent.futures.AbstractResolvableFuture
            /* renamed from: p */
            public String mo5616p() {
                C1421a c1421a = (C1421a) C1423c.this.f4873a.get();
                if (c1421a == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + c1421a.f4869a + "]";
            }
        }

        public C1423c(C1421a c1421a) {
            this.f4873a = new WeakReference(c1421a);
        }

        /* renamed from: a */
        public boolean m5636a(boolean z11) {
            return this.f4874b.cancel(z11);
        }

        @Override // com.google.common.util.concurrent.InterfaceFutureC11769o
        /* renamed from: b */
        public void mo5612b(Runnable runnable, Executor executor) {
            this.f4874b.mo5612b(runnable, executor);
        }

        /* renamed from: c */
        public boolean m5637c(Object obj) {
            return this.f4874b.mo5618s(obj);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            C1421a c1421a = (C1421a) this.f4873a.get();
            boolean zCancel = this.f4874b.cancel(z11);
            if (zCancel && c1421a != null) {
                c1421a.m5631b();
            }
            return zCancel;
        }

        /* renamed from: d */
        public boolean m5638d(Throwable th2) {
            return this.f4874b.mo5619t(th2);
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f4874b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f4874b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f4874b.isDone();
        }

        public String toString() {
            return this.f4874b.toString();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j11, TimeUnit timeUnit) {
            return this.f4874b.get(j11, timeUnit);
        }
    }

    /* renamed from: a */
    public static InterfaceFutureC11769o m5629a(InterfaceC1422b interfaceC1422b) {
        C1421a c1421a = new C1421a();
        C1423c c1423c = new C1423c(c1421a);
        c1421a.f4870b = c1423c;
        c1421a.f4869a = interfaceC1422b.getClass();
        try {
            Object objMo2729a = interfaceC1422b.mo2729a(c1421a);
            if (objMo2729a == null) {
                return c1423c;
            }
            c1421a.f4869a = objMo2729a;
            return c1423c;
        } catch (Exception e11) {
            c1423c.m5638d(e11);
            return c1423c;
        }
    }
}
