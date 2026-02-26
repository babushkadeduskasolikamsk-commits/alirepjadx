package com.fusion.parser.binary;

import com.fusion.identifiers.MoleculeFileHeader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.parser.binary.c */
/* loaded from: classes.dex */
public final class C8866c {

    /* renamed from: a */
    public static final C8866c f27638a = new C8866c();

    /* renamed from: a */
    public final ConstantsLoader m33506a(MoleculeFileHeader.ConstantsStoreMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        byte type = info.getType();
        if (type == 3) {
            return new C8871h(info);
        }
        if (type == 13) {
            return new C8865b(info);
        }
        return null;
    }
}
