package com.aliexpress.aer.adultSettings.userSettingsUpdateHandler;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.b */
/* loaded from: classes4.dex */
public final class C4582b {

    /* renamed from: a */
    public final UserSettingsUpdateHandlerResponseData f16661a;

    public C4582b(UserSettingsUpdateHandlerResponseData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f16661a = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4582b) && Intrinsics.areEqual(this.f16661a, ((C4582b) obj).f16661a);
    }

    public int hashCode() {
        return this.f16661a.hashCode();
    }

    public String toString() {
        return "Success(data=" + this.f16661a + ")";
    }
}
