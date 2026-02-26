package com.aliexpress.aer.core.mixer.feature.storage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s30.C21415i;

/* loaded from: classes4.dex */
public final class SharedPreferencesFeatureValuesStorage extends AbstractC5112a {

    /* renamed from: d */
    public static final C5111a f17868d = new C5111a(null);

    /* renamed from: b */
    public final Lazy f17869b;

    /* renamed from: c */
    public final Lazy f17870c;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/feature/storage/SharedPreferencesFeatureValuesStorage$NullFeatureListException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "mixer-feature-storage_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class NullFeatureListException extends Exception {

        @Nullable
        private final String message;

        public NullFeatureListException(@Nullable String str) {
            this.message = str;
        }

        @Override // java.lang.Throwable
        @Nullable
        public String getMessage() {
            return this.message;
        }
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0083\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003HÆ\u0003J#\u0010\n\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/feature/storage/SharedPreferencesFeatureValuesStorage$Value;", "", "features", "", "", "<init>", "(Ljava/util/Map;)V", "getFeatures", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "mixer-feature-storage_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Value {

        @SerializedName("features")
        @Nullable
        private final Map<String, Object> features;

        public Value(@Nullable Map<String, ? extends Object> map) {
            this.features = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Value copy$default(Value value, Map map, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                map = value.features;
            }
            return value.copy(map);
        }

        @Nullable
        public final Map<String, Object> component1() {
            return this.features;
        }

        @NotNull
        public final Value copy(@Nullable Map<String, ? extends Object> features) {
            return new Value(features);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Value) && Intrinsics.areEqual(this.features, ((Value) other).features);
        }

        @Nullable
        public final Map<String, Object> getFeatures() {
            return this.features;
        }

        public int hashCode() {
            Map<String, Object> map = this.features;
            if (map == null) {
                return 0;
            }
            return map.hashCode();
        }

        @NotNull
        public String toString() {
            return "Value(features=" + this.features + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.feature.storage.SharedPreferencesFeatureValuesStorage$a */
    public static final class C5111a {
        public /* synthetic */ C5111a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5111a() {
        }
    }

    public SharedPreferencesFeatureValuesStorage(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17869b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.feature.storage.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SharedPreferencesFeatureValuesStorage.m20938j(context);
            }
        });
        this.f17870c = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.feature.storage.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SharedPreferencesFeatureValuesStorage.m20937i();
            }
        });
    }

    /* renamed from: i */
    public static final Gson m20937i() {
        return new Gson();
    }

    /* renamed from: j */
    public static final SharedPreferences m20938j(Context context) {
        return context.getSharedPreferences("feature_values", 0);
    }

    @Override // com.aliexpress.aer.core.mixer.feature.storage.InterfaceC5115d
    /* renamed from: a */
    public void mo20939a(Map featureValues) {
        Intrinsics.checkNotNullParameter(featureValues, "featureValues");
        if (this.f17871a.isEmpty()) {
            String strM44593w = m20940g().m44593w(new Value(featureValues));
            SharedPreferences sharedPreferencesM20941h = m20941h();
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesM20941h, "<get-pref>(...)");
            SharedPreferences.Editor editorEdit = sharedPreferencesM20941h.edit();
            editorEdit.putString("feature_values", strM44593w);
            editorEdit.apply();
            return;
        }
        Map map = get();
        String strM44593w2 = m20940g().m44593w(new Value(featureValues));
        SharedPreferences sharedPreferencesM20941h2 = m20941h();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM20941h2, "<get-pref>(...)");
        SharedPreferences.Editor editorEdit2 = sharedPreferencesM20941h2.edit();
        editorEdit2.putString("feature_values", strM44593w2);
        editorEdit2.apply();
        Map mutableMap = MapsKt.toMutableMap(get());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (!Intrinsics.areEqual(entry.getValue(), mutableMap.remove(str))) {
                linkedHashSet.add(str);
            }
        }
        CollectionsKt.addAll(linkedHashSet, mutableMap.keySet());
        m20944d(linkedHashSet);
    }

    /* renamed from: g */
    public final Gson m20940g() {
        return (Gson) this.f17870c.getValue();
    }

    @Override // com.aliexpress.aer.core.mixer.feature.storage.InterfaceC5115d
    public Map get() {
        Object objM74317constructorimpl;
        String string = m20941h().getString("feature_values", null);
        if (string == null) {
            return MapsKt.emptyMap();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Value value = (Value) m20940g().m44585n(string, Value.class);
            objM74317constructorimpl = Result.m74317constructorimpl(value != null ? value.getFeatures() : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Map map = (Map) (Result.m74323isFailureimpl(objM74317constructorimpl) ? null : objM74317constructorimpl);
        if (map != null) {
            return map;
        }
        C21415i.m68740b().m68743e(new NullFeatureListException("Null Feature list from string '" + string + "'"));
        return MapsKt.emptyMap();
    }

    /* renamed from: h */
    public final SharedPreferences m20941h() {
        return (SharedPreferences) this.f17869b.getValue();
    }
}
