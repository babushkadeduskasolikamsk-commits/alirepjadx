package com.aliexpress.app;

import android.content.SharedPreferences;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.Map;
import java.util.Set;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;

/* renamed from: com.aliexpress.app.p */
/* loaded from: classes.dex */
public class SharedPreferencesC7822p implements SharedPreferences {

    /* renamed from: a */
    public final SharedPreferences f23947a;

    /* renamed from: com.aliexpress.app.p$a */
    public static class a implements SharedPreferences.Editor {

        /* renamed from: a */
        public final SharedPreferences.Editor f23948a;

        /* renamed from: b */
        public final SharedPreferences f23949b;

        public a(SharedPreferences.Editor editor, SharedPreferences sharedPreferences) {
            this.f23948a = editor;
            this.f23949b = sharedPreferences;
        }

        /* renamed from: a */
        public final boolean m29401a() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zCommit = this.f23948a.commit();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS) {
                AbstractC8190i.m30865c("SharedPreferencesWrapper", "cost too much time:" + jCurrentTimeMillis2, new Object[0]);
            }
            return zCommit;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.f23948a.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            return this.f23948a.clear();
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return m29401a();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z11) {
            return this.f23948a.putBoolean(str, z11);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f11) {
            return this.f23948a.putFloat(str, f11);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i11) {
            return this.f23948a.putInt(str, i11);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j11) {
            return this.f23948a.putLong(str, j11);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            return this.f23948a.putString(str, str2);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set set) {
            return this.f23948a.putStringSet(str, set);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            return this.f23948a.remove(str);
        }
    }

    public SharedPreferencesC7822p(SharedPreferences sharedPreferences) {
        this.f23947a = sharedPreferences;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return this.f23947a.contains(str);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new a(this.f23947a.edit(), this.f23947a);
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        return this.f23947a.getAll();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z11) {
        return this.f23947a.getBoolean(str, z11);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f11) {
        return this.f23947a.getFloat(str, f11);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i11) {
        return this.f23947a.getInt(str, i11);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j11) {
        return this.f23947a.getLong(str, j11);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return this.f23947a.getString(str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        return this.f23947a.getStringSet(str, set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f23947a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f23947a.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
