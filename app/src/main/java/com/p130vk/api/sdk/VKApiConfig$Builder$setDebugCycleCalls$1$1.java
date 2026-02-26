package com.p130vk.api.sdk;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m57992k = 3, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
final class VKApiConfig$Builder$setDebugCycleCalls$1$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ boolean $debugCycleCalls;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VKApiConfig$Builder$setDebugCycleCalls$1$1(boolean z11) {
        super(0);
        this.$debugCycleCalls = z11;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Boolean invoke() {
        return Boolean.valueOf(this.$debugCycleCalls);
    }
}
