package gh;

import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5221d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p187eh.C14253c;
import p555rh.C20818b;
import ph.AbstractC20196j;

/* renamed from: gh.c */
/* loaded from: classes.dex */
public abstract class AbstractC14850c extends AbstractC14852e {

    /* renamed from: b */
    public final C14253c f43913b;

    /* renamed from: c */
    public final Task f43914c;

    /* renamed from: gh.c$a */
    public static final class a implements Function1 {

        /* renamed from: gh.c$a$a, reason: collision with other inner class name */
        public static final class C23720a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                return Domain.Mixer.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m52085a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new C23720a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m52085a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: gh.c$b */
    public static final class b implements Function1 {

        /* renamed from: gh.c$b$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f43915a;

            public a(RequestBuilder requestBuilder) {
                this.f43915a = requestBuilder;
            }

            /* renamed from: a */
            public final void m52088a(C20818b interceptors) {
                Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
                this.f43915a.getInterceptorStorage().m66667b(C5221d.f18102a);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m52088a((C20818b) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m52087a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.interceptors(new a(configure));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m52087a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: gh.c$c */
    public static final class c implements Function1 {

        /* renamed from: gh.c$c$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-jsonapi";
            }
        }

        /* renamed from: a */
        public final void m52089a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m52089a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public AbstractC14850c() {
        super(null);
        this.f43913b = C14253c.f42083a;
        this.f43914c = AbstractC20196j.m64677b(this);
        m52098a(new a());
        m52098a(new c());
        m52098a(new b());
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public /* bridge */ /* synthetic */ Configuration getConfiguration() {
        return this.f43913b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Task getTask() {
        return this.f43914c;
    }
}
