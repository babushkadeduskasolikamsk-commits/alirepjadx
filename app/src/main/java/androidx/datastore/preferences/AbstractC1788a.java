package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.AbstractC1737a;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.datastore.preferences.a */
/* loaded from: classes.dex */
public abstract class AbstractC1788a {
    /* renamed from: a */
    public static final File m8088a(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        return AbstractC1737a.m7914a(context, name + ".preferences_pb");
    }
}
