package androidx.paging;

import android.support.v4.media.AbstractC0272a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00028\u0000 \u0003*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"", "T", "Landroidx/paging/b;", "kotlin.jvm.PlatformType", "it", "", "invoke", "(Landroidx/paging/b;)Z", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
final class AsyncPagedListDiffer$removePagedListListener$1 extends Lambda implements Function1<InterfaceC2343b, Boolean> {
    final /* synthetic */ Function2 $callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncPagedListDiffer$removePagedListListener$1(Function2 function2) {
        super(1);
        this.$callback = function2;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final boolean invoke2(InterfaceC2343b interfaceC2343b) {
        return false;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC2343b interfaceC2343b) {
        AbstractC0272a.m854a(interfaceC2343b);
        return Boolean.valueOf(invoke2((InterfaceC2343b) null));
    }
}
