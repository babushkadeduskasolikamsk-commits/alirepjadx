package kotlinx.datetime.internal.format;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public /* synthetic */ class OptionalFormatStructure$formatter$1 extends FunctionReferenceImpl implements Function1<Object, Boolean> {
    public OptionalFormatStructure$formatter$1(Object obj) {
        super(1, obj, InterfaceC18648s.class, "test", "test(Ljava/lang/Object;)Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Boolean invoke(Object obj) {
        return Boolean.valueOf(((InterfaceC18648s) this.receiver).test(obj));
    }
}
