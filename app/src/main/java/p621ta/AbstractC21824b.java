package p621ta;

import android.R;
import android.content.res.ColorStateList;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import com.alibaba.felin.optional.dialog.AbstractC4428c;

/* renamed from: ta.b */
/* loaded from: classes4.dex */
public abstract class AbstractC21824b {
    /* renamed from: a */
    public static void m69739a(CheckBox checkBox, int i11) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{R.attr.state_checked}}, new int[]{AbstractC4428c.m18561g(checkBox.getContext(), R.attr.textColorSecondary), i11}));
    }

    /* renamed from: b */
    public static void m69740b(EditText editText, int i11) {
        editText.setBackgroundTintList(ColorStateList.valueOf(i11));
    }

    /* renamed from: c */
    public static void m69741c(ProgressBar progressBar, int i11) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i11);
        progressBar.setProgressTintList(colorStateListValueOf);
        progressBar.setSecondaryProgressTintList(colorStateListValueOf);
        progressBar.setIndeterminateTintList(colorStateListValueOf);
    }

    /* renamed from: d */
    public static void m69742d(RadioButton radioButton, int i11) {
        radioButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{R.attr.state_checked}}, new int[]{AbstractC4428c.m18561g(radioButton.getContext(), R.attr.textColorSecondary), i11}));
    }
}
