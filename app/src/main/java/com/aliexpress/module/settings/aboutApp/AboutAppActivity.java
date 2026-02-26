package com.aliexpress.module.settings.aboutApp;

import android.os.Bundle;
import com.aliexpress.framework.base.AEBasicActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p756xs.AbstractC23035a;
import p826zs.C23437a;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/module/settings/aboutApp/AboutAppActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "module-settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class AboutAppActivity extends AEBasicActivity {
    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C23437a c23437aM74181c = C23437a.m74181c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(c23437aM74181c, "inflate(...)");
        setContentView(c23437aM74181c.getRoot());
        if (savedInstanceState == null) {
            m9661l1().m9794r().m10024p(AbstractC23035a.f68388l, new AboutAppFragment()).mo9919h();
        }
    }
}
