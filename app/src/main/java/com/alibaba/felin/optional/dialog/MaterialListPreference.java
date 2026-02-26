package com.alibaba.felin.optional.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.preference.ListPreference;
import android.preference.PreferenceManager;
import android.view.View;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes4.dex */
public class MaterialListPreference extends ListPreference {

    /* renamed from: a */
    public Context f15550a;

    /* renamed from: b */
    public MaterialDialog f15551b;

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialListPreference$a */
    public class C4423a implements MaterialDialog.InterfaceC4421h {
        public C4423a() {
        }

        @Override // com.alibaba.felin.optional.dialog.MaterialDialog.InterfaceC4421h
        /* renamed from: a */
        public boolean mo18531a(MaterialDialog materialDialog, View view, int i11, CharSequence charSequence) {
            MaterialListPreference.this.onClick(null, -1);
            if (i11 < 0 || MaterialListPreference.this.getEntryValues() == null) {
                return true;
            }
            String string = MaterialListPreference.this.getEntryValues()[i11].toString();
            if (!MaterialListPreference.this.callChangeListener(string) || !MaterialListPreference.this.isPersistent()) {
                return true;
            }
            MaterialListPreference.this.setValue(string);
            return true;
        }
    }

    @Override // android.preference.DialogPreference
    public Dialog getDialog() {
        return this.f15551b;
    }

    @Override // android.preference.DialogPreference, android.preference.PreferenceManager.OnActivityDestroyListener
    public void onActivityDestroy() {
        super.onActivityDestroy();
        MaterialDialog materialDialog = this.f15551b;
        if (materialDialog == null || !materialDialog.isShowing()) {
            return;
        }
        this.f15551b.dismiss();
    }

    @Override // android.preference.ListPreference
    public void setEntries(CharSequence[] charSequenceArr) {
        super.setEntries(charSequenceArr);
        MaterialDialog materialDialog = this.f15551b;
        if (materialDialog != null) {
            materialDialog.m18502l(charSequenceArr);
        }
    }

    @Override // android.preference.ListPreference
    public void setValue(String str) {
        super.setValue(str);
    }

    @Override // android.preference.DialogPreference
    public void showDialog(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (getEntries() == null || getEntryValues() == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        MaterialDialog.C4417d c4417dM18518o = new MaterialDialog.C4417d(this.f15550a).m18525v(getDialogTitle()).m18510g(getDialogMessage()).m18514k(getDialogIcon()).m18520q(getNegativeButtonText()).m18515l(getEntries()).m18504a(true).m18518o(findIndexOfValue(getValue()), new C4423a());
        View viewOnCreateDialogView = onCreateDialogView();
        if (viewOnCreateDialogView != null) {
            onBindDialogView(viewOnCreateDialogView);
            c4417dM18518o.m18511h(viewOnCreateDialogView, false);
        } else {
            c4417dM18518o.m18510g(getDialogMessage());
        }
        PreferenceManager preferenceManager = getPreferenceManager();
        try {
            Method declaredMethod = preferenceManager.getClass().getDeclaredMethod("registerOnActivityDestroyListener", PreferenceManager.OnActivityDestroyListener.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(preferenceManager, this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        MaterialDialog materialDialogM18505b = c4417dM18518o.m18505b();
        this.f15551b = materialDialogM18505b;
        if (bundle != null) {
            materialDialogM18505b.onRestoreInstanceState(bundle);
        }
        this.f15551b.show();
    }
}
