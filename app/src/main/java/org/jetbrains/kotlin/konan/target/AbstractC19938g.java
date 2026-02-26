package org.jetbrains.kotlin.konan.target;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: org.jetbrains.kotlin.konan.target.g */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19938g {
    /* renamed from: a */
    public static String m64173a(MingwConfigurables mingwConfigurables) {
        return mingwConfigurables.absolute(mingwConfigurables.getLinker());
    }

    /* renamed from: b */
    public static String m64174b(MingwConfigurables mingwConfigurables) {
        String strHostTargetString = mingwConfigurables.hostTargetString("linker");
        Intrinsics.checkNotNull(strHostTargetString);
        return strHostTargetString;
    }

    /* renamed from: c */
    public static String m64175c(MingwConfigurables mingwConfigurables) {
        String strHostString = mingwConfigurables.hostString("msvcParts");
        Intrinsics.checkNotNull(strHostString);
        return strHostString;
    }

    /* renamed from: d */
    public static String m64176d(MingwConfigurables mingwConfigurables) {
        String strHostString = mingwConfigurables.hostString("windowsKitParts");
        Intrinsics.checkNotNull(strHostString);
        return strHostString;
    }
}
