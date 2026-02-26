package androidx.paging;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p632u0.InterfaceC21967a;

@Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003\"\b\b\u0002\u0010\u0005*\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\n¢\u0006\u0002\b\u0007"}, m57991d2 = {"<anonymous>", "", "ToValue", "", "Key", "Value", "list", "invoke"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
final class DataSource$map$1 extends Lambda implements Function1<List<Object>, List<Object>> {
    final /* synthetic */ InterfaceC21967a $function;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataSource$map$1(InterfaceC21967a interfaceC21967a) {
        super(1);
        this.$function = interfaceC21967a;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final List<Object> invoke(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<Object> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.$function.apply(it.next()));
        }
        return arrayList;
    }
}
