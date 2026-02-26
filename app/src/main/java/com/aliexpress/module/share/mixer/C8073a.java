package com.aliexpress.module.share.mixer;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: com.aliexpress.module.share.mixer.a */
/* loaded from: classes4.dex */
public final class C8073a extends AbstractC14850c {

    /* renamed from: d */
    public final Class f24846d;

    /* renamed from: e */
    public final Task.Post f24847e;

    /* renamed from: com.aliexpress.module.share.mixer.a$a */
    public static final class a implements Function1 {

        /* renamed from: com.aliexpress.module.share.mixer.a$a$a, reason: collision with other inner class name */
        public static final class C23677a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "social/sharing/v1/sharing-content";
            }
        }

        /* renamed from: a */
        public final void m30327a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23677a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m30327a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C8073a(MixerShareContentBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f24846d = GetShareContentResponse.class;
        this.f24847e = AbstractC20196j.m64681f(this, body);
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f24847e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f24846d;
    }
}
