package org.jetbrains.kotlin.konan.target;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\b"}, m57991d2 = {"isSimulator", "", "Lorg/jetbrains/kotlin/konan/target/TargetTriple;", "(Lorg/jetbrains/kotlin/konan/target/TargetTriple;)Z", "withOSVersion", "osVersion", "", "withoutVendor", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nTargetTriple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TargetTriple.kt\norg/jetbrains/kotlin/konan/target/TargetTripleKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
/* loaded from: classes6.dex */
public final class TargetTripleKt {
    public static final boolean isSimulator(@NotNull TargetTriple targetTriple) {
        Intrinsics.checkNotNullParameter(targetTriple, "<this>");
        return Intrinsics.areEqual(targetTriple.getEnvironment(), "simulator");
    }

    @NotNull
    public static final TargetTriple withOSVersion(@NotNull TargetTriple targetTriple, @NotNull String osVersion) {
        Intrinsics.checkNotNullParameter(targetTriple, "<this>");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        return TargetTriple.copy$default(targetTriple, null, null, targetTriple.getOs() + osVersion, null, 11, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String withoutVendor(@org.jetbrains.annotations.NotNull org.jetbrains.kotlin.konan.target.TargetTriple r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = r4.getEnvironment()
            r1 = 45
            if (r0 == 0) goto L22
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r2 = r4.getEnvironment()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L24
        L22:
            java.lang.String r0 = ""
        L24:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r4.getArchitecture()
            r2.append(r3)
            r2.append(r1)
            java.lang.String r4 = r4.getOs()
            r2.append(r4)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.konan.target.TargetTripleKt.withoutVendor(org.jetbrains.kotlin.konan.target.TargetTriple):java.lang.String");
    }
}
