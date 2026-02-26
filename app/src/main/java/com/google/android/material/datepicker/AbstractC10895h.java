package com.google.android.material.datepicker;

import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.AbstractC10946e0;

/* renamed from: com.google.android.material.datepicker.h */
/* loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC10895h {
    /* renamed from: a */
    public static /* synthetic */ void m38700a(EditText[] editTextArr, View view, boolean z11) {
        for (EditText editText : editTextArr) {
            if (editText.hasFocus()) {
                return;
            }
        }
        AbstractC10946e0.m39127n(view, false);
    }

    /* renamed from: c */
    public static void m38702c(final EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.google.android.material.datepicker.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                AbstractC10895h.m38700a(editTextArr, view, z11);
            }
        };
        for (EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        final EditText editText2 = editTextArr[0];
        editText2.postDelayed(new Runnable() { // from class: com.google.android.material.datepicker.g
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC10946e0.m39131r(editText2, false);
            }
        }, 100L);
    }
}
