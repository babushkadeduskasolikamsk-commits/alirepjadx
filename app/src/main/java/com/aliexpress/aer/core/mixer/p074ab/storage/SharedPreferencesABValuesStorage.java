package com.aliexpress.aer.core.mixer.p074ab.storage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Keep;
import com.aliexpress.aer.core.mixer.p074ab.storage.dto.MixerAB;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s30.C21415i;

/* loaded from: classes.dex */
public final class SharedPreferencesABValuesStorage extends AbstractC4950e {

    /* renamed from: d */
    public static final C4945a f17511d = new C4945a(null);

    /* renamed from: b */
    public final Lazy f17512b;

    /* renamed from: c */
    public final Lazy f17513c;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/ab/storage/SharedPreferencesABValuesStorage$NullAbListException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "mixer-ab-storage_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class NullAbListException extends Exception {

        @Nullable
        private final String message;

        public NullAbListException(@Nullable String str) {
            this.message = str;
        }

        @Override // java.lang.Throwable
        @Nullable
        public String getMessage() {
            return this.message;
        }
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/ab/storage/SharedPreferencesABValuesStorage$Value;", "", "list", "", "Lcom/aliexpress/aer/core/mixer/ab/storage/dto/MixerAB;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "mixer-ab-storage_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Value {

        @SerializedName("list")
        @Nullable
        private final List<MixerAB> list;

        public Value(@Nullable List<MixerAB> list) {
            this.list = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Value copy$default(Value value, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = value.list;
            }
            return value.copy(list);
        }

        @Nullable
        public final List<MixerAB> component1() {
            return this.list;
        }

        @NotNull
        public final Value copy(@Nullable List<MixerAB> list) {
            return new Value(list);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Value) && Intrinsics.areEqual(this.list, ((Value) other).list);
        }

        @Nullable
        public final List<MixerAB> getList() {
            return this.list;
        }

        public int hashCode() {
            List<MixerAB> list = this.list;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "Value(list=" + this.list + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.ab.storage.SharedPreferencesABValuesStorage$a */
    public static final class C4945a {
        public /* synthetic */ C4945a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4945a() {
        }
    }

    public SharedPreferencesABValuesStorage(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17512b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.ab.storage.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SharedPreferencesABValuesStorage.m20481k(context);
            }
        });
        this.f17513c = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.ab.storage.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SharedPreferencesABValuesStorage.m20480j();
            }
        });
    }

    /* renamed from: j */
    public static final Gson m20480j() {
        return new Gson();
    }

    /* renamed from: k */
    public static final SharedPreferences m20481k(Context context) {
        return context.getSharedPreferences("ab_values", 0);
    }

    @Override // com.aliexpress.aer.core.mixer.p074ab.storage.InterfaceC4948c
    /* renamed from: a */
    public void mo20482a(List abTestValues) {
        Intrinsics.checkNotNullParameter(abTestValues, "abTestValues");
        if (this.f17516a.isEmpty()) {
            m20484i().edit().putString("ab_values", m20483h().m44593w(new Value(abTestValues))).apply();
            return;
        }
        List list = get();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((MixerAB) obj).getAlias(), obj);
        }
        m20484i().edit().putString("ab_values", m20483h().m44593w(new Value(abTestValues))).apply();
        List list2 = get();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(list2.size());
        for (Object obj2 : list2) {
            linkedHashMap2.put(((MixerAB) obj2).getAlias(), obj2);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            MixerAB mixerAB = (MixerAB) entry.getValue();
            MixerAB mixerAB2 = (MixerAB) linkedHashMap2.remove(str);
            if (!Intrinsics.areEqual(mixerAB.getValue(), mixerAB2 != null ? mixerAB2.getValue() : null)) {
                linkedHashSet.add(str);
            }
        }
        CollectionsKt.addAll(linkedHashSet, linkedHashMap2.keySet());
        m20493e(linkedHashSet);
    }

    @Override // com.aliexpress.aer.core.mixer.p074ab.storage.InterfaceC4948c
    public List get() {
        List<MixerAB> list;
        String string = m20484i().getString("ab_values", null);
        if (string == null) {
            return CollectionsKt.emptyList();
        }
        Value value = (Value) m20483h().m44585n(string, Value.class);
        if (value != null && (list = value.getList()) != null) {
            return list;
        }
        C21415i.m68740b().m68743e(new NullAbListException("Null AB list from string '" + string + "'"));
        return CollectionsKt.emptyList();
    }

    /* renamed from: h */
    public final Gson m20483h() {
        return (Gson) this.f17513c.getValue();
    }

    /* renamed from: i */
    public final SharedPreferences m20484i() {
        return (SharedPreferences) this.f17512b.getValue();
    }
}
