package androidx.work.impl;

import kotlin.jvm.internal.Intrinsics;
import p008a4.AbstractC0109b;
import p050c4.InterfaceC3594d;

/* renamed from: androidx.work.impl.h */
/* loaded from: classes.dex */
public final class C2960h extends AbstractC0109b {

    /* renamed from: c */
    public static final C2960h f10743c = new C2960h();

    public C2960h() {
        super(15, 16);
    }

    @Override // p008a4.AbstractC0109b
    /* renamed from: b */
    public void mo382b(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.mo12945B("DELETE FROM SystemIdInfo WHERE work_spec_id IN (SELECT work_spec_id FROM SystemIdInfo LEFT JOIN WorkSpec ON work_spec_id = id WHERE WorkSpec.id IS NULL)");
        db2.mo12945B("ALTER TABLE `WorkSpec` ADD COLUMN `generation` INTEGER NOT NULL DEFAULT 0");
        db2.mo12945B("CREATE TABLE IF NOT EXISTS `_new_SystemIdInfo` (\n            `work_spec_id` TEXT NOT NULL, \n            `generation` INTEGER NOT NULL DEFAULT 0, \n            `system_id` INTEGER NOT NULL, \n            PRIMARY KEY(`work_spec_id`, `generation`), \n            FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) \n                ON UPDATE CASCADE ON DELETE CASCADE )");
        db2.mo12945B("INSERT INTO `_new_SystemIdInfo` (`work_spec_id`,`system_id`) SELECT `work_spec_id`,`system_id` FROM `SystemIdInfo`");
        db2.mo12945B("DROP TABLE `SystemIdInfo`");
        db2.mo12945B("ALTER TABLE `_new_SystemIdInfo` RENAME TO `SystemIdInfo`");
    }
}
