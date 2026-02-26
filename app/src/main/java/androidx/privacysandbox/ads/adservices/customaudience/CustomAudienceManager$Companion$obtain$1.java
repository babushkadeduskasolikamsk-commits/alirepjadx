package androidx.privacysandbox.ads.adservices.customaudience;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Landroid/content/Context;", "it", "Landroidx/privacysandbox/ads/adservices/customaudience/b;", "invoke", "(Landroid/content/Context;)Landroidx/privacysandbox/ads/adservices/customaudience/b;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
/* loaded from: classes3.dex */
final class CustomAudienceManager$Companion$obtain$1 extends Lambda implements Function1<Context, C2474b> {
    final /* synthetic */ Context $context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomAudienceManager$Companion$obtain$1(Context context) {
        super(1);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final C2474b invoke(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new C2474b(this.$context);
    }
}
