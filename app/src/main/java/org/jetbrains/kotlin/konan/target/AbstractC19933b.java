package org.jetbrains.kotlin.konan.target;

import java.util.List;

/* renamed from: org.jetbrains.kotlin.konan.target.b */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19933b {
    /* renamed from: a */
    public static List m64136a(ClangFlags clangFlags) {
        return clangFlags.targetList("clangDebugFlags");
    }

    /* renamed from: b */
    public static List m64137b(ClangFlags clangFlags) {
        return clangFlags.targetList("clangFlags");
    }

    /* renamed from: c */
    public static List m64138c(ClangFlags clangFlags) {
        return clangFlags.targetList("clangNooptFlags");
    }

    /* renamed from: d */
    public static List m64139d(ClangFlags clangFlags) {
        return clangFlags.targetList("clangOptFlags");
    }
}
