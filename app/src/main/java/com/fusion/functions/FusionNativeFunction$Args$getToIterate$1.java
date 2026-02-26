package com.fusion.functions;

import com.fusion.functions.InterfaceC8684c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m57991d2 = {"<anonymous>", "", "invoke"}, m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
final class FusionNativeFunction$Args$getToIterate$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ InterfaceC8684c.a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionNativeFunction$Args$getToIterate$1(InterfaceC8684c.a aVar, int i11) {
        super(0);
        this.this$0 = aVar;
        this.$index = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final Object invoke() {
        return this.this$0.f26836a.m32868b(this.$index, this.this$0.f26838c);
    }
}
