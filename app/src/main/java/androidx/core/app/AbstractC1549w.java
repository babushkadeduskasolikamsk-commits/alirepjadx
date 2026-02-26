package androidx.core.app;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;

/* renamed from: androidx.core.app.w */
/* loaded from: classes3.dex */
public abstract class AbstractC1549w {
    /* renamed from: a */
    public static void m6880a(Intent intent, ArrayList arrayList) {
        ClipData clipData = new ClipData(null, new String[]{intent.getType()}, new ClipData.Item(intent.getCharSequenceExtra("android.intent.extra.TEXT"), intent.getStringExtra("android.intent.extra.HTML_TEXT"), null, (Uri) arrayList.get(0)));
        int size = arrayList.size();
        for (int i11 = 1; i11 < size; i11++) {
            clipData.addItem(new ClipData.Item((Uri) arrayList.get(i11)));
        }
        intent.setClipData(clipData);
        intent.addFlags(1);
    }

    /* renamed from: b */
    public static void m6881b(Intent intent) {
        intent.setClipData(null);
        intent.setFlags(intent.getFlags() & (-2));
    }
}
