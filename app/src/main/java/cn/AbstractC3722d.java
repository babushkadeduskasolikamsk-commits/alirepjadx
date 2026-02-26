package cn;

import com.aliexpress.aer.reviews.product.data.plain.request.DetailizationBody;
import com.aliexpress.aer.reviews.product.data.plain.request.Property;
import com.aliexpress.aer.reviews.product.data.plain.request.Recommendation;
import com.aliexpress.aer.reviews.product.data.pojo.DetailizationData;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: cn.d */
/* loaded from: classes4.dex */
public abstract class AbstractC3722d {

    /* renamed from: cn.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12676a;

        static {
            int[] iArr = new int[DetailizationData.Recommendation.values().length];
            try {
                iArr[DetailizationData.Recommendation.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailizationData.Recommendation.AGREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DetailizationData.Recommendation.DISAGREE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12676a = iArr;
        }
    }

    /* renamed from: a */
    public static final DetailizationBody m16052a(DetailizationData detailizationData) {
        Recommendation recommendation;
        Intrinsics.checkNotNullParameter(detailizationData, "<this>");
        List<DetailizationData.Property> properties = detailizationData.getProperties();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(properties, 10));
        for (DetailizationData.Property property : properties) {
            arrayList.add(new Property(property.getId(), property.getRating()));
        }
        int i11 = a.f12676a[detailizationData.getRecommendation().ordinal()];
        if (i11 == 1) {
            recommendation = Recommendation.UNDEFINED;
        } else if (i11 == 2) {
            recommendation = Recommendation.AGREE;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            recommendation = Recommendation.DISAGREE;
        }
        return new DetailizationBody(arrayList, recommendation, detailizationData.getReviewId(), detailizationData.getProductId());
    }
}
