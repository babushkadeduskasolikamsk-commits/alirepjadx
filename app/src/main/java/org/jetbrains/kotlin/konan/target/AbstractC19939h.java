package org.jetbrains.kotlin.konan.target;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.konan.target.RelocationModeFlags;

/* renamed from: org.jetbrains.kotlin.konan.target.h */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19939h {
    /* renamed from: a */
    public static RelocationModeFlags.Mode m64177a(RelocationModeFlags relocationModeFlags) {
        return m64180d(relocationModeFlags, relocationModeFlags.targetString("dynamicLibraryRelocationMode"));
    }

    /* renamed from: b */
    public static RelocationModeFlags.Mode m64178b(RelocationModeFlags relocationModeFlags) {
        return m64180d(relocationModeFlags, relocationModeFlags.targetString("executableRelocationMode"));
    }

    /* renamed from: c */
    public static RelocationModeFlags.Mode m64179c(RelocationModeFlags relocationModeFlags) {
        return m64180d(relocationModeFlags, relocationModeFlags.targetString("staticLibraryRelocationMode"));
    }

    /* renamed from: d */
    public static RelocationModeFlags.Mode m64180d(RelocationModeFlags relocationModeFlags, String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            return RelocationModeFlags.Mode.DEFAULT;
        }
        if (Intrinsics.areEqual(lowerCase, "pic")) {
            return RelocationModeFlags.Mode.PIC;
        }
        if (Intrinsics.areEqual(lowerCase, "static")) {
            return RelocationModeFlags.Mode.STATIC;
        }
        throw new IllegalStateException(("Unknown relocation mode: " + str).toString());
    }
}
