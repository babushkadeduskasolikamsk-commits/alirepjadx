package com.aliexpress.aer.notifications.settings.platform.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.data.repository.MixerNotificationSettingsRepository", m58029f = "MixerNotificationSettingsRepository.kt", m58030i = {0, 1}, m58031l = {53, 69}, m58032m = "setSettingToggle", m58033n = {"event", "event"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class MixerNotificationSettingsRepository$setSettingToggle$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MixerNotificationSettingsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerNotificationSettingsRepository$setSettingToggle$1(MixerNotificationSettingsRepository mixerNotificationSettingsRepository, Continuation<? super MixerNotificationSettingsRepository$setSettingToggle$1> continuation) {
        super(continuation);
        this.this$0 = mixerNotificationSettingsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo27316b(null, this);
    }
}
