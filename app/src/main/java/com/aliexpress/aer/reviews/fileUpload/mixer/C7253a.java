package com.aliexpress.aer.reviews.fileUpload.mixer;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;
import ph.C20195i;

/* renamed from: com.aliexpress.aer.reviews.fileUpload.mixer.a */
/* loaded from: classes4.dex */
public final class C7253a extends AbstractC14850c {

    /* renamed from: d */
    public final Class f22712d;

    /* renamed from: e */
    public final Task.Post f22713e;

    /* renamed from: com.aliexpress.aer.reviews.fileUpload.mixer.a$a */
    public static final class a implements Function1 {

        /* renamed from: com.aliexpress.aer.reviews.fileUpload.mixer.a$a$a, reason: collision with other inner class name */
        public static final class C23664a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "review-media/v1/image/upload";
            }
        }

        /* renamed from: a */
        public final void m27580a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23664a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m27580a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C7253a(AbstractC19771z body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f22712d = MixerFileUploadResult.class;
        new C20195i();
        this.f22713e = new Task.Post(new DataType.RequestBody(body));
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f22713e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f22712d;
    }
}
