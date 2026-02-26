package com.p118ta.utdid2.core.persistent;

import java.util.Map;

/* loaded from: classes.dex */
public interface MySharedPreferences {

    public interface MyEditor {
        MyEditor clear();

        boolean commit();

        MyEditor putBoolean(String str, boolean z11);

        MyEditor putFloat(String str, float f11);

        MyEditor putInt(String str, int i11);

        MyEditor putLong(String str, long j11);

        MyEditor putString(String str, String str2);

        MyEditor remove(String str);
    }

    /* loaded from: classes5.dex */
    public interface OnSharedPreferenceChangeListener {
        void onSharedPreferenceChanged(MySharedPreferences mySharedPreferences, String str);
    }

    boolean checkFile();

    boolean contains(String str);

    MyEditor edit();

    Map<String, ?> getAll();

    boolean getBoolean(String str, boolean z11);

    float getFloat(String str, float f11);

    int getInt(String str, int i11);

    long getLong(String str, long j11);

    String getString(String str, String str2);

    void registerOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener onSharedPreferenceChangeListener);

    void unregisterOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener onSharedPreferenceChangeListener);
}
