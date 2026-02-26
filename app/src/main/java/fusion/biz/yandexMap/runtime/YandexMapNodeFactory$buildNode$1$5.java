package fusion.biz.yandexMap.runtime;

import fusion.biz.yandexMap.runtime.attribute.C14583a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class YandexMapNodeFactory$buildNode$1$5 extends FunctionReferenceImpl implements Function1<Object, C14583a> {
    public YandexMapNodeFactory$buildNode$1$5(Object obj) {
        super(1, obj, C14583a.a.class, "parse", "parse(Ljava/lang/Object;)Lfusion/biz/yandexMap/runtime/attribute/CameraBoundsConfigAttribute;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C14583a invoke(@Nullable Object obj) {
        return ((C14583a.a) this.receiver).m51239a(obj);
    }
}
