package c20;

import android.content.ContentResolver;
import android.provider.Settings;

/* renamed from: c20.a */
/* loaded from: classes5.dex */
public class C3570a {
    /* renamed from: a */
    public float m15533a(ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
    }
}
