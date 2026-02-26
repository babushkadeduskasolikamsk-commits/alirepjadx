package com.p117my.tracker.personalize;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class PersonalizePlacementsRequest extends PersonalizeRequest<List<PersonalizePlacement>> {

    /* renamed from: a */
    private final Map<String, List<String>> f38440a = m46512d();
    public final Map<String, String> customParams;
    public final List<String> placements;
    public final boolean reset;
    public final String userId;

    public static abstract class Builder<T extends PersonalizePlacementsRequest> {

        /* renamed from: a */
        final String f38441a;

        /* renamed from: b */
        List<String> f38442b;

        /* renamed from: c */
        Map<String, String> f38443c;

        /* renamed from: d */
        boolean f38444d = true;

        public Builder(String str) {
            this.f38441a = str;
        }

        public abstract T build();

        public Builder<T> withCustomParams(Map<String, String> map) {
            if (map != null) {
                this.f38443c = new HashMap(map);
                return this;
            }
            this.f38443c = null;
            return this;
        }

        public Builder<T> withPlacements(List<String> list) {
            if (list != null) {
                this.f38442b = new ArrayList(list);
                return this;
            }
            this.f38442b = null;
            return this;
        }

        public Builder<T> withReset(boolean z11) {
            this.f38444d = z11;
            return this;
        }
    }

    public PersonalizePlacementsRequest(List<String> list, String str, boolean z11, Map<String, String> map) {
        this.placements = list;
        this.userId = str;
        this.reset = z11;
        this.customParams = map;
    }

    /* renamed from: d */
    private Map<String, List<String>> m46512d() {
        HashMap map = new HashMap();
        Map<String, String> map2 = this.customParams;
        if (map2 != null && !map2.isEmpty()) {
            this.customParams.remove("custom_user_id");
            this.customParams.remove("placement_ids");
            this.customParams.remove("reset");
            this.customParams.remove("flat");
            for (Map.Entry<String, String> entry : this.customParams.entrySet()) {
                map.put(entry.getKey(), Collections.singletonList(entry.getValue()));
            }
        }
        List<String> list = this.placements;
        if (list != null && !list.isEmpty()) {
            map.put("placement_ids", this.placements);
        }
        if (!TextUtils.isEmpty(this.userId)) {
            map.put("custom_user_id", Collections.singletonList(this.userId));
        }
        map.put("reset", Collections.singletonList(this.reset ? "1" : "0"));
        map.put("flat", Collections.singletonList("1"));
        return map;
    }

    @Override // com.p117my.tracker.personalize.PersonalizeRequest
    /* renamed from: b */
    public final Map<String, List<String>> mo46513b() {
        return this.f38440a;
    }

    @Override // com.p117my.tracker.personalize.PersonalizeRequest
    /* renamed from: c */
    public final AbstractC12748b<List<PersonalizePlacement>> mo46514c() {
        return new C12750d();
    }
}
