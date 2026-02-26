package com.fusion.core.runtime.rendering;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import p761xx.C23048a;

@Metadata(m57990d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m57991d2 = {"Lxx/a;", "invoke-rF2u4tw", "()B", "<anonymous>"}, m57992k = 3, m57993mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FusionAtomRenderingProvider$Companion$noRenderings$2 extends Lambda implements Function0<C23048a> {
    public static final FusionAtomRenderingProvider$Companion$noRenderings$2 INSTANCE = new FusionAtomRenderingProvider$Companion$noRenderings$2();

    public FusionAtomRenderingProvider$Companion$noRenderings$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ C23048a invoke() {
        return C23048a.m73007a(m74278invokerF2u4tw());
    }

    /* renamed from: invoke-rF2u4tw, reason: not valid java name */
    public final byte m74278invokerF2u4tw() {
        throw new IllegalStateException("No renderings could be registered with this provider");
    }
}
