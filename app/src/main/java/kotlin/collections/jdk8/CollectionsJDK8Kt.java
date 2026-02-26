package kotlin.collections.jdk8;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.Map;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import p315j$.util.Map;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0010%\n\u0002\b\u0003\u001aA\u0010\u0000\u001a\u0002H\u0001\"\t\b\u0000\u0010\u0002¢\u0006\u0002\b\u0003\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u00042\u0006\u0010\u0005\u001a\u0002H\u00022\u0006\u0010\u0006\u001a\u0002H\u0001H\u0087\b¢\u0006\u0002\u0010\u0007\u001aH\u0010\b\u001a\u00020\t\"\t\b\u0000\u0010\u0002¢\u0006\u0002\b\u0003\"\t\b\u0001\u0010\u0001¢\u0006\u0002\b\u0003*\u0012\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0006\b\u0001\u0012\u0002H\u00010\n2\u0006\u0010\u0005\u001a\u0002H\u00022\u0006\u0010\u000b\u001a\u0002H\u0001H\u0087\b¢\u0006\u0002\u0010\f¨\u0006\r"}, m57991d2 = {"getOrDefault", "V", "K", "Lkotlin/internal/OnlyInputTypes;", "", ExperimentGroupDO.COLUMN_KEY, "defaultValue", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "", "", "value", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Z", "kotlin-stdlib-jdk8"}, m57992k = 2, m57993mv = {2, 1, 0}, m57994pn = "kotlin.collections", m57995xi = 48)
@JvmName(name = "CollectionsJDK8Kt")
/* loaded from: classes6.dex */
public final class CollectionsJDK8Kt {
    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final <K, V> V getOrDefault(Map<? extends K, ? extends V> map, K k11, V v11) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return (V) Map.EL.getOrDefault(map, k11, v11);
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final <K, V> boolean remove(java.util.Map<? extends K, ? extends V> map, K k11, V v11) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return Map.EL.remove(TypeIntrinsics.asMutableMap(map), k11, v11);
    }
}
