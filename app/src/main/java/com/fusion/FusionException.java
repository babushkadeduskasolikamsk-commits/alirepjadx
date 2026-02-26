package com.fusion;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002B5\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\u001a\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0012R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0004\u0013\u0014\u0015\u0016¨\u0006\u0017"}, m57991d2 = {"Lcom/fusion/FusionException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "values", "", "", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V", "getMessage", "()Ljava/lang/String;", "getValues$fusion_engine_release", "()Ljava/util/Map;", "extendValues", "", "mapToAdd", "", "Lcom/fusion/FailGetMoleculeException;", "Lcom/fusion/FailReadBodyException;", "Lcom/fusion/NoBodyException;", "Lcom/fusion/TemplateParsingException;", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFusionException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FusionException.kt\ncom/fusion/FusionException\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,59:1\n125#2:60\n152#2,3:61\n*S KotlinDebug\n*F\n+ 1 FusionException.kt\ncom/fusion/FusionException\n*L\n18#1:60\n18#1:61,3\n*E\n"})
/* loaded from: classes.dex */
public abstract class FusionException extends Exception {

    @Nullable
    private final String message;

    @NotNull
    private final Map<String, Object> values;

    public /* synthetic */ FusionException(String str, Throwable th2, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th2, map);
    }

    public final void extendValues(@NotNull Map<String, ? extends Object> mapToAdd) {
        Intrinsics.checkNotNullParameter(mapToAdd, "mapToAdd");
        this.values.putAll(mapToAdd);
    }

    @Override // java.lang.Throwable
    @Nullable
    public String getMessage() {
        String str = this.message;
        Map<String, Object> map = this.values;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            arrayList.add(((Object) key) + ": " + entry.getValue());
        }
        return str + " values: " + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
    }

    @NotNull
    public final Map<String, Object> getValues$fusion_engine_release() {
        return this.values;
    }

    public /* synthetic */ FusionException(String str, Throwable th2, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : th2, (i11 & 4) != 0 ? new LinkedHashMap() : map, null);
    }

    private FusionException(String str, Throwable th2, Map<String, Object> map) {
        super(str, th2);
        this.values = map;
        this.message = str;
    }
}
