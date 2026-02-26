package summer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class DidSetNotNull extends C21609c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DidSetNotNull(final Function1 onSet) {
        super(new Function1<Object, Unit>() { // from class: summer.DidSetNotNull.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Object obj) {
                if (obj != null) {
                    onSet.invoke(obj);
                }
            }
        });
        Intrinsics.checkNotNullParameter(onSet, "onSet");
    }
}
