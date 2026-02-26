package com.fusion.engine.utils;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.utils.f */
/* loaded from: classes4.dex */
public abstract class AbstractC8662f {
    /* renamed from: a */
    public static final void m32807a(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        InputMethodManager inputMethodManager = (InputMethodManager) ContextCompat.m6908l(editText.getContext(), InputMethodManager.class);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
        editText.clearFocus();
        editText.setSelection(0);
    }
}
