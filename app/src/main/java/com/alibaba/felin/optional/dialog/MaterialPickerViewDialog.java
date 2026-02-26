package com.alibaba.felin.optional.dialog;

import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import p549ra.AbstractC20718h;
import p621ta.AbstractDialogC21823a;

/* loaded from: classes4.dex */
public abstract class MaterialPickerViewDialog extends AbstractDialogC21823a implements View.OnClickListener, AdapterView.OnItemClickListener {

    public static class DialogException extends WindowManager.BadTokenException {
        public DialogException(String str) {
            super(str);
        }
    }

    public enum ListType {
        REGULAR,
        SINGLE,
        MULTI;

        public static int getLayoutForType(ListType listType) {
            int i11 = C4425a.f15557b[listType.ordinal()];
            if (i11 == 1) {
                return AbstractC20718h.f61057f;
            }
            if (i11 == 2) {
                return AbstractC20718h.f61059h;
            }
            if (i11 == 3) {
                return AbstractC20718h.f61058g;
            }
            throw new IllegalArgumentException("Not a valid list type");
        }
    }

    public static class NotImplementedException extends Error {
        public NotImplementedException(String str) {
            super(str);
        }
    }

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialPickerViewDialog$a */
    public static /* synthetic */ class C4425a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15556a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f15557b;

        static {
            int[] iArr = new int[ListType.values().length];
            f15557b = iArr;
            try {
                iArr[ListType.REGULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15557b[ListType.SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15557b[ListType.MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[DialogAction.values().length];
            f15556a = iArr2;
            try {
                iArr2[DialogAction.NEUTRAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15556a[DialogAction.NEGATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15556a[DialogAction.POSITIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }
}
