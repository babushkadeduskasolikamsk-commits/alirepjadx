package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.measurement.h1 */
/* loaded from: classes5.dex */
public final class SharedPreferencesC9331h1 implements SharedPreferences {

    /* renamed from: a */
    public final Map f29079a = new HashMap();

    /* renamed from: b */
    public final Set f29080b = new HashSet();

    /* renamed from: a */
    public final /* synthetic */ Map m34972a() {
        return this.f29079a;
    }

    /* renamed from: b */
    public final /* synthetic */ Set m34973b() {
        return this.f29080b;
    }

    /* renamed from: c */
    public final Object m34974c(String str, Object obj) {
        Object obj2 = this.f29079a.get(str);
        return obj2 != null ? obj2 : obj;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return this.f29079a.containsKey(str);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC9314g1(this, null);
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        return this.f29079a;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z11) {
        return ((Boolean) m34974c(str, Boolean.valueOf(z11))).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f11) {
        return ((Float) m34974c(str, Float.valueOf(f11))).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i11) {
        return ((Integer) m34974c(str, Integer.valueOf(i11))).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j11) {
        return ((Long) m34974c(str, Long.valueOf(j11))).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return (String) m34974c(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        return (Set) m34974c(str, set);
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f29080b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f29080b.remove(onSharedPreferenceChangeListener);
    }
}
