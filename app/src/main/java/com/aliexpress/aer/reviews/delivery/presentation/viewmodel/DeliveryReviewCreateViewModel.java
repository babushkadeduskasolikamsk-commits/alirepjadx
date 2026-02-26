package com.aliexpress.aer.reviews.delivery.presentation.viewmodel;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.reviews.delivery.data.pojo.CreateDeliveryReviewStaticText;
import com.aliexpress.aer.reviews.delivery.data.pojo.GetDeliveryReviewConfigResponse;
import com.aliexpress.aer.reviews.delivery.data.repository.InterfaceC7188a;
import com.aliexpress.aer.reviews.delivery.data.repository.InterfaceC7189b;
import com.aliexpress.aer.reviews.delivery.p082ui.InterfaceC7214a;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.InterfaceC7190a;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.InterfaceC7194e;
import com.aliexpress.aer.reviews.product.p084ui.InterfaceC7297c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import kotlinx.coroutines.flow.InterfaceC18369w0;

/* loaded from: classes4.dex */
public final class DeliveryReviewCreateViewModel extends AbstractC2165o0 implements InterfaceC7297c, InterfaceC7214a {

    /* renamed from: d */
    public final InterfaceC7188a f22606d;

    /* renamed from: e */
    public final InterfaceC7189b f22607e;

    /* renamed from: f */
    public final InterfaceC18367v0 f22608f;

    /* renamed from: g */
    public final InterfaceC18369w0 f22609g;

    /* renamed from: h */
    public String f22610h;

    /* renamed from: i */
    public float f22611i;

    /* renamed from: j */
    public List f22612j;

    public DeliveryReviewCreateViewModel(InterfaceC7188a configRepository, InterfaceC7189b createRepository) {
        Intrinsics.checkNotNullParameter(configRepository, "configRepository");
        Intrinsics.checkNotNullParameter(createRepository, "createRepository");
        this.f22606d = configRepository;
        this.f22607e = createRepository;
        this.f22608f = AbstractC18290b1.m58764b(0, 0, null, 7, null);
        this.f22609g = AbstractC18311i1.m58842a(InterfaceC7190a.b.f22614a);
        this.f22612j = new ArrayList();
    }

    @Override // com.aliexpress.aer.reviews.delivery.p082ui.InterfaceC7214a
    /* renamed from: B */
    public void mo27410B(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        if (this.f22612j.contains(id2)) {
            return;
        }
        this.f22612j.add(id2);
    }

    /* renamed from: X */
    public final void m27411X() {
        InterfaceC7194e aVar;
        CreateDeliveryReviewStaticText createDeliveryReviewStaticTextM27417d0 = m27417d0();
        if (createDeliveryReviewStaticTextM27417d0 == null) {
            return;
        }
        String str = this.f22610h;
        if (str == null || str.length() == 0) {
            aVar = InterfaceC7194e.b.f22623a;
        } else {
            aVar = new InterfaceC7194e.a(createDeliveryReviewStaticTextM27417d0.getCloseReviewSheetTitle(), createDeliveryReviewStaticTextM27417d0.getCloseReviewSheetSubtitle(), createDeliveryReviewStaticTextM27417d0.getCloseReviewSheetButtonTitleClose(), createDeliveryReviewStaticTextM27417d0.getCloseReviewSheetButtonTitleContinue());
        }
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new DeliveryReviewCreateViewModel$closeScreen$1(this, aVar, null), 3, null);
    }

    /* renamed from: Y */
    public final GetDeliveryReviewConfigResponse m27412Y() {
        Object value = this.f22609g.getValue();
        InterfaceC7190a.c cVar = value instanceof InterfaceC7190a.c ? (InterfaceC7190a.c) value : null;
        if (cVar != null) {
            return cVar.m27424a();
        }
        return null;
    }

    /* renamed from: Z */
    public final InterfaceC18294d m27413Z() {
        return this.f22609g;
    }

    /* renamed from: a0 */
    public final InterfaceC18294d m27414a0() {
        return this.f22608f;
    }

    /* renamed from: b0 */
    public final float m27415b0() {
        return this.f22611i;
    }

    /* renamed from: c0 */
    public final List m27416c0() {
        return this.f22612j;
    }

    /* renamed from: d0 */
    public final CreateDeliveryReviewStaticText m27417d0() {
        GetDeliveryReviewConfigResponse getDeliveryReviewConfigResponseM27412Y = m27412Y();
        if (getDeliveryReviewConfigResponseM27412Y != null) {
            return getDeliveryReviewConfigResponseM27412Y.getStaticText();
        }
        return null;
    }

    /* renamed from: e0 */
    public final void m27418e0(Long l11) {
        if (l11 != null) {
            long jLongValue = l11.longValue();
            if (this.f22609g.getValue() instanceof InterfaceC7190a.c) {
                return;
            }
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), C18527z0.m59437b(), null, new DeliveryReviewCreateViewModel$loadConfig$1(this, jLongValue, null), 2, null);
        }
    }

    /* renamed from: f0 */
    public final void m27419f0(long j11) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), C18527z0.m59437b(), null, new DeliveryReviewCreateViewModel$publishReview$1(this, j11, null), 2, null);
    }

    /* renamed from: g0 */
    public final void m27420g0(float f11) {
        this.f22611i = f11;
    }

    /* renamed from: h0 */
    public final void m27421h0(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f22612j = list;
    }

    @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7297c
    /* renamed from: x */
    public void mo27422x(String str) {
        String str2 = this.f22610h;
        int length = str2 != null ? str2.length() : 0;
        int length2 = str != null ? str.length() : 0;
        GetDeliveryReviewConfigResponse getDeliveryReviewConfigResponseM27412Y = m27412Y();
        int textLimit = getDeliveryReviewConfigResponseM27412Y != null ? getDeliveryReviewConfigResponseM27412Y.getTextLimit() : 0;
        if (length > length2 && length2 <= textLimit && length > textLimit) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new DeliveryReviewCreateViewModel$onCommentChanged$1(this, null), 3, null);
        } else if (length2 > length && length <= textLimit && length2 > textLimit) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new DeliveryReviewCreateViewModel$onCommentChanged$2(this, null), 3, null);
        }
        this.f22610h = str;
    }

    @Override // com.aliexpress.aer.reviews.delivery.p082ui.InterfaceC7214a
    /* renamed from: y */
    public void mo27423y(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        if (this.f22612j.contains(id2)) {
            this.f22612j.remove(id2);
        }
    }
}
