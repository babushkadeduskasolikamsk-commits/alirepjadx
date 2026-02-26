package com.aliexpress.app.main;

import android.content.Intent;
import android.view.MenuItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.app.main.l */
/* loaded from: classes4.dex */
public abstract class AbstractC7791l {
    /* renamed from: a */
    public static final String m29338a(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "<this>");
        Intent intent = menuItem.getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("tag") : null;
        if (stringExtra != null) {
            return stringExtra;
        }
        CharSequence title = menuItem.getTitle();
        throw new IllegalArgumentException(("Item " + ((Object) title) + " (id " + menuItem.getItemId() + ") tag is not registered").toString());
    }
}
