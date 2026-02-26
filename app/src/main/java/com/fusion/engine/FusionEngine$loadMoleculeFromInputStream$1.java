package com.fusion.engine;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0012\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m57991d2 = {"<anonymous>", "", "invoke"}, m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
final class FusionEngine$loadMoleculeFromInputStream$1 extends Lambda implements Function0<byte[]> {
    final /* synthetic */ byte[] $bytes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionEngine$loadMoleculeFromInputStream$1(byte[] bArr) {
        super(0);
        this.$bytes = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final byte[] invoke() {
        return this.$bytes;
    }
}
