package com.aliexpress.aer.login.p077ui;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.TranslationProvider", m58029f = "TranslationProvider.kt", m58030i = {}, m58031l = {36}, m58032m = "loadTranslations", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class TranslationProvider$loadTranslations$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranslationProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslationProvider$loadTranslations$1(TranslationProvider translationProvider, Continuation<? super TranslationProvider$loadTranslations$1> continuation) {
        super(continuation);
        this.this$0 = translationProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23379i(null, this);
    }
}
