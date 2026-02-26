package androidx.datastore.preferences.core;

import androidx.datastore.preferences.core.AbstractC1794c;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.datastore.preferences.core.d */
/* loaded from: classes.dex */
public abstract class AbstractC1795d {
    /* renamed from: a */
    public static final AbstractC1794c m8110a() {
        return new MutablePreferences(null, true, 1, null);
    }

    /* renamed from: b */
    public static final MutablePreferences m8111b(AbstractC1794c.b... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        MutablePreferences mutablePreferences = new MutablePreferences(null, false, 1, null);
        mutablePreferences.m8095h((AbstractC1794c.b[]) Arrays.copyOf(pairs, pairs.length));
        return mutablePreferences;
    }
}
