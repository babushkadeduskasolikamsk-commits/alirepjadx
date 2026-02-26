package fusion.biz.yandexMap.runtime;

import fusion.biz.yandexMap.runtime.attribute.MapStyleConfigAttribute;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class YandexMapNodeFactory$buildNode$1$2 extends FunctionReferenceImpl implements Function1<Object, MapStyleConfigAttribute> {
    public YandexMapNodeFactory$buildNode$1$2(Object obj) {
        super(1, obj, MapStyleConfigAttribute.C14582a.class, "parse", "parse(Ljava/lang/Object;)Lfusion/biz/yandexMap/runtime/attribute/MapStyleConfigAttribute;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final MapStyleConfigAttribute invoke(@Nullable Object obj) {
        return ((MapStyleConfigAttribute.C14582a) this.receiver).m51235a(obj);
    }
}
