package com.fusion.parser.binary;

import com.fusion.identifiers.MoleculeFileHeader;
import com.fusion.nodes.InterfaceC8820b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public abstract class ConstantsLoader {

    /* renamed from: a */
    public final MoleculeFileHeader.ConstantsStoreMetaInfo f27633a;

    /* renamed from: b */
    public final List f27634b;

    public ConstantsLoader(MoleculeFileHeader.ConstantsStoreMetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        this.f27633a = metaInfo;
        this.f27634b = new ArrayList();
    }

    /* renamed from: b */
    public abstract Object mo33495b(byte[] bArr);

    /* renamed from: c */
    public final int m33496c() {
        return this.f27634b.size();
    }

    /* renamed from: d */
    public final byte m33497d() {
        return this.f27633a.getType();
    }

    /* renamed from: e */
    public final void m33498e(C8868e reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.m33533l(this.f27633a, new Function1<byte[], Unit>() { // from class: com.fusion.parser.binary.ConstantsLoader$load$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
                invoke2(bArr);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull byte[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.f27634b.add(this.this$0.mo33495b(it));
            }
        });
    }

    /* renamed from: f */
    public abstract InterfaceC8820b.b mo33499f(byte b11, C8868e c8868e);

    /* renamed from: g */
    public final Object m33500g(C8868e c8868e) {
        Intrinsics.checkNotNullParameter(c8868e, "<this>");
        return this.f27634b.get(c8868e.m33532k(this.f27633a));
    }
}
