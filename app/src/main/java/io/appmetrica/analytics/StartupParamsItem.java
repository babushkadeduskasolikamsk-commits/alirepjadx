package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public final class StartupParamsItem {

    /* renamed from: a */
    private final String f45602a;

    /* renamed from: b */
    private final StartupParamsItemStatus f45603b;

    /* renamed from: c */
    private final String f45604c;

    public StartupParamsItem(@Nullable String str, @NonNull StartupParamsItemStatus startupParamsItemStatus, @Nullable String str2) {
        this.f45602a = str;
        this.f45603b = startupParamsItemStatus;
        this.f45604c = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StartupParamsItem.class == obj.getClass()) {
            StartupParamsItem startupParamsItem = (StartupParamsItem) obj;
            if (Objects.equals(this.f45602a, startupParamsItem.f45602a) && this.f45603b == startupParamsItem.f45603b && Objects.equals(this.f45604c, startupParamsItem.f45604c)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public String getErrorDetails() {
        return this.f45604c;
    }

    @Nullable
    public String getId() {
        return this.f45602a;
    }

    @NonNull
    public StartupParamsItemStatus getStatus() {
        return this.f45603b;
    }

    public int hashCode() {
        return Objects.hash(this.f45602a, this.f45603b, this.f45604c);
    }

    @NonNull
    public String toString() {
        return "StartupParamsItem{id='" + this.f45602a + "', status=" + this.f45603b + ", errorDetails='" + this.f45604c + "'}";
    }
}
