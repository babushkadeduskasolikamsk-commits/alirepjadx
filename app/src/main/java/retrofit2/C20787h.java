package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import okhttp3.C19770y;
import p315j$.util.Objects;
import retrofit2.C20787h;
import retrofit2.InterfaceC20782c;

/* renamed from: retrofit2.h */
/* loaded from: classes6.dex */
public final class C20787h extends InterfaceC20782c.a {

    /* renamed from: a */
    public final Executor f61396a;

    /* renamed from: retrofit2.h$a */
    public class a implements InterfaceC20782c {

        /* renamed from: a */
        public final /* synthetic */ Type f61397a;

        /* renamed from: b */
        public final /* synthetic */ Executor f61398b;

        public a(Type type, Executor executor) {
            this.f61397a = type;
            this.f61398b = executor;
        }

        @Override // retrofit2.InterfaceC20782c
        /* renamed from: a */
        public Type mo66526a() {
            return this.f61397a;
        }

        @Override // retrofit2.InterfaceC20782c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC20781b mo66527b(InterfaceC20781b interfaceC20781b) {
            Executor executor = this.f61398b;
            return executor == null ? interfaceC20781b : new b(executor, interfaceC20781b);
        }
    }

    /* renamed from: retrofit2.h$b */
    public static final class b implements InterfaceC20781b {

        /* renamed from: a */
        public final Executor f61400a;

        /* renamed from: b */
        public final InterfaceC20781b f61401b;

        /* renamed from: retrofit2.h$b$a */
        public class a implements InterfaceC20783d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC20783d f61402a;

            public a(InterfaceC20783d interfaceC20783d) {
                this.f61402a = interfaceC20783d;
            }

            /* renamed from: d */
            public static /* synthetic */ void m66539d(a aVar, InterfaceC20783d interfaceC20783d, C20800u c20800u) {
                if (b.this.f61401b.mo66525t()) {
                    interfaceC20783d.mo46662a(b.this, new IOException("Canceled"));
                } else {
                    interfaceC20783d.mo46663b(b.this, c20800u);
                }
            }

            @Override // retrofit2.InterfaceC20783d
            /* renamed from: a */
            public void mo46662a(InterfaceC20781b interfaceC20781b, final Throwable th2) {
                Executor executor = b.this.f61400a;
                final InterfaceC20783d interfaceC20783d = this.f61402a;
                executor.execute(new Runnable() { // from class: retrofit2.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC20783d.mo46662a(C20787h.b.this, th2);
                    }
                });
            }

            @Override // retrofit2.InterfaceC20783d
            /* renamed from: b */
            public void mo46663b(InterfaceC20781b interfaceC20781b, final C20800u c20800u) {
                Executor executor = b.this.f61400a;
                final InterfaceC20783d interfaceC20783d = this.f61402a;
                executor.execute(new Runnable() { // from class: retrofit2.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20787h.b.a.m66539d(this.f61404a, interfaceC20783d, c20800u);
                    }
                });
            }
        }

        public b(Executor executor, InterfaceC20781b interfaceC20781b) {
            this.f61400a = executor;
            this.f61401b = interfaceC20781b;
        }

        @Override // retrofit2.InterfaceC20781b
        /* renamed from: b */
        public C19770y mo66523b() {
            return this.f61401b.mo66523b();
        }

        @Override // retrofit2.InterfaceC20781b
        public void cancel() {
            this.f61401b.cancel();
        }

        @Override // retrofit2.InterfaceC20781b
        /* renamed from: d0 */
        public void mo66524d0(InterfaceC20783d interfaceC20783d) {
            Objects.requireNonNull(interfaceC20783d, "callback == null");
            this.f61401b.mo66524d0(new a(interfaceC20783d));
        }

        @Override // retrofit2.InterfaceC20781b
        public C20800u execute() {
            return this.f61401b.execute();
        }

        @Override // retrofit2.InterfaceC20781b
        /* renamed from: t */
        public boolean mo66525t() {
            return this.f61401b.mo66525t();
        }

        @Override // retrofit2.InterfaceC20781b
        public InterfaceC20781b clone() {
            return new b(this.f61400a, this.f61401b.clone());
        }
    }

    public C20787h(Executor executor) {
        this.f61396a = executor;
    }

    @Override // retrofit2.InterfaceC20782c.a
    /* renamed from: a */
    public InterfaceC20782c mo66530a(Type type, Annotation[] annotationArr, C20801v c20801v) {
        if (InterfaceC20782c.a.m66529c(type) != InterfaceC20781b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(AbstractC20803x.m66629g(0, (ParameterizedType) type), AbstractC20803x.m66634l(annotationArr, SkipCallbackExecutor.class) ? null : this.f61396a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
