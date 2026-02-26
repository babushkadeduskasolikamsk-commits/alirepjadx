package com.aliexpress.aer.notifications.settings.platform.data.repository;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.data.repository.MixerNotificationSettingsRepository", m58029f = "MixerNotificationSettingsRepository.kt", m58030i = {}, m58031l = {28, C16177c9.f47435L}, m58032m = "getNotificationSettings", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerNotificationSettingsRepository$getNotificationSettings$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MixerNotificationSettingsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerNotificationSettingsRepository$getNotificationSettings$1(MixerNotificationSettingsRepository mixerNotificationSettingsRepository, Continuation<? super MixerNotificationSettingsRepository$getNotificationSettings$1> continuation) {
        super(continuation);
        this.this$0 = mixerNotificationSettingsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo27315a(this);
    }
}
