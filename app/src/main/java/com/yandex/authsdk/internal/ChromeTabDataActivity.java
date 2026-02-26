package com.yandex.authsdk.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m57991d2 = {"Lcom/yandex/authsdk/internal/ChromeTabDataActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "a", "lib_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nChromeTabDataActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChromeTabDataActivity.kt\ncom/yandex/authsdk/internal/ChromeTabDataActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n1855#2,2:35\n*S KotlinDebug\n*F\n+ 1 ChromeTabDataActivity.kt\ncom/yandex/authsdk/internal/ChromeTabDataActivity\n*L\n16#1:35,2\n*E\n"})
/* loaded from: classes5.dex */
public final class ChromeTabDataActivity extends Activity {

    /* renamed from: b */
    public static final String f40064b;

    static {
        String simpleName = ChromeTabDataActivity.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "ChromeTabDataActivity::class.java.simpleName");
        f40064b = simpleName;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        if (extras != null && !extras.isEmpty()) {
            Log.e(f40064b, "Extras in this intent mustn't exists due to security reasons");
            Set<String> setKeySet = extras.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "extras.keySet()");
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                getIntent().removeExtra((String) it.next());
            }
        }
        Intent intent = new Intent(this, (Class<?>) ChromeTabLoginActivity.class);
        intent.setData(getIntent().getData());
        intent.addFlags(335544320);
        startActivity(intent);
        finish();
    }
}
