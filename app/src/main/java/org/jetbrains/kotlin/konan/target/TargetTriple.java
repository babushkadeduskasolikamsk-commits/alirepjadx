package org.jetbrains.kotlin.konan.target;

import com.taobao.accs.common.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/TargetTriple;", "", "architecture", "", "vendor", Constants.KEY_OS_VERSION, "environment", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getArchitecture", "()Ljava/lang/String;", "getEnvironment", "getOs", "getVendor", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nTargetTriple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TargetTriple.kt\norg/jetbrains/kotlin/konan/target/TargetTriple\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
/* loaded from: classes6.dex */
public final /* data */ class TargetTriple {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String architecture;

    @Nullable
    private final String environment;

    @NotNull
    private final String os;

    @NotNull
    private final String vendor;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/TargetTriple$Companion;", "", "()V", "fromString", "Lorg/jetbrains/kotlin/konan/target/TargetTriple;", "tripleString", "", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TargetTriple fromString(@NotNull String tripleString) {
            Intrinsics.checkNotNullParameter(tripleString, "tripleString");
            List listSplit$default = StringsKt.split$default((CharSequence) tripleString, new char[]{'-'}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 3 || listSplit$default.size() == 4) {
                return new TargetTriple((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2), (String) CollectionsKt.getOrNull(listSplit$default, 3));
            }
            throw new IllegalArgumentException(("Malformed target triple: " + tripleString + ". Expected format: <arch>-<vendor>-<os>-<environment?>.").toString());
        }

        private Companion() {
        }
    }

    public TargetTriple(@NotNull String architecture, @NotNull String vendor, @NotNull String os2, @Nullable String str) {
        Intrinsics.checkNotNullParameter(architecture, "architecture");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(os2, "os");
        this.architecture = architecture;
        this.vendor = vendor;
        this.os = os2;
        this.environment = str;
    }

    public static /* synthetic */ TargetTriple copy$default(TargetTriple targetTriple, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = targetTriple.architecture;
        }
        if ((i11 & 2) != 0) {
            str2 = targetTriple.vendor;
        }
        if ((i11 & 4) != 0) {
            str3 = targetTriple.os;
        }
        if ((i11 & 8) != 0) {
            str4 = targetTriple.environment;
        }
        return targetTriple.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getArchitecture() {
        return this.architecture;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getVendor() {
        return this.vendor;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final TargetTriple copy(@NotNull String architecture, @NotNull String vendor, @NotNull String os2, @Nullable String environment) {
        Intrinsics.checkNotNullParameter(architecture, "architecture");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(os2, "os");
        return new TargetTriple(architecture, vendor, os2, environment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TargetTriple)) {
            return false;
        }
        TargetTriple targetTriple = (TargetTriple) other;
        return Intrinsics.areEqual(this.architecture, targetTriple.architecture) && Intrinsics.areEqual(this.vendor, targetTriple.vendor) && Intrinsics.areEqual(this.os, targetTriple.os) && Intrinsics.areEqual(this.environment, targetTriple.environment);
    }

    @NotNull
    public final String getArchitecture() {
        return this.architecture;
    }

    @Nullable
    public final String getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final String getOs() {
        return this.os;
    }

    @NotNull
    public final String getVendor() {
        return this.vendor;
    }

    public int hashCode() {
        int iHashCode = ((((this.architecture.hashCode() * 31) + this.vendor.hashCode()) * 31) + this.os.hashCode()) * 31;
        String str = this.environment;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r4 = this;
            java.lang.String r0 = r4.environment
            r1 = 45
            if (r0 == 0) goto L19
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r2 = r4.environment
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L1b
        L19:
            java.lang.String r0 = ""
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r4.architecture
            r2.append(r3)
            r2.append(r1)
            java.lang.String r3 = r4.vendor
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r4.os
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.konan.target.TargetTriple.toString():java.lang.String");
    }
}
