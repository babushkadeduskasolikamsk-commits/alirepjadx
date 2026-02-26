package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.util.AbstractC1614i;

/* renamed from: androidx.appcompat.widget.q */
/* loaded from: classes.dex */
public final class C0666q {

    /* renamed from: a */
    public TextView f2433a;

    /* renamed from: b */
    public TextClassifier f2434b;

    /* renamed from: androidx.appcompat.widget.q$a */
    /* loaded from: classes3.dex */
    public static final class a {
        /* renamed from: a */
        public static TextClassifier m2371a(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    public C0666q(TextView textView) {
        this.f2433a = (TextView) AbstractC1614i.m7168g(textView);
    }

    /* renamed from: a */
    public TextClassifier m2369a() {
        TextClassifier textClassifier = this.f2434b;
        return textClassifier == null ? a.m2371a(this.f2433a) : textClassifier;
    }

    /* renamed from: b */
    public void m2370b(TextClassifier textClassifier) {
        this.f2434b = textClassifier;
    }
}
