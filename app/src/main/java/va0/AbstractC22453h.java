package va0;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* renamed from: va0.h */
/* loaded from: classes3.dex */
public abstract class AbstractC22453h {
    /* renamed from: a */
    public static final JsonElement m71695a(C22471z c22471z, String key, Boolean bool) {
        Intrinsics.checkNotNullParameter(c22471z, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return c22471z.m71746b(key, AbstractC22454i.m71698a(bool));
    }

    /* renamed from: b */
    public static final JsonElement m71696b(C22471z c22471z, String key, Number number) {
        Intrinsics.checkNotNullParameter(c22471z, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return c22471z.m71746b(key, AbstractC22454i.m71699b(number));
    }

    /* renamed from: c */
    public static final JsonElement m71697c(C22471z c22471z, String key, String str) {
        Intrinsics.checkNotNullParameter(c22471z, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return c22471z.m71746b(key, AbstractC22454i.m71700c(str));
    }
}
