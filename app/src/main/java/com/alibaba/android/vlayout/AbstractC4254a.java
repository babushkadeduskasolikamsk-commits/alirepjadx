package com.alibaba.android.vlayout;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import java.util.LinkedList;
import java.util.List;
import p387l9.C18894c;

/* renamed from: com.alibaba.android.vlayout.a */
/* loaded from: classes4.dex */
public abstract class AbstractC4254a {

    /* renamed from: d */
    public static final C4257d f14472d = C4257d.m17959c(Integer.MIN_VALUE, Integer.MAX_VALUE);

    /* renamed from: e */
    public static final C4257d f14473e = C4257d.m17959c(-1, -1);

    /* renamed from: a */
    public C4257d f14474a = f14473e;

    /* renamed from: b */
    public int f14475b = 0;

    /* renamed from: c */
    public final List f14476c = new LinkedList();

    /* renamed from: a */
    public abstract void mo17943a(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, VirtualLayoutManager.C4253e c4253e, C18894c c18894c, InterfaceC4255b interfaceC4255b);
}
