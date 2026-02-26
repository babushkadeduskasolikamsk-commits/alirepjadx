package androidx.datastore;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okio.C19778c0;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"T", "Lokio/c0;", "invoke", "()Lokio/c0;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
/* loaded from: classes3.dex */
final class DataStoreSingletonDelegate$getValue$1$1 extends Lambda implements Function0<C19778c0> {
    final /* synthetic */ Context $applicationContext;
    final /* synthetic */ AbstractC1738b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreSingletonDelegate$getValue$1$1(Context context, AbstractC1738b abstractC1738b) {
        super(0);
        this.$applicationContext = context;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final C19778c0 invoke() {
        C19778c0.a aVar = C19778c0.f58428b;
        Context applicationContext = this.$applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        String absolutePath = AbstractC1737a.m7914a(applicationContext, AbstractC1738b.m7915a(null)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "applicationContext.dataS…le(fileName).absolutePath");
        return C19778c0.a.m63770e(aVar, absolutePath, false, 1, null);
    }
}
