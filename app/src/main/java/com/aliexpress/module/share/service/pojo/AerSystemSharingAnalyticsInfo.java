package com.aliexpress.module.share.service.pojo;

import com.adjust.sdk.Constants;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bJ\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bJ\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b*\u0004\u0018\u00010\u0003H\u0002J\u001a\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b*\u00020\fH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m57991d2 = {"Lcom/aliexpress/module/share/service/pojo/AerSystemSharingAnalyticsInfo;", "", "localTrackParamsRaw", "", "userTrackParamsRaw", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUTParameters", "", "getLTParameters", "toMap", "", "Lorg/json/JSONObject;", "Companion", "module-share-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerSystemSharingAnalyticsInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerSystemSharingAnalyticsInfo.kt\ncom/aliexpress/module/share/service/pojo/AerSystemSharingAnalyticsInfo\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n767#2,2:52\n783#2,2:54\n786#2:62\n1193#3,2:56\n1267#3,4:58\n*S KotlinDebug\n*F\n+ 1 AerSystemSharingAnalyticsInfo.kt\ncom/aliexpress/module/share/service/pojo/AerSystemSharingAnalyticsInfo\n*L\n32#1:52,2\n32#1:54,2\n32#1:62\n35#1:56,2\n35#1:58,4\n*E\n"})
/* loaded from: classes4.dex */
public final class AerSystemSharingAnalyticsInfo {

    @NotNull
    public static final String LOCAL_TRACK_PARAMS_KEY = "ltTrackingInfo";

    @NotNull
    public static final String SHARE_TYPE_PARAM_KEY = "share_type";

    @NotNull
    public static final String USER_TRACK_PARAMS_KEY = "utTrackingInfo";

    @Nullable
    private final String localTrackParamsRaw;

    @Nullable
    private final String userTrackParamsRaw;

    public AerSystemSharingAnalyticsInfo(@Nullable String str, @Nullable String str2) {
        this.localTrackParamsRaw = str;
        this.userTrackParamsRaw = str2;
    }

    private final Map<String, Object> toMap(String str) {
        Unit unit;
        Map<String, Object> map;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Result.Companion companion = Result.INSTANCE;
            String strDecode = URLDecoder.decode(str, Constants.ENCODING);
            if (strDecode == null || (map = toMap(new JSONObject(strDecode))) == null) {
                unit = null;
            } else {
                linkedHashMap.putAll(map);
                unit = Unit.INSTANCE;
            }
            Result.m74317constructorimpl(unit);
            return linkedHashMap;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
            return linkedHashMap;
        }
    }

    @NotNull
    public final Map<String, Object> getLTParameters() {
        return toMap(this.localTrackParamsRaw);
    }

    @NotNull
    public final Map<String, Object> getUTParameters() {
        return toMap(this.userTrackParamsRaw);
    }

    private final Map<String, Object> toMap(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceAsSequence) {
            Object map = jSONObject.get((String) obj);
            if (map instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) map;
                IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10)), 16));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    Pair pair = new Pair(String.valueOf(iNextInt), jSONArray.get(iNextInt));
                    linkedHashMap2.put(pair.getFirst(), pair.getSecond());
                }
                map = CollectionsKt.toList(toMap(new JSONObject(linkedHashMap2)).values());
            } else if (map instanceof JSONObject) {
                map = toMap((JSONObject) map);
            } else if (Intrinsics.areEqual(map, JSONObject.NULL)) {
                map = null;
            }
            linkedHashMap.put(obj, map);
        }
        return linkedHashMap;
    }
}
