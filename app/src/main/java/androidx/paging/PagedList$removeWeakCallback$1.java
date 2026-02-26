package androidx.paging;

import android.support.v4.media.AbstractC0272a;
import androidx.paging.PagedList;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"", "T", "Ljava/lang/ref/WeakReference;", "Landroidx/paging/PagedList$b;", "it", "", "invoke", "(Ljava/lang/ref/WeakReference;)Z", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
final class PagedList$removeWeakCallback$1 extends Lambda implements Function1<WeakReference<PagedList.AbstractC2320b>, Boolean> {
    final /* synthetic */ PagedList.AbstractC2320b $callback;

    public PagedList$removeWeakCallback$1(PagedList.AbstractC2320b abstractC2320b) {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(WeakReference<PagedList.AbstractC2320b> weakReference) {
        return Boolean.valueOf(invoke2(weakReference));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final boolean invoke2(@NotNull WeakReference<PagedList.AbstractC2320b> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.get() == null) {
            return true;
        }
        AbstractC0272a.m854a(it.get());
        return true;
    }
}
