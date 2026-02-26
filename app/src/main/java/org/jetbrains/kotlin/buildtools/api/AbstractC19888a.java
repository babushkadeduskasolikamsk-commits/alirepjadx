package org.jetbrains.kotlin.buildtools.api;

import org.jetbrains.kotlin.buildtools.api.CompilationService;

/* renamed from: org.jetbrains.kotlin.buildtools.api.a */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19888a {
    static {
        CompilationService.Companion companion = CompilationService.INSTANCE;
    }

    /* renamed from: a */
    public static CompilationService m64121a(ClassLoader classLoader) {
        return CompilationService.INSTANCE.loadImplementation(classLoader);
    }
}
