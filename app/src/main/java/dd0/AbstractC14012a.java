package dd0;

import android.os.Bundle;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import ru.aliexpress.aer.module.aer.pdp.redesign.util.Media;
import ua0.C22101f;
import va0.AbstractC22443a;

/* renamed from: dd0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC14012a {
    /* renamed from: a */
    public static final String m49593a(Bundle bundle) {
        String string = bundle != null ? bundle.getString("compositeKey") : null;
        if (string != null && string.length() > 0) {
            return string;
        }
        String string2 = bundle != null ? bundle.getString("productId") : null;
        return (string2 == null || string2.length() <= 0) ? "" : string2;
    }

    /* renamed from: b */
    public static final String m49594b(List medias) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        aVar.mo65355a();
        return aVar.mo65388b(new C22101f(Media.INSTANCE.serializer()), medias);
    }

    /* renamed from: c */
    public static final List m49595c(String mediaListString) {
        Intrinsics.checkNotNullParameter(mediaListString, "mediaListString");
        try {
            AbstractC22443a.a aVar = AbstractC22443a.f66721d;
            aVar.mo65355a();
            Iterable<JsonElement> iterable = (Iterable) aVar.mo65389c(JsonArray.INSTANCE.serializer(), mediaListString);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (JsonElement jsonElement : iterable) {
                AbstractC22443a.a aVar2 = AbstractC22443a.f66721d;
                String string = jsonElement.toString();
                aVar2.mo65355a();
                arrayList.add((Media) aVar2.mo65389c(Media.INSTANCE.serializer(), string));
            }
            return arrayList;
        } catch (SerializationException unused) {
            return m49596d(mediaListString);
        } catch (IllegalArgumentException unused2) {
            return CollectionsKt.emptyList();
        }
    }

    /* renamed from: d */
    public static final List m49596d(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = Regex.findAll$default(new Regex("\\{([^}]*.?)\\}"), str, 0, 2, null).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removeSurrounding(((MatchResult) it.next()).getValue(), (CharSequence) "{", (CharSequence) "}"), new String[]{AVFSCacheConstants.COMMA_SEP}, false, 0, 6, (Object) null);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10)), 16));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((CharSequence) it2.next(), new String[]{"="}, false, 0, 6, (Object) null);
                Pair pairM57998to = TuplesKt.m57998to((String) listSplit$default2.get(0), (String) listSplit$default2.get(1));
                linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
            }
            if (linkedHashMap.keySet().containsAll(CollectionsKt.listOf((Object[]) new String[]{"mediaType", "mediaUrl", "thumbnailUrl"}))) {
                String str2 = (String) MapsKt.getValue(linkedHashMap, "mediaType");
                String str3 = (String) MapsKt.getValue(linkedHashMap, "mediaUrl");
                String str4 = (String) MapsKt.getValue(linkedHashMap, "thumbnailUrl");
                String str5 = (String) linkedHashMap.get("currentPlaybackTime");
                arrayList.add(new Media(str2, str3, str4, str5 != null ? StringsKt.toDoubleOrNull(str5) : null, (String) null, 16, (DefaultConstructorMarker) null));
            }
        }
        return arrayList;
    }
}
