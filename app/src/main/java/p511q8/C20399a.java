package p511q8;

import com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import p555rh.C20819c;
import ph.AbstractC20193g;
import ph.AbstractC20196j;

/* renamed from: q8.a */
/* loaded from: classes.dex */
public final class C20399a extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f60057d;

    /* renamed from: e */
    public final Class f60058e;

    /* renamed from: q8.a$a */
    public static final class a implements Function1 {

        /* renamed from: q8.a$a$a, reason: collision with other inner class name */
        public static final class C23814a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                return Domain.Mixer.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m65298a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new C23814a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m65298a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: q8.a$b */
    /* loaded from: classes4.dex */
    public static final class b implements Function1 {

        /* renamed from: q8.a$b$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                return Domain.Wapi.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m65300a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m65300a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: q8.a$c */
    public static final class c implements Function1 {

        /* renamed from: q8.a$c$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f60059a;

            public a(RequestBuilder requestBuilder) {
                this.f60059a = requestBuilder;
            }

            /* renamed from: a */
            public final void m65303a(C20819c options) {
                Intrinsics.checkNotNullParameter(options, "$this$options");
                this.f60059a.getOptionsStorage();
                Options options2 = Options.NO_REDIRECT;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m65303a((C20819c) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m65302a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.options(new a(configure));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m65302a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: q8.a$d */
    public static final class d implements Function1 {

        /* renamed from: q8.a$d$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/proxy/mobile-state/save";
            }
        }

        /* renamed from: a */
        public final void m65304a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m65304a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: q8.a$e */
    /* loaded from: classes4.dex */
    public static final class e implements Function1 {

        /* renamed from: q8.a$e$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "ug-service-mobilestate/state";
            }
        }

        /* renamed from: a */
        public final void m65306a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m65306a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C20399a(FirebaseMobileData body, String sid) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(sid, "sid");
        this.f60057d = AbstractC20196j.m64681f(this, body);
        this.f60058e = Unit.class;
        if (C17759a.m57818N()) {
            m52098a(new a());
            m52098a(new d());
        } else {
            m52098a(new b());
            m52098a(new e());
        }
        m52098a(new c());
        AbstractC20193g.m64669f(this, TuplesKt.m57998to("x-aer-sid", sid));
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f60057d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f60058e;
    }
}
