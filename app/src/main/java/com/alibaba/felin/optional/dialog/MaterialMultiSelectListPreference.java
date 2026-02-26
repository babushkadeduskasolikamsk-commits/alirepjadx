package com.alibaba.felin.optional.dialog;

import android.annotation.TargetApi;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.preference.MultiSelectListPreference;
import android.preference.PreferenceManager;
import android.view.View;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;

@TargetApi(11)
/* loaded from: classes4.dex */
public class MaterialMultiSelectListPreference extends MultiSelectListPreference {

    /* renamed from: a */
    public Context f15553a;

    /* renamed from: b */
    public MaterialDialog f15554b;

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialMultiSelectListPreference$a */
    public class C4424a implements MaterialDialog.InterfaceC4420g {
        public C4424a() {
        }

        @Override // com.alibaba.felin.optional.dialog.MaterialDialog.InterfaceC4420g
        /* renamed from: a */
        public boolean mo18530a(MaterialDialog materialDialog, Integer[] numArr, CharSequence[] charSequenceArr) {
            MaterialMultiSelectListPreference.this.onClick(null, -1);
            materialDialog.dismiss();
            HashSet hashSet = new HashSet();
            for (Integer num : numArr) {
                hashSet.add(MaterialMultiSelectListPreference.this.getEntryValues()[num.intValue()].toString());
            }
            if (!MaterialMultiSelectListPreference.this.callChangeListener(hashSet)) {
                return true;
            }
            MaterialMultiSelectListPreference.this.setValues(hashSet);
            return true;
        }
    }

    @Override // android.preference.DialogPreference
    public Dialog getDialog() {
        return this.f15554b;
    }

    @Override // android.preference.DialogPreference, android.preference.PreferenceManager.OnActivityDestroyListener
    public void onActivityDestroy() {
        super.onActivityDestroy();
        MaterialDialog materialDialog = this.f15554b;
        if (materialDialog == null || !materialDialog.isShowing()) {
            return;
        }
        this.f15554b.dismiss();
    }

    @Override // android.preference.MultiSelectListPreference
    public void setEntries(CharSequence[] charSequenceArr) {
        super.setEntries(charSequenceArr);
        MaterialDialog materialDialog = this.f15554b;
        if (materialDialog != null) {
            materialDialog.m18502l(charSequenceArr);
        }
    }

    @Override // android.preference.DialogPreference
    public void showDialog(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        for (String str : getValues()) {
            if (findIndexOfValue(str) >= 0) {
                arrayList.add(Integer.valueOf(findIndexOfValue(str)));
            }
        }
        MaterialDialog.C4417d c4417dM18512i = new MaterialDialog.C4417d(this.f15553a).m18525v(getDialogTitle()).m18510g(getDialogMessage()).m18514k(getDialogIcon()).m18520q(getNegativeButtonText()).m18522s(getPositiveButtonText()).m18515l(getEntries()).m18517n((Integer[]) arrayList.toArray(new Integer[arrayList.size()]), new C4424a()).m18512i(this);
        View viewOnCreateDialogView = onCreateDialogView();
        if (viewOnCreateDialogView != null) {
            onBindDialogView(viewOnCreateDialogView);
            c4417dM18512i.m18511h(viewOnCreateDialogView, false);
        } else {
            c4417dM18512i.m18510g(getDialogMessage());
        }
        PreferenceManager preferenceManager = getPreferenceManager();
        try {
            Method declaredMethod = preferenceManager.getClass().getDeclaredMethod("registerOnActivityDestroyListener", PreferenceManager.OnActivityDestroyListener.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(preferenceManager, this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        MaterialDialog materialDialogM18505b = c4417dM18512i.m18505b();
        this.f15554b = materialDialogM18505b;
        if (bundle != null) {
            materialDialogM18505b.onRestoreInstanceState(bundle);
        }
        this.f15554b.show();
    }
}
