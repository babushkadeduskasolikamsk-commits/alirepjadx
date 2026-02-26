package ge0;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ge0.b */
/* loaded from: classes3.dex */
public final class C14820b extends AbstractC14819a {

    /* renamed from: a */
    public final String f43802a;

    /* renamed from: b */
    public final Map f43803b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14820b(String data, Map headers) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f43802a = data;
        this.f43803b = headers;
    }

    /* renamed from: a */
    public final String m52019a() {
        return this.f43802a;
    }

    /* renamed from: b */
    public final Map m52020b() {
        return this.f43803b;
    }
}
