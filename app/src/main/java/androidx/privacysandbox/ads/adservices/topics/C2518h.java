package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.privacysandbox.ads.adservices.topics.h */
/* loaded from: classes3.dex */
public final class C2518h {

    /* renamed from: a */
    public static final C2518h f8952a = new C2518h();

    /* renamed from: a */
    public final C2515e m11557a(GetTopicsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = response.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicM11555a = C2516f.m11555a(it.next());
            arrayList.add(new C2519i(topicM11555a.getTaxonomyVersion(), topicM11555a.getModelVersion(), topicM11555a.getTopicId()));
        }
        return new C2515e(arrayList);
    }

    /* renamed from: b */
    public final C2515e m11558b(GetTopicsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = response.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicM11555a = C2516f.m11555a(it.next());
            arrayList.add(new C2519i(topicM11555a.getTaxonomyVersion(), topicM11555a.getModelVersion(), topicM11555a.getTopicId()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = response.getEncryptedTopics().iterator();
        while (it2.hasNext()) {
            EncryptedTopic encryptedTopicM11556a = C2517g.m11556a(it2.next());
            byte[] encryptedTopic = encryptedTopicM11556a.getEncryptedTopic();
            Intrinsics.checkNotNullExpressionValue(encryptedTopic, "encryptedTopic.encryptedTopic");
            String keyIdentifier = encryptedTopicM11556a.getKeyIdentifier();
            Intrinsics.checkNotNullExpressionValue(keyIdentifier, "encryptedTopic.keyIdentifier");
            byte[] encapsulatedKey = encryptedTopicM11556a.getEncapsulatedKey();
            Intrinsics.checkNotNullExpressionValue(encapsulatedKey, "encryptedTopic.encapsulatedKey");
            arrayList2.add(new C2511a(encryptedTopic, keyIdentifier, encapsulatedKey));
        }
        return new C2515e(arrayList, arrayList2);
    }
}
