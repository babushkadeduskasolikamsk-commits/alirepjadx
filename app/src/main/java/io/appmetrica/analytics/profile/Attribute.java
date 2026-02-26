package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C15564D4;
import io.appmetrica.analytics.impl.C16254fb;
import io.appmetrica.analytics.impl.C16290gm;
import io.appmetrica.analytics.impl.C16408lf;
import io.appmetrica.analytics.impl.C16579sb;

/* loaded from: classes6.dex */
public final class Attribute {
    @NonNull
    public static BirthDateAttribute birthDate() {
        return new BirthDateAttribute();
    }

    @NonNull
    public static BooleanAttribute customBoolean(@NonNull String str) {
        return new BooleanAttribute(str, new C16254fb(), new C16579sb(new C15564D4(100)));
    }

    @NonNull
    public static CounterAttribute customCounter(@NonNull String str) {
        return new CounterAttribute(str, new C16254fb(), new C16579sb(new C15564D4(100)));
    }

    @NonNull
    public static NumberAttribute customNumber(@NonNull String str) {
        return new NumberAttribute(str, new C16254fb(), new C16579sb(new C15564D4(100)));
    }

    @NonNull
    public static StringAttribute customString(@NonNull String str) {
        return new StringAttribute(str, new C16290gm(200, "String attribute \"" + str + "\"", C16408lf.f48101e), new C16254fb(), new C16579sb(new C15564D4(100)));
    }

    @NonNull
    public static GenderAttribute gender() {
        return new GenderAttribute();
    }

    @NonNull
    public static NameAttribute name() {
        return new NameAttribute();
    }

    @NonNull
    public static NotificationsEnabledAttribute notificationsEnabled() {
        return new NotificationsEnabledAttribute();
    }
}
