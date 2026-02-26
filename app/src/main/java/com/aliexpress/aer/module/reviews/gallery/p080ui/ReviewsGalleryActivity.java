package com.aliexpress.aer.module.reviews.gallery.p080ui;

import android.os.Bundle;
import com.aliexpress.module.productdesc.service.pojo.Block;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import ml.AbstractC19190b;
import ml.AbstractC19191c;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/ReviewsGalleryActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "args", "h2", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class ReviewsGalleryActivity extends CoreActivity {
    public ReviewsGalleryActivity() {
        super(0, 1, null);
    }

    /* renamed from: h2 */
    public final void m26929h2(Bundle args) {
        String string = args.getString(ShareConstants.SHARE_TITLE);
        String string2 = args.getString("productId");
        Long longOrNull = string2 != null ? StringsKt.toLongOrNull(string2) : null;
        String string3 = args.getString("productSource");
        m9661l1().m9794r().m10024p(AbstractC19190b.f55951k, ReviewsGalleryFragment.INSTANCE.m27012a(string, longOrNull, string3 != null ? StringsKt.toLongOrNull(string3) : null, args.getString("totalCount"), args.getString("position"), args.getString("paginationPageSize"), args.getString(Block.BLOCK_TYPE_MEDIA), args.getString("mixerId"), args.getString("mixerEventName"), args.getBoolean("needLeftTopBarButton", true), args.getBoolean("isMuted", true), args.getString("output"))).mo9920i();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(AbstractC19191c.f55970d);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            finish();
        } else {
            m26929h2(extras);
        }
    }
}
