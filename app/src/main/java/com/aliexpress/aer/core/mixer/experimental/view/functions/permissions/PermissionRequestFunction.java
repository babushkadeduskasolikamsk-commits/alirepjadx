package com.aliexpress.aer.core.mixer.experimental.view.functions.permissions;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC2180w;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import com.fusion.functions.InterfaceC8684c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.channels.AbstractC18212i;
import kotlinx.coroutines.channels.InterfaceC18210g;
import kw.AbstractC18803m;
import kw.C18796f;
import kw.InterfaceC18801k;
import p350k0.C17623f;

/* loaded from: classes.dex */
public final class PermissionRequestFunction implements InterfaceC8684c {

    /* renamed from: a */
    public final Fragment f17784a;

    /* renamed from: b */
    public final InterfaceC18210g f17785b;

    /* renamed from: c */
    public final C17623f f17786c;

    /* renamed from: d */
    public final AbstractC0467d f17787d;

    /* renamed from: e */
    public final String f17788e;

    public PermissionRequestFunction(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f17784a = fragment;
        this.f17785b = AbstractC18212i.m58545b(0, null, null, 7, null);
        C17623f c17623f = new C17623f();
        this.f17786c = c17623f;
        AbstractC0467d abstractC0467dMo1131M0 = fragment.mo1131M0(c17623f, new InterfaceC0464a() { // from class: com.aliexpress.aer.core.mixer.experimental.view.functions.permissions.c
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                PermissionRequestFunction.m20873h(this.f17796a, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.f17787d = abstractC0467dMo1131M0;
        this.f17788e = "requestPermissions";
    }

    /* renamed from: h */
    public static final void m20873h(PermissionRequestFunction permissionRequestFunction, Map map) {
        permissionRequestFunction.f17785b.mo58426f(Unit.INSTANCE);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18796f c18796f = interfaceC18801kM32886e instanceof C18796f ? (C18796f) interfaceC18801kM32886e : null;
        if (c18796f == null) {
            args.m32885d(1, AbstractC18803m.m60500a(MapsKt.emptyMap()));
            return null;
        }
        List listM20876i = m20876i(c18796f);
        if (m20874f(this.f17784a, listM20876i).containsValue(Boolean.FALSE)) {
            AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f17784a), C18527z0.m59438c().mo57683w0(), null, new PermissionRequestFunction$eval$1(this, args, uiController, null), 2, null);
            this.f17787d.m1256a(listM20876i.toArray(new String[0]));
        } else {
            List listM60484c = c18796f.m60484c();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listM60484c, 10)), 16));
            Iterator it = listM60484c.iterator();
            while (it.hasNext()) {
                Pair pairM57998to = TuplesKt.m57998to(((InterfaceC18801k) it.next()).mo60471b(), Boolean.TRUE);
                linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
            }
            args.m32885d(1, AbstractC18803m.m60500a(linkedHashMap));
            uiController.m32888a();
        }
        return null;
    }

    /* renamed from: f */
    public final Map m20874f(Fragment fragment, List list) {
        List<String> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (String str : list2) {
            Pair pairM57998to = TuplesKt.m57998to(C5043a.f17792a.m20878a(str), Boolean.valueOf(ContextCompat.m6897a(fragment.m9619r4(), str) == 0));
            linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
        }
        return linkedHashMap;
    }

    /* renamed from: g */
    public final void m20875g(InterfaceC8684c.a aVar, InterfaceC8684c.b bVar, Fragment fragment) {
        InterfaceC18801k interfaceC18801kM32886e = aVar.m32886e(0);
        C18796f c18796f = interfaceC18801kM32886e instanceof C18796f ? (C18796f) interfaceC18801kM32886e : null;
        if (c18796f == null) {
            return;
        }
        aVar.m32885d(1, AbstractC18803m.m60500a(m20874f(fragment, m20876i(c18796f))));
        bVar.m32888a();
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17788e;
    }

    /* renamed from: i */
    public final List m20876i(C18796f c18796f) {
        List listM60484c = c18796f.m60484c();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM60484c.iterator();
        while (it.hasNext()) {
            Object objMo60471b = ((InterfaceC18801k) it.next()).mo60471b();
            String str = objMo60471b instanceof String ? (String) objMo60471b : null;
            String strM20879b = str != null ? C5043a.f17792a.m20879b(str) : null;
            if (strM20879b != null) {
                arrayList.add(strM20879b);
            }
        }
        return arrayList;
    }
}
