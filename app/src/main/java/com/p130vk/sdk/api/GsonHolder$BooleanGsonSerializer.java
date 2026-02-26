package com.p130vk.sdk.api;

import com.google.gson.AbstractC12373i;
import com.google.gson.C12446l;
import com.google.gson.InterfaceC12367g;
import com.google.gson.InterfaceC12372h;
import com.google.gson.InterfaceC12447m;
import com.google.gson.InterfaceC12448n;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"com/vk/sdk/api/GsonHolder$BooleanGsonSerializer", "Lcom/google/gson/h;", "", "Lcom/google/gson/n;", "<init>", "()V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "Lcom/google/gson/m;", "context", "Lcom/google/gson/i;", "b", "(Ljava/lang/Boolean;Ljava/lang/reflect/Type;Lcom/google/gson/m;)Lcom/google/gson/i;", "json", "typeOfT", "Lcom/google/gson/g;", "a", "(Lcom/google/gson/i;Ljava/lang/reflect/Type;Lcom/google/gson/g;)Ljava/lang/Boolean;", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class GsonHolder$BooleanGsonSerializer implements InterfaceC12372h, InterfaceC12448n {
    @Override // com.google.gson.InterfaceC12372h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean deserialize(AbstractC12373i json, Type typeOfT, InterfaceC12367g context) {
        if (!(json instanceof C12446l)) {
            return null;
        }
        String strMo44626k = ((C12446l) json).mo44626k();
        return Boolean.valueOf(Intrinsics.areEqual(strMo44626k, "1") || Intrinsics.areEqual(strMo44626k, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }

    @Override // com.google.gson.InterfaceC12448n
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC12373i serialize(Boolean src, Type typeOfSrc, InterfaceC12447m context) {
        return new C12446l(Integer.valueOf(Intrinsics.areEqual(src, Boolean.TRUE) ? 1 : 0));
    }
}
