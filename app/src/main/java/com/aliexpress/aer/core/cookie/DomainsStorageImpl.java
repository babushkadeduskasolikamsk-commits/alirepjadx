package com.aliexpress.aer.core.cookie;

import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import dk.C14059a;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes.dex */
public final class DomainsStorageImpl implements InterfaceC4856f {

    /* renamed from: d */
    public static final C4850a f17339d = new C4850a(null);

    /* renamed from: a */
    public final C14059a f17340a;

    /* renamed from: b */
    public final InterfaceC18492a f17341b;

    /* renamed from: c */
    public Set f17342c;

    /* renamed from: com.aliexpress.aer.core.cookie.DomainsStorageImpl$a */
    public static final class C4850a {
        public /* synthetic */ C4850a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4850a() {
        }
    }

    public DomainsStorageImpl(C14059a preferenceCommon) {
        Intrinsics.checkNotNullParameter(preferenceCommon, "preferenceCommon");
        this.f17340a = preferenceCommon;
        this.f17341b = MutexKt.m59323b(false, 1, null);
    }

    @Override // com.aliexpress.aer.core.cookie.InterfaceC4856f
    /* renamed from: a */
    public Object mo20237a(List list, Continuation continuation) {
        AbstractC18431j.m59116d(C18457p1.f53675a, C18527z0.m59437b(), null, new DomainsStorageImpl$addDomains$2(this, list, null), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.cookie.InterfaceC4856f
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo20238b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.cookie.DomainsStorageImpl$getDomains$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.cookie.DomainsStorageImpl$getDomains$1 r0 = (com.aliexpress.aer.core.cookie.DomainsStorageImpl$getDomains$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.cookie.DomainsStorageImpl$getDomains$1 r0 = new com.aliexpress.aer.core.cookie.DomainsStorageImpl$getDomains$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.a r0 = (kotlinx.coroutines.sync.InterfaceC18492a) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.a r6 = r5.f17341b
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r0 = r6.mo12825g(r4, r0)
            if (r0 != r1) goto L46
            return r1
        L46:
            r0 = r6
        L47:
            r5.m20239g()     // Catch: java.lang.Throwable -> L55
            java.util.Set r6 = r5.f17342c     // Catch: java.lang.Throwable -> L55
            if (r6 != 0) goto L57
            java.lang.String r6 = "domainsSet"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)     // Catch: java.lang.Throwable -> L55
            r6 = r4
            goto L57
        L55:
            r6 = move-exception
            goto L5b
        L57:
            r0.mo12826h(r4)
            return r6
        L5b:
            r0.mo12826h(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.cookie.DomainsStorageImpl.mo20238b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: g */
    public final void m20239g() {
        Set linkedHashSet;
        if (this.f17342c != null) {
            return;
        }
        Set set = null;
        String strM49710g = this.f17340a.m49710g("cookie_domain_list", null);
        if (strM49710g == null || strM49710g.length() == 0) {
            linkedHashSet = new LinkedHashSet();
        } else {
            List listSplit$default = StringsKt.split$default((CharSequence) strM49710g, new String[]{FixedSizeBlockingDeque.SEPERATOR_1}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            linkedHashSet = CollectionsKt.toMutableSet(arrayList);
        }
        this.f17342c = linkedHashSet;
        if (linkedHashSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("domainsSet");
            linkedHashSet = null;
        }
        linkedHashSet.add(".aliexpress.com");
        Set set2 = this.f17342c;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("domainsSet");
        } else {
            set = set2;
        }
        set.add(".aliexpress.ru");
    }
}
