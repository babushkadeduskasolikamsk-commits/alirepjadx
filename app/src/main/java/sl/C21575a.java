package sl;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.module.reviews.gallery.data.pojo.MediaPaginationResult;
import com.aliexpress.aer.module.reviews.gallery.data.request.RequestBody;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: sl.a */
/* loaded from: classes4.dex */
public final class C21575a extends AbstractC14850c {

    /* renamed from: d */
    public final Class f63900d;

    /* renamed from: e */
    public final Task.Post f63901e;

    /* renamed from: sl.a$a */
    public static final class a implements Function1 {

        /* renamed from: sl.a$a$a, reason: collision with other inner class name */
        public static final class C23829a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "review/v1x3/mobile/product/gallery";
            }
        }

        /* renamed from: a */
        public final void m69204a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23829a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m69204a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C21575a(RequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f63900d = MediaPaginationResult.class;
        this.f63901e = AbstractC20196j.m64681f(this, body);
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f63901e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f63900d;
    }
}
