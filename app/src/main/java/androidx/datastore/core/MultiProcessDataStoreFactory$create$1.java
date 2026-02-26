package androidx.datastore.core;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"T", "Ljava/io/File;", "it", "Landroidx/datastore/core/n;", "invoke", "(Ljava/io/File;)Landroidx/datastore/core/n;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
/* loaded from: classes.dex */
final class MultiProcessDataStoreFactory$create$1 extends Lambda implements Function1<File, InterfaceC1765n> {
    final /* synthetic */ InterfaceC18448n0 $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiProcessDataStoreFactory$create$1(InterfaceC18448n0 interfaceC18448n0) {
        super(1);
        this.$scope = interfaceC18448n0;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final InterfaceC1765n invoke(@NotNull File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MultiProcessCoordinator(this.$scope.getCoroutineContext(), it);
    }
}
