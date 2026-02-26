package com.aliexpress.aer.notifications.settings.platform.data.repository;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.notifications.settings.platform.data.model.SettingEvent;
import kotlin.coroutines.Continuation;

/* renamed from: com.aliexpress.aer.notifications.settings.platform.data.repository.a */
/* loaded from: classes4.dex */
public interface InterfaceC7157a {

    /* renamed from: a */
    public static final a f22534a = a.f22535a;

    /* renamed from: com.aliexpress.aer.notifications.settings.platform.data.repository.a$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f22535a = new a();

        /* renamed from: a */
        public final InterfaceC7157a m27317a() {
            return new MixerNotificationSettingsRepository(AbstractC4595a.m19235a(C4603d.f16735t.m19289l()));
        }
    }

    /* renamed from: a */
    Object mo27315a(Continuation continuation);

    /* renamed from: b */
    Object mo27316b(SettingEvent settingEvent, Continuation continuation);
}
