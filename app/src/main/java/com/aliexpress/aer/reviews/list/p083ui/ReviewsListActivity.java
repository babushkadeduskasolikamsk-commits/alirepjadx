package com.aliexpress.aer.reviews.list.p083ui;

import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/list/ui/ReviewsListActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class ReviewsListActivity extends CoreActivity {
    public ReviewsListActivity() {
        super(0, 1, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String string;
        Bundle extras;
        Bundle extras2;
        super.onCreate(savedInstanceState);
        setContentView(AbstractC22267e.f66087b);
        if (savedInstanceState == null) {
            Intent intent = getIntent();
            String string2 = (intent == null || (extras2 = intent.getExtras()) == null) ? null : extras2.getString("productId");
            if (string2 == null || StringsKt.isBlank(string2)) {
                finish();
                return;
            }
            Intent intent2 = getIntent();
            if (intent2 == null || (extras = intent2.getExtras()) == null || (string = extras.getString("productSource")) == null) {
                string = "0";
            }
            Bundle extras3 = getIntent().getExtras();
            m9661l1().m9794r().m10025q(AbstractC22266d.f66055d0, ReviewsListFragment.INSTANCE.m27606a(string2, string, extras3 != null ? extras3.getString("mixerId") : null), "ReviewsListFragment").mo9920i();
        }
    }
}
