package com.aliexpress.aer.debug.mixerAbTests;

import androidx.paging.AbstractC2394o;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.android.agoo.message.MessageService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity
@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u00010B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\fJ\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u001a\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0016R(\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010-\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010$\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010/¨\u00061"}, m57991d2 = {"Lcom/aliexpress/aer/debug/mixerAbTests/MixerAbTest;", "Ljava/io/Serializable;", "", "alias", "name", "", "variant", "", "enabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "toHeaderValue", "()Ljava/lang/String;", "", "variantsWithNumbersList", "()Ljava/util/List;", "variantsWithNumbersCaption", "component1", "component2", "component3", "()I", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;IZ)Lcom/aliexpress/aer/debug/mixerAbTests/MixerAbTest;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAlias", "getName", "I", "getVariant", "Z", "getEnabled", "", "variants", "[Ljava/lang/String;", "getVariants", "()[Ljava/lang/String;", "setVariants", "([Ljava/lang/String;)V", "isPredefined", "setPredefined", "(Z)V", "a", "module-aer-debug_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMixerAbTest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixerAbTest.kt\ncom/aliexpress/aer/debug/mixerAbTests/MixerAbTest\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,84:1\n11318#2:85\n11429#2,4:86\n*S KotlinDebug\n*F\n+ 1 MixerAbTest.kt\ncom/aliexpress/aer/debug/mixerAbTests/MixerAbTest\n*L\n26#1:85\n26#1:86,4\n*E\n"})
/* loaded from: classes4.dex */
public final /* data */ class MixerAbTest implements Serializable {

    @PrimaryKey
    @ColumnInfo
    @NotNull
    private final String alias;

    @ColumnInfo
    private final boolean enabled;

    @Ignore
    private boolean isPredefined;

    @ColumnInfo
    @NotNull
    private final String name;

    @ColumnInfo
    private final int variant;

    @Ignore
    @NotNull
    private String[] variants;

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.MixerAbTest$a */
    public static final class C5319a {

        /* renamed from: a */
        public final String f18390a;

        /* renamed from: b */
        public String f18391b;

        /* renamed from: c */
        public int f18392c;

        /* renamed from: d */
        public boolean f18393d;

        /* renamed from: e */
        public String[] f18394e;

        public C5319a(String alias) {
            Intrinsics.checkNotNullParameter(alias, "alias");
            this.f18390a = alias;
            this.f18391b = alias;
            this.f18392c = 1;
            this.f18394e = new String[0];
        }

        /* renamed from: a */
        public final MixerAbTest m21658a() {
            String[] strArr = this.f18394e;
            if (!(strArr.length == 0) && this.f18392c > strArr.length) {
                this.f18392c = 1;
            }
            MixerAbTest mixerAbTest = new MixerAbTest(this.f18390a, this.f18391b, this.f18392c, this.f18393d);
            String[] strArr2 = this.f18394e;
            if (!(strArr2.length == 0)) {
                mixerAbTest.setVariants(strArr2);
            }
            return mixerAbTest;
        }

        /* renamed from: b */
        public final C5319a m21659b(boolean z11) {
            this.f18393d = z11;
            return this;
        }

        /* renamed from: c */
        public final C5319a m21660c(int i11) {
            this.f18392c = i11;
            return this;
        }

        /* renamed from: d */
        public final C5319a m21661d(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f18391b = name;
            return this;
        }

        /* renamed from: e */
        public final C5319a m21662e(Map variants) {
            Intrinsics.checkNotNullParameter(variants, "variants");
            List listSorted = CollectionsKt.sorted(variants.keySet());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
            int i11 = 0;
            for (Object obj : listSorted) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int iIntValue = ((Number) obj).intValue();
                if (i12 != iIntValue) {
                    throw new IllegalArgumentException("Bucket numbers must begin with 1 and no omissions allowed.");
                }
                Object obj2 = variants.get(Integer.valueOf(iIntValue));
                Intrinsics.checkNotNull(obj2);
                arrayList.add((String) obj2);
                i11 = i12;
            }
            this.f18394e = (String[]) arrayList.toArray(new String[0]);
            return this;
        }

        /* renamed from: f */
        public final C5319a m21663f(String... variants) {
            Intrinsics.checkNotNullParameter(variants, "variants");
            this.f18394e = (String[]) Arrays.copyOf(variants, variants.length);
            return this;
        }
    }

    public MixerAbTest(@NotNull String alias, @NotNull String name, int i11, boolean z11) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(name, "name");
        this.alias = alias;
        this.name = name;
        this.variant = i11;
        this.enabled = z11;
        this.variants = new String[]{"1", "2", "3", MessageService.MSG_ACCS_READY_REPORT};
    }

    public static /* synthetic */ MixerAbTest copy$default(MixerAbTest mixerAbTest, String str, String str2, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = mixerAbTest.alias;
        }
        if ((i12 & 2) != 0) {
            str2 = mixerAbTest.name;
        }
        if ((i12 & 4) != 0) {
            i11 = mixerAbTest.variant;
        }
        if ((i12 & 8) != 0) {
            z11 = mixerAbTest.enabled;
        }
        return mixerAbTest.copy(str, str2, i11, z11);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final int getVariant() {
        return this.variant;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final MixerAbTest copy(@NotNull String alias, @NotNull String name, int variant, boolean enabled) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(name, "name");
        return new MixerAbTest(alias, name, variant, enabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MixerAbTest)) {
            return false;
        }
        MixerAbTest mixerAbTest = (MixerAbTest) other;
        return Intrinsics.areEqual(this.alias, mixerAbTest.alias) && Intrinsics.areEqual(this.name, mixerAbTest.name) && this.variant == mixerAbTest.variant && this.enabled == mixerAbTest.enabled;
    }

    @NotNull
    public final String getAlias() {
        return this.alias;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getVariant() {
        return this.variant;
    }

    @NotNull
    public final String[] getVariants() {
        return this.variants;
    }

    public int hashCode() {
        return (((((this.alias.hashCode() * 31) + this.name.hashCode()) * 31) + this.variant) * 31) + AbstractC2394o.m11299a(this.enabled);
    }

    /* renamed from: isPredefined, reason: from getter */
    public final boolean getIsPredefined() {
        return this.isPredefined;
    }

    public final void setPredefined(boolean z11) {
        this.isPredefined = z11;
    }

    public final void setVariants(@NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.variants = strArr;
    }

    @NotNull
    public final String toHeaderValue() {
        return this.alias + StringUtils.PROCESS_POSTFIX_DELIMITER + this.variant;
    }

    @NotNull
    public String toString() {
        return "MixerAbTest(alias=" + this.alias + ", name=" + this.name + ", variant=" + this.variant + ", enabled=" + this.enabled + ")";
    }

    @NotNull
    public final String variantsWithNumbersCaption() {
        return CollectionsKt.joinToString$default(variantsWithNumbersList(), "\n", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public final List<String> variantsWithNumbersList() {
        String[] strArr = this.variants;
        ArrayList arrayList = new ArrayList(strArr.length);
        int i11 = 0;
        for (String str : strArr) {
            i11++;
            arrayList.add(str + StringUtils.PROCESS_POSTFIX_DELIMITER + i11);
        }
        return CollectionsKt.toList(arrayList);
    }

    public /* synthetic */ MixerAbTest(String str, String str2, int i11, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? str : str2, (i12 & 4) != 0 ? 1 : i11, (i12 & 8) != 0 ? false : z11);
    }
}
