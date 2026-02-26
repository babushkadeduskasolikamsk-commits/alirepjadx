package org.jetbrains.kotlin.konan.target;

import com.taobao.accs.common.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: org.jetbrains.kotlin.konan.target.a */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19932a {
    /* renamed from: a */
    public static String m64130a(AppleConfigurables appleConfigurables) {
        return appleConfigurables.absolute(appleConfigurables.getAdditionalToolsDir());
    }

    /* renamed from: b */
    public static String m64131b(AppleConfigurables appleConfigurables) {
        return appleConfigurables.hostString("additionalToolsDir");
    }

    /* renamed from: c */
    public static String m64132c(AppleConfigurables appleConfigurables) {
        return appleConfigurables.getTargetTriple().getArchitecture();
    }

    /* renamed from: d */
    public static String m64133d(AppleConfigurables appleConfigurables) {
        String strTargetString = appleConfigurables.targetString("osVersionMin");
        Intrinsics.checkNotNull(strTargetString);
        return strTargetString;
    }

    /* renamed from: e */
    public static String m64134e(AppleConfigurables appleConfigurables) {
        String strTargetString = appleConfigurables.targetString(Constants.KEY_SDK_VERSION);
        Intrinsics.checkNotNull(strTargetString);
        return strTargetString;
    }

    /* renamed from: f */
    public static List m64135f(AppleConfigurables appleConfigurables) {
        return appleConfigurables.targetList("stripFlags");
    }
}
