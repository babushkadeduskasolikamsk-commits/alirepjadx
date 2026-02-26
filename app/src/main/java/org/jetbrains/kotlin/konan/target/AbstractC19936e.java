package org.jetbrains.kotlin.konan.target;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: org.jetbrains.kotlin.konan.target.e */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19936e {
    /* renamed from: a */
    public static List m64162a(GccConfigurables gccConfigurables) {
        return gccConfigurables.targetList("abiSpecificLibraries");
    }

    /* renamed from: b */
    public static String m64163b(GccConfigurables gccConfigurables) {
        return gccConfigurables.absolute(gccConfigurables.getGccToolchain());
    }

    /* renamed from: c */
    public static String m64164c(GccConfigurables gccConfigurables) {
        return gccConfigurables.absolute(gccConfigurables.getLinker());
    }

    /* renamed from: d */
    public static String m64165d(GccConfigurables gccConfigurables) {
        String strTargetString = gccConfigurables.targetString("crtFilesLocation");
        Intrinsics.checkNotNull(strTargetString);
        return strTargetString;
    }

    /* renamed from: e */
    public static String m64166e(GccConfigurables gccConfigurables) {
        String strTargetString = gccConfigurables.targetString("dynamicLinker");
        Intrinsics.checkNotNull(strTargetString);
        return strTargetString;
    }

    /* renamed from: f */
    public static String m64167f(GccConfigurables gccConfigurables) {
        return gccConfigurables.targetString("gccToolchain");
    }

    /* renamed from: g */
    public static String m64168g(GccConfigurables gccConfigurables) {
        String strTargetString = gccConfigurables.targetString("libGcc");
        Intrinsics.checkNotNull(strTargetString);
        return strTargetString;
    }

    /* renamed from: h */
    public static String m64169h(GccConfigurables gccConfigurables) {
        return gccConfigurables.hostTargetString("linker");
    }

    /* renamed from: i */
    public static List m64170i(GccConfigurables gccConfigurables) {
        return gccConfigurables.targetList("linkerGccFlags");
    }

    /* renamed from: j */
    public static List m64171j(GccConfigurables gccConfigurables) {
        return gccConfigurables.hostTargetList("linkerHostSpecificFlags");
    }
}
