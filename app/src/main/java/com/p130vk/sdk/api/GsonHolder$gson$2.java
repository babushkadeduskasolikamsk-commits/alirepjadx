package com.p130vk.sdk.api;

import com.google.gson.C12364d;
import com.google.gson.Gson;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.newsfeed.dto.NewsfeedNewsfeedItem;
import com.p130vk.sdk.api.users.dto.UsersSubscriptionsItem;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m57990d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m57991d2 = {"<anonymous>", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "invoke"}, m57992k = 3, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
final class GsonHolder$gson$2 extends Lambda implements Function0<Gson> {
    public static final GsonHolder$gson$2 INSTANCE = new GsonHolder$gson$2();

    public GsonHolder$gson$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Gson invoke() {
        return new C12364d().m44620e(UsersSubscriptionsItem.class, new UsersSubscriptionsItem.Deserializer()).m44620e(NewsfeedNewsfeedItem.class, new NewsfeedNewsfeedItem.Deserializer()).m44620e(UserId.class, new UserId.GsonSerializer(false)).m44620e(Boolean.class, new GsonHolder$BooleanGsonSerializer()).m44620e(Boolean.TYPE, new GsonHolder$BooleanGsonSerializer()).m44618c();
    }
}
