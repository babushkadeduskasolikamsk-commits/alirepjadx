package com.aliexpress.aer.core.network.shared.interceptors.fresh.abid;

import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5220c;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5221d;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.C5216b;
import gh.AbstractC14848a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p187eh.C14251a;
import p555rh.C20818b;
import p555rh.C20819c;
import ph.AbstractC20196j;

/* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.b */
/* loaded from: classes.dex */
public final class C5216b extends AbstractC14848a {

    /* renamed from: b */
    public final Task.Get f18086b = AbstractC20196j.m64677b(this);

    /* renamed from: c */
    public final Class f18087c = Unit.class;

    /* renamed from: d */
    public final Configuration f18088d = new a();

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.b$a */
    public static final class a extends C14251a {

        /* renamed from: e */
        public final String f18089e = "AbIdRequest";

        public a() {
            interceptors(new Function1() { // from class: com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C5216b.a.m21282b((C20818b) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static final Unit m21282b(C20818b interceptors) {
            Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
            interceptors.m66667b(C5220c.f18101a);
            interceptors.m66667b(C5221d.f18102a);
            return Unit.INSTANCE;
        }

        @Override // p187eh.C14251a, com.aliexpress.aer.core.network.model.request.Configuration
        public String getKey() {
            return this.f18089e;
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.b$b */
    public static final class b implements Function1 {

        /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.b$b$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                return Domain.Mixer.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m21283a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21283a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.b$c */
    public static final class c implements Function1 {

        /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.b$c$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f18090a;

            public a(RequestBuilder requestBuilder) {
                this.f18090a = requestBuilder;
            }

            /* renamed from: a */
            public final void m21286a(C20819c options) {
                Intrinsics.checkNotNullParameter(options, "$this$options");
                this.f18090a.getOptionsStorage().m66669b(Options.UNIQUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21286a((C20819c) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m21285a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.options(new a(configure));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21285a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.b$d */
    public static final class d implements Function1 {

        /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.b$d$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/public/v1/abid";
            }
        }

        /* renamed from: a */
        public final void m21287a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21287a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C5216b() {
        m52098a(new b());
        m52098a(new d());
        m52098a(new c());
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Get getTask() {
        return this.f18086b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Configuration getConfiguration() {
        return this.f18088d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f18087c;
    }
}
