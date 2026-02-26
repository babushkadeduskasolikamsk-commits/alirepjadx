package androidx.paging;

import androidx.recyclerview.widget.InterfaceC2609p;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: androidx.paging.x */
/* loaded from: classes3.dex */
public final class C2414x {

    /* renamed from: a */
    public static final C2414x f8609a = new C2414x();

    /* renamed from: androidx.paging.x$a */
    public static final class a implements InterfaceC2609p {

        /* renamed from: i */
        public static final C23505a f8610i = new C23505a(null);

        /* renamed from: a */
        public int f8611a;

        /* renamed from: b */
        public int f8612b;

        /* renamed from: c */
        public int f8613c;

        /* renamed from: d */
        public int f8614d;

        /* renamed from: e */
        public int f8615e;

        /* renamed from: f */
        public final InterfaceC2410v f8616f;

        /* renamed from: g */
        public final InterfaceC2410v f8617g;

        /* renamed from: h */
        public final InterfaceC2609p f8618h;

        /* renamed from: androidx.paging.x$a$a, reason: collision with other inner class name */
        public static final class C23505a {
            public C23505a() {
            }

            public /* synthetic */ C23505a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public a(InterfaceC2410v oldList, InterfaceC2410v newList, InterfaceC2609p callback) {
            Intrinsics.checkNotNullParameter(oldList, "oldList");
            Intrinsics.checkNotNullParameter(newList, "newList");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f8616f = oldList;
            this.f8617g = newList;
            this.f8618h = callback;
            this.f8611a = oldList.mo11088d();
            this.f8612b = oldList.mo11090f();
            this.f8613c = oldList.mo11086b();
            this.f8614d = 1;
            this.f8615e = 1;
        }

        @Override // androidx.recyclerview.widget.InterfaceC2609p
        /* renamed from: a */
        public void mo11350a(int i11, int i12) {
            if (!m11354f(i11, i12) && !m11355g(i11, i12)) {
                this.f8618h.mo11350a(i11 + this.f8611a, i12);
            }
            this.f8613c += i12;
        }

        @Override // androidx.recyclerview.widget.InterfaceC2609p
        /* renamed from: b */
        public void mo11351b(int i11, int i12) {
            if (!m11356h(i11, i12) && !m11357i(i11, i12)) {
                this.f8618h.mo11351b(i11 + this.f8611a, i12);
            }
            this.f8613c -= i12;
        }

        @Override // androidx.recyclerview.widget.InterfaceC2609p
        /* renamed from: c */
        public void mo11352c(int i11, int i12, Object obj) {
            this.f8618h.mo11352c(i11 + this.f8611a, i12, obj);
        }

        @Override // androidx.recyclerview.widget.InterfaceC2609p
        /* renamed from: d */
        public void mo11353d(int i11, int i12) {
            this.f8618h.mo11353d(i11 + this.f8611a, i12 + this.f8611a);
        }

        /* renamed from: f */
        public final boolean m11354f(int i11, int i12) {
            if (i11 < this.f8613c || this.f8615e == 2) {
                return false;
            }
            int iMin = Math.min(i12, this.f8612b);
            if (iMin > 0) {
                this.f8615e = 3;
                this.f8618h.mo11352c(this.f8611a + i11, iMin, DiffingChangePayload.PLACEHOLDER_TO_ITEM);
                this.f8612b -= iMin;
            }
            int i13 = i12 - iMin;
            if (i13 <= 0) {
                return true;
            }
            this.f8618h.mo11350a(i11 + iMin + this.f8611a, i13);
            return true;
        }

        /* renamed from: g */
        public final boolean m11355g(int i11, int i12) {
            if (i11 > 0 || this.f8614d == 2) {
                return false;
            }
            int iMin = Math.min(i12, this.f8611a);
            if (iMin > 0) {
                this.f8614d = 3;
                this.f8618h.mo11352c((0 - iMin) + this.f8611a, iMin, DiffingChangePayload.PLACEHOLDER_TO_ITEM);
                this.f8611a -= iMin;
            }
            int i13 = i12 - iMin;
            if (i13 <= 0) {
                return true;
            }
            this.f8618h.mo11350a(this.f8611a, i13);
            return true;
        }

        /* renamed from: h */
        public final boolean m11356h(int i11, int i12) {
            if (i11 + i12 < this.f8613c || this.f8615e == 3) {
                return false;
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(this.f8617g.mo11090f() - this.f8612b, i12), 0);
            int i13 = i12 - iCoerceAtLeast;
            if (iCoerceAtLeast > 0) {
                this.f8615e = 2;
                this.f8618h.mo11352c(this.f8611a + i11, iCoerceAtLeast, DiffingChangePayload.ITEM_TO_PLACEHOLDER);
                this.f8612b += iCoerceAtLeast;
            }
            if (i13 <= 0) {
                return true;
            }
            this.f8618h.mo11351b(i11 + iCoerceAtLeast + this.f8611a, i13);
            return true;
        }

        /* renamed from: i */
        public final boolean m11357i(int i11, int i12) {
            if (i11 > 0 || this.f8614d == 3) {
                return false;
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(this.f8617g.mo11088d() - this.f8611a, i12), 0);
            int i13 = i12 - iCoerceAtLeast;
            if (i13 > 0) {
                this.f8618h.mo11351b(this.f8611a, i13);
            }
            if (iCoerceAtLeast <= 0) {
                return true;
            }
            this.f8614d = 2;
            this.f8618h.mo11352c(this.f8611a, iCoerceAtLeast, DiffingChangePayload.ITEM_TO_PLACEHOLDER);
            this.f8611a += iCoerceAtLeast;
            return true;
        }

        /* renamed from: j */
        public final void m11358j() {
            int iMin = Math.min(this.f8616f.mo11088d(), this.f8611a);
            int iMo11088d = this.f8617g.mo11088d() - this.f8611a;
            if (iMo11088d > 0) {
                if (iMin > 0) {
                    this.f8618h.mo11352c(0, iMin, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
                }
                this.f8618h.mo11350a(0, iMo11088d);
            } else if (iMo11088d < 0) {
                this.f8618h.mo11351b(0, -iMo11088d);
                int i11 = iMin + iMo11088d;
                if (i11 > 0) {
                    this.f8618h.mo11352c(0, i11, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
                }
            }
            this.f8611a = this.f8617g.mo11088d();
        }

        /* renamed from: k */
        public final void m11359k() {
            m11358j();
            m11360l();
        }

        /* renamed from: l */
        public final void m11360l() {
            int iMin = Math.min(this.f8616f.mo11090f(), this.f8612b);
            int iMo11090f = this.f8617g.mo11090f();
            int i11 = this.f8612b;
            int i12 = iMo11090f - i11;
            int i13 = this.f8611a + this.f8613c + i11;
            int i14 = i13 - iMin;
            boolean z11 = i14 != this.f8616f.getSize() - iMin;
            if (i12 > 0) {
                this.f8618h.mo11350a(i13, i12);
            } else if (i12 < 0) {
                this.f8618h.mo11351b(i13 + i12, -i12);
                iMin += i12;
            }
            if (iMin > 0 && z11) {
                this.f8618h.mo11352c(i14, iMin, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
            }
            this.f8612b = this.f8617g.mo11090f();
        }
    }

    /* renamed from: a */
    public final void m11348a(InterfaceC2410v oldList, InterfaceC2410v newList, InterfaceC2609p callback, C2408u diffResult) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(diffResult, "diffResult");
        a aVar = new a(oldList, newList, callback);
        diffResult.m11338a().m12367c(aVar);
        aVar.m11359k();
    }
}
