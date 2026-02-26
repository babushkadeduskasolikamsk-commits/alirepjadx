package com.fusion.parser.binary;

import com.fusion.identifiers.MoleculeFileHeader;
import com.fusion.nodes.InterfaceC8820b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.fusion.parser.binary.h */
/* loaded from: classes.dex */
public final class C8871h extends ConstantsLoader {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8871h(MoleculeFileHeader.ConstantsStoreMetaInfo metaInfo) {
        super(metaInfo);
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
    }

    @Override // com.fusion.parser.binary.ConstantsLoader
    /* renamed from: f */
    public InterfaceC8820b.b mo33499f(byte b11, C8868e reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (b11 != 3) {
            return null;
        }
        return new InterfaceC8820b.b.l((String) m33500g(reader));
    }

    @Override // com.fusion.parser.binary.ConstantsLoader
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public String mo33495b(byte[] byteArray) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        return StringsKt.decodeToString(byteArray);
    }
}
