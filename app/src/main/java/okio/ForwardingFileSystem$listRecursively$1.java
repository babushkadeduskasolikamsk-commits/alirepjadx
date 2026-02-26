package okio;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lokio/c0;", "it", "invoke", "(Lokio/c0;)Lokio/c0;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
/* loaded from: classes6.dex */
final class ForwardingFileSystem$listRecursively$1 extends Lambda implements Function1<C19778c0, C19778c0> {
    final /* synthetic */ AbstractC19803l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForwardingFileSystem$listRecursively$1(AbstractC19803l abstractC19803l) {
        super(1);
        this.this$0 = abstractC19803l;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C19778c0 invoke(@NotNull C19778c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this.this$0.m63974v(it, "listRecursively");
    }
}
