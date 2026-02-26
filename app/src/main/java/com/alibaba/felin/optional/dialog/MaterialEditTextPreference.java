package com.alibaba.felin.optional.dialog;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.preference.EditTextPreference;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p549ra.AbstractC20718h;
import p621ta.AbstractC21824b;

/* loaded from: classes4.dex */
public class MaterialEditTextPreference extends EditTextPreference {

    /* renamed from: a */
    public int f15546a;

    /* renamed from: b */
    public MaterialDialog f15547b;

    /* renamed from: c */
    public final MaterialDialog.AbstractC4418e f15548c;

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialEditTextPreference$a */
    public class DialogInterfaceOnShowListenerC4422a implements DialogInterface.OnShowListener {
        public DialogInterfaceOnShowListenerC4422a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            if (MaterialEditTextPreference.this.getEditText().getText().length() > 0) {
                MaterialEditTextPreference.this.getEditText().setSelection(MaterialEditTextPreference.this.getEditText().length());
            }
        }
    }

    /* renamed from: a */
    public final void m18532a(Dialog dialog) {
        dialog.getWindow().setSoftInputMode(5);
    }

    @Override // android.preference.DialogPreference
    public Dialog getDialog() {
        return this.f15547b;
    }

    @Override // android.preference.DialogPreference, android.preference.PreferenceManager.OnActivityDestroyListener
    public void onActivityDestroy() {
        super.onActivityDestroy();
        MaterialDialog materialDialog = this.f15547b;
        if (materialDialog == null || !materialDialog.isShowing()) {
            return;
        }
        this.f15547b.dismiss();
    }

    @Override // android.preference.EditTextPreference
    public void onAddEditTextToDialogView(View view, EditText editText) {
        if (editText.getParent() != null) {
            ((ViewGroup) getEditText().getParent()).removeView(editText);
        }
        ((ViewGroup) view).addView(editText, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // android.preference.EditTextPreference, android.preference.DialogPreference
    public void onBindDialogView(View view) {
        getEditText().setText("");
        if (getText() != null) {
            getEditText().setText(getText());
        }
        ViewParent parent = getEditText().getParent();
        if (parent != view) {
            if (parent != null) {
                ((ViewGroup) parent).removeView(getEditText());
            }
            onAddEditTextToDialogView(view, getEditText());
        }
    }

    @Override // android.preference.EditTextPreference, android.preference.DialogPreference
    public void showDialog(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        MaterialDialog.C4417d c4417dM18524u = new MaterialDialog.C4417d(getContext()).m18525v(getDialogTitle()).m18514k(getDialogIcon()).m18522s(getPositiveButtonText()).m18520q(getNegativeButtonText()).m18506c(this.f15548c).m18512i(this).m18510g(getDialogMessage()).m18524u(new DialogInterfaceOnShowListenerC4422a());
        View viewInflate = LayoutInflater.from(getContext()).inflate(AbstractC20718h.f61060i, (ViewGroup) null);
        onBindDialogView(viewInflate);
        AbstractC21824b.m69740b(getEditText(), this.f15546a);
        TextView textView = (TextView) viewInflate.findViewById(R.id.message);
        if (getDialogMessage() == null || getDialogMessage().toString().length() <= 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(getDialogMessage());
        }
        c4417dM18524u.m18511h(viewInflate, false);
        PreferenceManager preferenceManager = getPreferenceManager();
        try {
            Method declaredMethod = preferenceManager.getClass().getDeclaredMethod("registerOnActivityDestroyListener", PreferenceManager.OnActivityDestroyListener.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(preferenceManager, this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        MaterialDialog materialDialogM18505b = c4417dM18524u.m18505b();
        this.f15547b = materialDialogM18505b;
        if (bundle != null) {
            materialDialogM18505b.onRestoreInstanceState(bundle);
        }
        m18532a(this.f15547b);
        this.f15547b.show();
    }
}
