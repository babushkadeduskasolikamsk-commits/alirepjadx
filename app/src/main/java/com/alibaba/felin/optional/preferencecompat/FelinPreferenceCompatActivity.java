package com.alibaba.felin.optional.preferencecompat;

import android.content.res.Configuration;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDelegate;

/* loaded from: classes4.dex */
public abstract class FelinPreferenceCompatActivity extends PreferenceActivity {

    /* renamed from: a */
    public AppCompatDelegate f15913a;

    /* renamed from: a */
    public final AppCompatDelegate m18782a() {
        if (this.f15913a == null) {
            this.f15913a = AppCompatDelegate.m1356h(this, null);
        }
        return this.f15913a;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m18782a().mo1375e(view, layoutParams);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return m18782a().mo1382q();
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        m18782a().mo1385u();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m18782a().mo1386w(configuration);
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m18782a().mo1384t();
        m18782a().mo1387x(bundle);
        super.onCreate(bundle);
    }

    @Override // android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m18782a().mo1388y();
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        m18782a().mo1389z(bundle);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m18782a().mo1363A();
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m18782a().mo1366D();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i11) {
        super.onTitleChanged(charSequence, i11);
        m18782a().mo1374N(charSequence);
    }

    @Override // android.app.Activity
    public void setContentView(int i11) {
        m18782a().mo1368H(i11);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m18782a().mo1369I(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m18782a().mo1370J(view, layoutParams);
    }
}
