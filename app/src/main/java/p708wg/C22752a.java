package p708wg;

import com.aliexpress.aer.core.network.demo.C5187a;
import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14848a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: wg.a */
/* loaded from: classes4.dex */
public final class C22752a extends AbstractC14848a {

    /* renamed from: b */
    public final Task.Get f67605b = AbstractC20196j.m64677b(this);

    /* renamed from: c */
    public final Class f67606c = AbstractC22753b.class;

    /* renamed from: d */
    public final Configuration f67607d = new C5187a();

    /* renamed from: wg.a$a */
    public static final class a implements Function1 {

        /* renamed from: wg.a$a$a, reason: collision with other inner class name */
        public static final class C23850a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                return new Domain.Unknown("bored-api.appbrewery.com");
            }
        }

        /* renamed from: a */
        public final void m72400a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new C23850a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m72400a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: wg.a$b */
    public static final class b implements Function1 {

        /* renamed from: wg.a$b$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "random";
            }
        }

        /* renamed from: a */
        public final void m72402a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m72402a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C22752a() {
        m52098a(new b());
        m52098a(new a());
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Get getTask() {
        return this.f67605b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Configuration getConfiguration() {
        return this.f67607d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f67606c;
    }
}
