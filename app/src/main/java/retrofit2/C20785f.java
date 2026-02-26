package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import retrofit2.InterfaceC20782c;

/* renamed from: retrofit2.f */
/* loaded from: classes6.dex */
public final class C20785f extends InterfaceC20782c.a {

    /* renamed from: a */
    public static final InterfaceC20782c.a f61388a = new C20785f();

    /* renamed from: retrofit2.f$a */
    public static final class a implements InterfaceC20782c {

        /* renamed from: a */
        public final Type f61389a;

        /* renamed from: retrofit2.f$a$a, reason: collision with other inner class name */
        public class C23820a implements InterfaceC20783d {

            /* renamed from: a */
            public final CompletableFuture f61390a;

            public C23820a(CompletableFuture completableFuture) {
                this.f61390a = completableFuture;
            }

            @Override // retrofit2.InterfaceC20783d
            /* renamed from: a */
            public void mo46662a(InterfaceC20781b interfaceC20781b, Throwable th2) {
                this.f61390a.completeExceptionally(th2);
            }

            @Override // retrofit2.InterfaceC20783d
            /* renamed from: b */
            public void mo46663b(InterfaceC20781b interfaceC20781b, C20800u c20800u) {
                if (c20800u.m66604f()) {
                    this.f61390a.complete(c20800u.m66600a());
                } else {
                    this.f61390a.completeExceptionally(new HttpException(c20800u));
                }
            }
        }

        public a(Type type) {
            this.f61389a = type;
        }

        @Override // retrofit2.InterfaceC20782c
        /* renamed from: a */
        public Type mo66526a() {
            return this.f61389a;
        }

        @Override // retrofit2.InterfaceC20782c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture mo66527b(InterfaceC20781b interfaceC20781b) {
            b bVar = new b(interfaceC20781b);
            interfaceC20781b.mo66524d0(new C23820a(bVar));
            return bVar;
        }
    }

    /* renamed from: retrofit2.f$b */
    public static final class b extends CompletableFuture {

        /* renamed from: a */
        public final InterfaceC20781b f61392a;

        public b(InterfaceC20781b interfaceC20781b) {
            this.f61392a = interfaceC20781b;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            if (z11) {
                this.f61392a.cancel();
            }
            return super.cancel(z11);
        }
    }

    /* renamed from: retrofit2.f$c */
    public static final class c implements InterfaceC20782c {

        /* renamed from: a */
        public final Type f61393a;

        /* renamed from: retrofit2.f$c$a */
        public class a implements InterfaceC20783d {

            /* renamed from: a */
            public final CompletableFuture f61394a;

            public a(CompletableFuture completableFuture) {
                this.f61394a = completableFuture;
            }

            @Override // retrofit2.InterfaceC20783d
            /* renamed from: a */
            public void mo46662a(InterfaceC20781b interfaceC20781b, Throwable th2) {
                this.f61394a.completeExceptionally(th2);
            }

            @Override // retrofit2.InterfaceC20783d
            /* renamed from: b */
            public void mo46663b(InterfaceC20781b interfaceC20781b, C20800u c20800u) {
                this.f61394a.complete(c20800u);
            }
        }

        public c(Type type) {
            this.f61393a = type;
        }

        @Override // retrofit2.InterfaceC20782c
        /* renamed from: a */
        public Type mo66526a() {
            return this.f61393a;
        }

        @Override // retrofit2.InterfaceC20782c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture mo66527b(InterfaceC20781b interfaceC20781b) {
            b bVar = new b(interfaceC20781b);
            interfaceC20781b.mo66524d0(new a(bVar));
            return bVar;
        }
    }

    @Override // retrofit2.InterfaceC20782c.a
    /* renamed from: a */
    public InterfaceC20782c mo66530a(Type type, Annotation[] annotationArr, C20801v c20801v) {
        if (InterfaceC20782c.a.m66529c(type) != C20784e.m66531a()) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeM66528b = InterfaceC20782c.a.m66528b(0, (ParameterizedType) type);
        if (InterfaceC20782c.a.m66529c(typeM66528b) != C20800u.class) {
            return new a(typeM66528b);
        }
        if (typeM66528b instanceof ParameterizedType) {
            return new c(InterfaceC20782c.a.m66528b(0, (ParameterizedType) typeM66528b));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
