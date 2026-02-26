package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import com.google.common.collect.AbstractC11593e1;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.g1 */
/* loaded from: classes.dex */
public final class SharedPreferencesEditorC9314g1 implements SharedPreferences.Editor {

    /* renamed from: a */
    public boolean f29055a;

    /* renamed from: b */
    public final Set f29056b;

    /* renamed from: c */
    public final Map f29057c;

    /* renamed from: d */
    public final /* synthetic */ SharedPreferencesC9331h1 f29058d;

    public /* synthetic */ SharedPreferencesEditorC9314g1(SharedPreferencesC9331h1 sharedPreferencesC9331h1, byte[] bArr) {
        Objects.requireNonNull(sharedPreferencesC9331h1);
        this.f29058d = sharedPreferencesC9331h1;
        this.f29055a = false;
        this.f29056b = new HashSet();
        this.f29057c = new HashMap();
    }

    /* renamed from: a */
    public final void m34947a(String str, Object obj) {
        if (obj != null) {
            this.f29057c.put(str, obj);
        } else {
            remove(str);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.f29055a = true;
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        if (this.f29055a) {
            this.f29058d.m34972a().clear();
        }
        SharedPreferencesC9331h1 sharedPreferencesC9331h1 = this.f29058d;
        Set set = this.f29056b;
        sharedPreferencesC9331h1.m34972a().keySet().removeAll(set);
        Map map = this.f29057c;
        for (Map.Entry entry : map.entrySet()) {
            sharedPreferencesC9331h1.m34972a().put((String) entry.getKey(), entry.getValue());
        }
        for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : sharedPreferencesC9331h1.m34973b()) {
            AbstractC11593e1 it = Sets.m41292h(set, map.keySet()).iterator();
            while (it.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC9331h1, (String) it.next());
            }
        }
        return (!this.f29055a && set.isEmpty() && map.isEmpty()) ? false : true;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z11) {
        m34947a(str, Boolean.valueOf(z11));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f11) {
        m34947a(str, Float.valueOf(f11));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i11) {
        m34947a(str, Integer.valueOf(i11));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j11) {
        m34947a(str, Long.valueOf(j11));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        m34947a(str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        m34947a(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        this.f29056b.add(str);
        return this;
    }
}
