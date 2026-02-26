package com.fusion.parser.binary;

import com.fusion.identifiers.MoleculeFileHeader;
import com.fusion.nodes.InterfaceC8820b;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.parser.binary.b */
/* loaded from: classes4.dex */
public final class C8865b extends ConstantsLoader {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8865b(MoleculeFileHeader.ConstantsStoreMetaInfo metaInfo) {
        super(metaInfo);
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
    }

    @Override // com.fusion.parser.binary.ConstantsLoader
    /* renamed from: f */
    public InterfaceC8820b.b mo33499f(byte b11, C8868e reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (b11 != 13) {
            return null;
        }
        return new InterfaceC8820b.b.c((byte[]) m33500g(reader));
    }

    @Override // com.fusion.parser.binary.ConstantsLoader
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public byte[] mo33495b(byte[] byteArray) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        return byteArray;
    }
}
