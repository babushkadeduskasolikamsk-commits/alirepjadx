package androidx.core.view;

import android.view.View;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* loaded from: classes3.dex */
public abstract class ViewKt {
    /* renamed from: a */
    public static final Sequence m7415a(View view) {
        return SequencesKt.sequence(new ViewKt$allViews$1(view, null));
    }
}
