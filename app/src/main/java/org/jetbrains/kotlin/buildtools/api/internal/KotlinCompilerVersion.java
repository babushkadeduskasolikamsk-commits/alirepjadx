package org.jetbrains.kotlin.buildtools.api.internal;

import com.taobao.securityjni.SecretUtil;
import java.io.Serializable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001 B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0002J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001dH\u0096\u0002J\b\u0010\u001e\u001a\u00020\u0004H\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006!"}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/internal/KotlinCompilerVersion;", "", "Ljava/io/Serializable;", "major", "", "minor", "patch", "classifier", "", "(IIILjava/lang/String;)V", "buildNumber", "getBuildNumber", "()Ljava/lang/Integer;", "getClassifier", "()Ljava/lang/String;", "classifierNumber", "getClassifierNumber", "getMajor", "()I", "maturity", "Lorg/jetbrains/kotlin/buildtools/api/internal/KotlinCompilerVersion$Maturity;", "getMaturity", "()Lorg/jetbrains/kotlin/buildtools/api/internal/KotlinCompilerVersion$Maturity;", "getMinor", "getPatch", "compareTo", "other", "equals", "", "", "hashCode", "toString", "Maturity", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nKotlinCompilerVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinCompilerVersion.kt\norg/jetbrains/kotlin/buildtools/api/internal/KotlinCompilerVersion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
/* loaded from: classes6.dex */
public final class KotlinCompilerVersion implements Comparable<KotlinCompilerVersion>, Serializable {

    @Nullable
    private final String classifier;
    private final int major;

    @NotNull
    private final Maturity maturity;
    private final int minor;
    private final int patch;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/internal/KotlinCompilerVersion$Maturity;", "", "(Ljava/lang/String;I)V", "SNAPSHOT", SecretUtil.M_DEV, "MILESTONE", "ALPHA", "BETA", "RC", "STABLE", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public enum Maturity {
        SNAPSHOT,
        DEV,
        MILESTONE,
        ALPHA,
        BETA,
        RC,
        STABLE
    }

    public KotlinCompilerVersion(int i11, int i12, int i13, @Nullable String str) {
        String lowerCase;
        this.major = i11;
        this.minor = i12;
        this.patch = i13;
        this.classifier = str;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        this.maturity = (lowerCase == null || new Regex("(release-)?\\d+").matches(lowerCase)) ? Maturity.STABLE : Intrinsics.areEqual(lowerCase, "snapshot") ? Maturity.SNAPSHOT : new Regex("(rc)(\\d*)?(-release)?(-?\\d+)?").matches(lowerCase) ? Maturity.RC : new Regex("beta(\\d*)?(-release)?(-?\\d+)?").matches(lowerCase) ? Maturity.BETA : new Regex("alpha(\\d*)?(-release)?(-?\\d+)?").matches(lowerCase) ? Maturity.ALPHA : new Regex("m\\d+(-release)?(-\\d+)?").matches(lowerCase) ? Maturity.MILESTONE : Maturity.DEV;
    }

    private final Integer getBuildNumber() {
        String str;
        if (this.classifier == null) {
            return null;
        }
        if (new Regex("\\d+").matches(this.classifier)) {
            return StringsKt.toIntOrNull(this.classifier);
        }
        MatchResult matchResultMatchEntire = new Regex("(.+?)(\\d*)?(-release)?-?(\\d*)?").matchEntire(this.classifier);
        if (matchResultMatchEntire == null || (str = (String) CollectionsKt.getOrNull(matchResultMatchEntire.getGroupValues(), 4)) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(str);
    }

    private final Integer getClassifierNumber() {
        MatchResult matchResultMatchEntire;
        String str;
        if (this.classifier == null || this.maturity == Maturity.DEV || new Regex("\\d+").matches(this.classifier) || (matchResultMatchEntire = new Regex("(.+?)(\\d*)?(-release)?-?(\\d*)?").matchEntire(this.classifier)) == null || (str = (String) CollectionsKt.getOrNull(matchResultMatchEntire.getGroupValues(), 2)) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(str);
    }

    public boolean equals(@Nullable Object other) {
        String lowerCase;
        if (this == other) {
            return true;
        }
        if (!(other instanceof KotlinCompilerVersion)) {
            return false;
        }
        KotlinCompilerVersion kotlinCompilerVersion = (KotlinCompilerVersion) other;
        if (this.major != kotlinCompilerVersion.major || this.minor != kotlinCompilerVersion.minor || this.patch != kotlinCompilerVersion.patch) {
            return false;
        }
        String str = this.classifier;
        String lowerCase2 = null;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        String str2 = kotlinCompilerVersion.classifier;
        if (str2 != null) {
            lowerCase2 = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        }
        return Intrinsics.areEqual(lowerCase, lowerCase2);
    }

    @Nullable
    public final String getClassifier() {
        return this.classifier;
    }

    public final int getMajor() {
        return this.major;
    }

    @NotNull
    public final Maturity getMaturity() {
        return this.maturity;
    }

    public final int getMinor() {
        return this.minor;
    }

    public final int getPatch() {
        return this.patch;
    }

    public int hashCode() {
        int i11 = ((((this.major * 31) + this.minor) * 31) + this.patch) * 31;
        String str = this.classifier;
        return i11 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.major);
        sb2.append('.');
        sb2.append(this.minor);
        sb2.append('.');
        sb2.append(this.patch);
        if (this.classifier != null) {
            str = '-' + this.classifier;
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull KotlinCompilerVersion other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (Intrinsics.areEqual(this, other)) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(this.major - other.major);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        Integer numValueOf2 = Integer.valueOf(this.minor - other.minor);
        if (numValueOf2.intValue() == 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            return numValueOf2.intValue();
        }
        Integer numValueOf3 = Integer.valueOf(this.patch - other.patch);
        if (numValueOf3.intValue() == 0) {
            numValueOf3 = null;
        }
        if (numValueOf3 != null) {
            return numValueOf3.intValue();
        }
        Integer numValueOf4 = Integer.valueOf(this.maturity.ordinal() - other.maturity.ordinal());
        if (numValueOf4.intValue() == 0) {
            numValueOf4 = null;
        }
        if (numValueOf4 != null) {
            return numValueOf4.intValue();
        }
        String str = this.classifier;
        if (str == null && other.classifier != null) {
            return 1;
        }
        if (str != null && other.classifier == null) {
            return -1;
        }
        Integer classifierNumber = getClassifierNumber();
        Integer classifierNumber2 = other.getClassifierNumber();
        if (classifierNumber != null && classifierNumber2 != null) {
            Integer numValueOf5 = Integer.valueOf(classifierNumber.intValue() - classifierNumber2.intValue());
            if (numValueOf5.intValue() == 0) {
                numValueOf5 = null;
            }
            if (numValueOf5 != null) {
                return numValueOf5.intValue();
            }
        }
        if (classifierNumber != null && classifierNumber2 == null) {
            return 1;
        }
        if (classifierNumber == null && classifierNumber2 != null) {
            return -1;
        }
        Integer buildNumber = getBuildNumber();
        Integer buildNumber2 = other.getBuildNumber();
        if (buildNumber != null && buildNumber2 != null) {
            Integer numValueOf6 = Integer.valueOf(buildNumber.intValue() - buildNumber2.intValue());
            Integer num = numValueOf6.intValue() != 0 ? numValueOf6 : null;
            if (num != null) {
                return num.intValue();
            }
        }
        if (buildNumber != null || buildNumber2 == null) {
            return (buildNumber == null || buildNumber2 != null) ? 0 : -1;
        }
        return 1;
    }
}
