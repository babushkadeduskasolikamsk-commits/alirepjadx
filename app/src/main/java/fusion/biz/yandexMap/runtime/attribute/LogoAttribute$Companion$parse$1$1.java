package fusion.biz.yandexMap.runtime.attribute;

import fusion.biz.yandexMap.runtime.attribute.LogoAttribute;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class LogoAttribute$Companion$parse$1$1 extends FunctionReferenceImpl implements Function1<Object, LogoAttribute.Alignment> {
    public LogoAttribute$Companion$parse$1$1(Object obj) {
        super(1, obj, LogoAttribute.Alignment.C14578a.class, "parse", "parse(Ljava/lang/Object;)Lfusion/biz/yandexMap/runtime/attribute/LogoAttribute$Alignment;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final LogoAttribute.Alignment invoke(@Nullable Object obj) {
        return ((LogoAttribute.Alignment.C14578a) this.receiver).m51226a(obj);
    }
}
