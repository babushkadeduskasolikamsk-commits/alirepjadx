package io.appmetrica.analytics.networktasks.internal;

import kotlin.Metadata;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m57991d2 = {"Lio/appmetrica/analytics/networktasks/internal/DefaultResponseValidityChecker;", "Lio/appmetrica/analytics/networktasks/internal/ResponseValidityChecker;", "()V", "isResponseValid", "", "responseCode", "", "network-tasks_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class DefaultResponseValidityChecker implements ResponseValidityChecker {
    @Override // io.appmetrica.analytics.networktasks.internal.ResponseValidityChecker
    public boolean isResponseValid(int responseCode) {
        return (responseCode == 400 || responseCode == 500) ? false : true;
    }
}
