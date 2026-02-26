package org.jetbrains.kotlin.konan.target;

import java.util.List;

/* renamed from: org.jetbrains.kotlin.konan.target.j */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19941j {
    /* renamed from: a */
    public static List m64182a(ZephyrConfigurables zephyrConfigurables) {
        return zephyrConfigurables.targetList("boardSpecificClangFlags");
    }

    /* renamed from: b */
    public static String m64183b(ZephyrConfigurables zephyrConfigurables) {
        return zephyrConfigurables.targetString("targetAbi");
    }
}
