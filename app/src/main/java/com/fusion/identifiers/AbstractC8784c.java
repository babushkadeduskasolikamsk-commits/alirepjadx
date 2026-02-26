package com.fusion.identifiers;

import kotlin.jvm.internal.Intrinsics;
import p796yx.AbstractC23268d;
import wa0.AbstractC22720a;

/* renamed from: com.fusion.identifiers.c */
/* loaded from: classes4.dex */
public abstract class AbstractC8784c {
    /* renamed from: a */
    public static final MoleculeFileHeader m32991a(byte[] bArr, boolean z11) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (!z11) {
            bArr = AbstractC23268d.m73642c(bArr, 0, 20);
        }
        return (MoleculeFileHeader) AbstractC22720a.f67519c.m72334d(MoleculeFileHeader.INSTANCE.serializer(), bArr);
    }
}
