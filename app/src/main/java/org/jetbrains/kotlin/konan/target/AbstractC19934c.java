package org.jetbrains.kotlin.konan.target;

import java.util.List;

/* renamed from: org.jetbrains.kotlin.konan.target.c */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19934c {
    /* renamed from: a */
    public static String m64140a(Configurables configurables) {
        return configurables.absolute(configurables.getLlvmHome());
    }

    /* renamed from: b */
    public static String m64141b(Configurables configurables) {
        return configurables.absolute(configurables.getTargetSysRoot());
    }

    /* renamed from: c */
    public static String m64142c(Configurables configurables) {
        return configurables.absolute(configurables.getTargetToolchain());
    }

    /* renamed from: d */
    public static List m64143d(Configurables configurables) {
        return configurables.targetList("additionalCacheFlags");
    }

    /* renamed from: e */
    public static List m64144e(Configurables configurables) {
        return configurables.hostList("cacheableTargets");
    }

    /* renamed from: f */
    public static String m64145f(Configurables configurables) {
        return configurables.hostString("libffiDir");
    }

    /* renamed from: g */
    public static List m64146g(Configurables configurables) {
        return configurables.targetList("linkerDynamicFlags");
    }

    /* renamed from: h */
    public static List m64147h(Configurables configurables) {
        return configurables.targetList("linkerKonanFlags");
    }

    /* renamed from: i */
    public static List m64148i(Configurables configurables) {
        return configurables.targetList("linkerNoDebugFlags");
    }

    /* renamed from: j */
    public static List m64149j(Configurables configurables) {
        return configurables.targetList("linkerOptimizationFlags");
    }

    /* renamed from: k */
    public static String m64150k(Configurables configurables) {
        return configurables.hostString("llvmHome");
    }

    /* renamed from: l */
    public static String m64151l(Configurables configurables) {
        return configurables.targetString("llvmInlineThreshold");
    }

    /* renamed from: m */
    public static String m64152m(Configurables configurables) {
        return configurables.hostString("llvmVersion");
    }

    /* renamed from: n */
    public static List m64153n(Configurables configurables) {
        return configurables.targetList("runtimeDefinitions");
    }

    /* renamed from: o */
    public static String m64154o(Configurables configurables) {
        return configurables.targetString("targetCpu");
    }

    /* renamed from: p */
    public static String m64155p(Configurables configurables) {
        return configurables.targetString("targetCpuFeatures");
    }

    /* renamed from: q */
    public static String m64156q(Configurables configurables) {
        return configurables.targetString("targetSysRoot");
    }

    /* renamed from: r */
    public static String m64157r(Configurables configurables) {
        return configurables.hostTargetString("targetToolchain");
    }

    /* renamed from: s */
    public static TargetTriple m64158s(Configurables configurables) {
        TargetTriple targetTripleFromString;
        String strTargetString = configurables.targetString("targetTriple");
        if (strTargetString != null && (targetTripleFromString = TargetTriple.INSTANCE.fromString(strTargetString)) != null) {
            return targetTripleFromString;
        }
        throw new IllegalStateException(("quadruple for " + configurables.getTarget() + " is not set.").toString());
    }
}
