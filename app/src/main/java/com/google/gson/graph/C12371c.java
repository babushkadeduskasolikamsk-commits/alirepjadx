package com.google.gson.graph;

import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* renamed from: com.google.gson.graph.c */
/* loaded from: classes5.dex */
public class C12371c {

    /* renamed from: a */
    public final Map f37175a;

    /* renamed from: b */
    public final Queue f37176b;

    /* renamed from: c */
    public C12370b f37177c;

    public /* synthetic */ C12371c(Map map, AbstractC12369a abstractC12369a) {
        this(map);
    }

    /* renamed from: e */
    public String m44641e() {
        return "0x" + Integer.toHexString(this.f37175a.size() + 1);
    }

    public C12371c(Map map) {
        this.f37176b = new LinkedList();
        this.f37175a = map;
    }
}
