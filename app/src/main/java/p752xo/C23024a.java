package p752xo;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;
import p788yo.AbstractC23251a;
import ph.C20195i;

/* renamed from: xo.a */
/* loaded from: classes4.dex */
public final class C23024a extends AbstractC14850c {

    /* renamed from: d */
    public final Class f68334d = AbstractC23251a.class;

    /* renamed from: e */
    public final Task.Post f68335e;

    /* renamed from: xo.a$a */
    public static final class a implements Function1 {

        /* renamed from: xo.a$a$a, reason: collision with other inner class name */
        public static final class C23856a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "v2/cart/count";
            }
        }

        /* renamed from: a */
        public final void m72927a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23856a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m72927a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C23024a() {
        new C20195i();
        this.f68335e = new Task.Post(new DataType.RequestBody(AbstractC19771z.a.m63680i(AbstractC19771z.Companion, "", null, 1, null)));
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f68335e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f68334d;
    }
}
