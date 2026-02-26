package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;
import p315j$.util.Objects;

/* renamed from: androidx.appcompat.widget.m */
/* loaded from: classes3.dex */
public abstract class AbstractC0658m {

    /* renamed from: androidx.appcompat.widget.m$a */
    public static final class a {
        /* renamed from: a */
        public static boolean m2335a(DragEvent dragEvent, TextView textView, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                ViewCompat.m7282o0(textView, new ContentInfoCompat.C1617a(dragEvent.getClipData(), 3).m7186a());
                textView.endBatchEdit();
                return true;
            } catch (Throwable th2) {
                textView.endBatchEdit();
                throw th2;
            }
        }

        /* renamed from: b */
        public static boolean m2336b(DragEvent dragEvent, View view, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            ViewCompat.m7282o0(view, new ContentInfoCompat.C1617a(dragEvent.getClipData(), 3).m7186a());
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m2332a(View view, DragEvent dragEvent) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 31 && i11 >= 24 && dragEvent.getLocalState() == null && ViewCompat.m7217L(view) != null) {
            Activity activityM2334c = m2334c(view);
            if (activityM2334c == null) {
                Objects.toString(view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? a.m2335a(dragEvent, (TextView) view, activityM2334c) : a.m2336b(dragEvent, view, activityM2334c);
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m2333b(TextView textView, int i11) {
        if (Build.VERSION.SDK_INT >= 31 || ViewCompat.m7217L(textView) == null || !(i11 == 16908322 || i11 == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            ViewCompat.m7282o0(textView, new ContentInfoCompat.C1617a(primaryClip, 1).m7188c(i11 != 16908322 ? 1 : 0).m7186a());
        }
        return true;
    }

    /* renamed from: c */
    public static Activity m2334c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
