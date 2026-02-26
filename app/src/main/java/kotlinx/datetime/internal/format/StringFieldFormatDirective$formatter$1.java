package kotlinx.datetime.internal.format;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public /* synthetic */ class StringFieldFormatDirective$formatter$1 extends FunctionReferenceImpl implements Function1<Object, String> {
    public StringFieldFormatDirective$formatter$1(Object obj) {
        super(1, obj, InterfaceC18613b.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final String invoke(Object obj) {
        return (String) ((InterfaceC18613b) this.receiver).mo59858b(obj);
    }
}
