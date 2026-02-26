package com.p117my.tracker.personalize;

import com.p117my.tracker.personalize.PersonalizePlacementsRequest;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class PersonalizeSetRequest extends PersonalizePlacementsRequest {

    public static final class Builder extends PersonalizePlacementsRequest.Builder<PersonalizeSetRequest> {
        public Builder(String str) {
            super(str);
        }

        @Override // com.my.tracker.personalize.PersonalizePlacementsRequest.Builder
        public PersonalizeSetRequest build() {
            return new PersonalizeSetRequest(this.f38442b, this.f38441a, this.f38444d, this.f38443c);
        }
    }

    public PersonalizeSetRequest(List<String> list, String str, boolean z11, Map<String, String> map) {
        super(list, str, z11, map);
    }

    public static PersonalizePlacementsRequest.Builder<PersonalizeSetRequest> newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.p117my.tracker.personalize.PersonalizeRequest
    /* renamed from: a */
    public String mo46511a() {
        return "/set";
    }
}
