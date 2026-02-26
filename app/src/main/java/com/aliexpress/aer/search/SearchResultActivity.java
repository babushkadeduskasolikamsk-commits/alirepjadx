package com.aliexpress.aer.search;

import android.os.Bundle;
import com.aliexpress.aer.core.localization.LocaleActivity;
import hn.C15182a;
import hn.C15183b;
import kotlin.Metadata;
import p271hi.AbstractC15142f;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/search/SearchResultActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "F", "a", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class SearchResultActivity extends LocaleActivity {
    public SearchResultActivity() {
        super(0, 1, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        boolean booleanExtra = getIntent().getBooleanExtra("openNewCategorySearch", false);
        if (AbstractC15142f.m52876d(null, 1, null)) {
            super.onCreate(savedInstanceState);
            if (booleanExtra) {
                C15182a.m52971e(this, getIntent());
            } else {
                C15183b.m52976d(this, getIntent());
            }
            finish();
            return;
        }
        super.onCreate(savedInstanceState);
        if (booleanExtra) {
            C15182a.f44875a.m52975d(this);
        } else {
            C15183b.f44876a.m52980e(this);
        }
    }
}
