package p320j3;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.emoji2.text.EmojiCompat;

/* renamed from: j3.h */
/* loaded from: classes.dex */
public class C17395h implements TransformationMethod {

    /* renamed from: a */
    public final TransformationMethod f50381a;

    public C17395h(TransformationMethod transformationMethod) {
        this.f50381a = transformationMethod;
    }

    /* renamed from: a */
    public TransformationMethod m56625a() {
        return this.f50381a;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f50381a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || EmojiCompat.m9172c().m9178e() != 1) ? charSequence : EmojiCompat.m9172c().m9185p(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z11, int i11, Rect rect) {
        TransformationMethod transformationMethod = this.f50381a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z11, i11, rect);
        }
    }
}
