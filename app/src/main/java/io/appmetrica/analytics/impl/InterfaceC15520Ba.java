package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.ExternalAttribution;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Ba */
/* loaded from: classes6.dex */
public interface InterfaceC15520Ba extends InterfaceC16678wa, InterfaceC16580sc {
    /* renamed from: a */
    void mo53663a(@Nullable Activity activity);

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    /* synthetic */ void mo53664a(@Nullable Location location);

    /* renamed from: a */
    void mo53665a(@NonNull AnrListener anrListener);

    /* renamed from: a */
    void mo53666a(@NonNull ExternalAttribution externalAttribution);

    /* renamed from: a */
    void mo53667a(@NonNull C15683Hn c15683Hn);

    /* renamed from: a */
    void mo53668a(@NonNull EnumC16492p enumC16492p);

    @Override // io.appmetrica.analytics.impl.InterfaceC16678wa
    /* renamed from: a */
    /* synthetic */ void mo53669a(@NonNull String str);

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    /* synthetic */ void mo53670a(String str, String str2);

    /* renamed from: a */
    void mo53671a(@NonNull String str, boolean z11);

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    /* synthetic */ void mo53672a(boolean z11);

    /* renamed from: b */
    void mo53673b(@Nullable Activity activity);

    /* renamed from: b */
    void mo53674b(@NonNull String str);

    @Override // io.appmetrica.analytics.impl.InterfaceC16678wa
    /* renamed from: b */
    /* synthetic */ void mo53675b(@NonNull String str, @Nullable String str2);

    @Override // io.appmetrica.analytics.impl.InterfaceC16678wa
    /* renamed from: b */
    /* synthetic */ boolean mo53676b();

    /* renamed from: c */
    void mo53677c();

    /* renamed from: e */
    List<String> mo53678e();
}
