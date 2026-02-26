package com.yandex.pay.core.auth.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/core/auth/model/AuthTokenEvent;", "", "ClearedToken", "SavedToken", "Lcom/yandex/pay/core/auth/model/AuthTokenEvent$ClearedToken;", "Lcom/yandex/pay/core/auth/model/AuthTokenEvent$SavedToken;", "core-auth_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public interface AuthTokenEvent {

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lcom/yandex/pay/core/auth/model/AuthTokenEvent$ClearedToken;", "Lcom/yandex/pay/core/auth/model/AuthTokenEvent;", "<init>", "()V", "core-auth_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class ClearedToken implements AuthTokenEvent {

        @NotNull
        public static final ClearedToken INSTANCE = new ClearedToken();

        private ClearedToken() {
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lcom/yandex/pay/core/auth/model/AuthTokenEvent$SavedToken;", "Lcom/yandex/pay/core/auth/model/AuthTokenEvent;", "<init>", "()V", "core-auth_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class SavedToken implements AuthTokenEvent {

        @NotNull
        public static final SavedToken INSTANCE = new SavedToken();

        private SavedToken() {
        }
    }
}
