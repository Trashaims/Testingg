package androidx.work.impl.model;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.WorkInfo;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.NetworkRequestCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
/* loaded from: classes.jar:androidx/work/impl/model/RawWorkInfoDao_Impl.class */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    private final RoomDatabase __db;

    public RawWorkInfoDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(HashMap<String, ArrayList<Data>> hashMap) {
        Set<String> keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            RelationUtil.recursiveFetchHashMap(hashMap, true, new Function1(this) { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl$$ExternalSyntheticLambda1
                public final RawWorkInfoDao_Impl f$0;

                {
                    this.f$0 = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.f$0.m666x83915589((HashMap) obj);
                }
            });
            return;
        }
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        StringUtil.appendPlaceholders(newStringBuilder, size);
        newStringBuilder.append(")");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire(newStringBuilder.toString(), size);
        int i = 1;
        for (String str : keySet) {
            acquire.bindString(i, str);
            i++;
        }
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(query, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (query.moveToNext()) {
                ArrayList<Data> arrayList = hashMap.get(query.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(Data.fromByteArray(query.getBlob(0)));
                }
            }
        } finally {
            query.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(HashMap<String, ArrayList<String>> hashMap) {
        Set<String> keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            RelationUtil.recursiveFetchHashMap(hashMap, true, new Function1(this) { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl$$ExternalSyntheticLambda0
                public final RawWorkInfoDao_Impl f$0;

                {
                    this.f$0 = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.f$0.m667x653d68c((HashMap) obj);
                }
            });
            return;
        }
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        StringUtil.appendPlaceholders(newStringBuilder, size);
        newStringBuilder.append(")");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire(newStringBuilder.toString(), size);
        int i = 1;
        for (String str : keySet) {
            acquire.bindString(i, str);
            i++;
        }
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(query, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (query.moveToNext()) {
                ArrayList<String> arrayList = hashMap.get(query.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(query.getString(0));
                }
            }
        } finally {
            query.close();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public List<WorkSpec.WorkInfoPojo> getWorkInfoPojos(SupportSQLiteQuery supportSQLiteQuery) {
        WorkInfo.State intToState;
        BackoffPolicy intToBackoffPolicy;
        NetworkType intToNetworkType;
        NetworkRequestCompat networkRequest$work_runtime_release;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Set<Constraints.ContentUriTrigger> byteArrayToSetOfTriggers;
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, supportSQLiteQuery, true, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(query, "id");
            int columnIndex2 = CursorUtil.getColumnIndex(query, "state");
            int columnIndex3 = CursorUtil.getColumnIndex(query, "output");
            int columnIndex4 = CursorUtil.getColumnIndex(query, "initial_delay");
            int columnIndex5 = CursorUtil.getColumnIndex(query, "interval_duration");
            int columnIndex6 = CursorUtil.getColumnIndex(query, "flex_duration");
            int columnIndex7 = CursorUtil.getColumnIndex(query, "run_attempt_count");
            int columnIndex8 = CursorUtil.getColumnIndex(query, "backoff_policy");
            int columnIndex9 = CursorUtil.getColumnIndex(query, "backoff_delay_duration");
            int columnIndex10 = CursorUtil.getColumnIndex(query, "last_enqueue_time");
            int columnIndex11 = CursorUtil.getColumnIndex(query, "period_count");
            int columnIndex12 = CursorUtil.getColumnIndex(query, "generation");
            int columnIndex13 = CursorUtil.getColumnIndex(query, "next_schedule_time_override");
            int columnIndex14 = CursorUtil.getColumnIndex(query, "stop_reason");
            int columnIndex15 = CursorUtil.getColumnIndex(query, "required_network_type");
            int columnIndex16 = CursorUtil.getColumnIndex(query, "required_network_request");
            int columnIndex17 = CursorUtil.getColumnIndex(query, "requires_charging");
            int columnIndex18 = CursorUtil.getColumnIndex(query, "requires_device_idle");
            int columnIndex19 = CursorUtil.getColumnIndex(query, "requires_battery_not_low");
            int columnIndex20 = CursorUtil.getColumnIndex(query, "requires_storage_not_low");
            int columnIndex21 = CursorUtil.getColumnIndex(query, "trigger_content_update_delay");
            int columnIndex22 = CursorUtil.getColumnIndex(query, "trigger_max_content_delay");
            int columnIndex23 = CursorUtil.getColumnIndex(query, "content_uri_triggers");
            HashMap<String, ArrayList<String>> hashMap = new HashMap<>();
            HashMap<String, ArrayList<Data>> hashMap2 = new HashMap<>();
            while (query.moveToNext()) {
                String string = query.getString(columnIndex);
                if (!hashMap.containsKey(string)) {
                    hashMap.put(string, new ArrayList<>());
                }
                String string2 = query.getString(columnIndex);
                if (!hashMap2.containsKey(string2)) {
                    hashMap2.put(string2, new ArrayList<>());
                }
            }
            query.moveToPosition(-1);
            __fetchRelationshipWorkTagAsjavaLangString(hashMap);
            __fetchRelationshipWorkProgressAsandroidxWorkData(hashMap2);
            ArrayList arrayList = new ArrayList(query.getCount());
            int i = columnIndex11;
            while (query.moveToNext()) {
                String string3 = columnIndex == -1 ? null : query.getString(columnIndex);
                if (columnIndex2 == -1) {
                    intToState = null;
                } else {
                    int i2 = query.getInt(columnIndex2);
                    WorkTypeConverters workTypeConverters = WorkTypeConverters.INSTANCE;
                    intToState = WorkTypeConverters.intToState(i2);
                }
                Data fromByteArray = columnIndex3 == -1 ? null : Data.fromByteArray(query.getBlob(columnIndex3));
                long j = 0;
                long j2 = columnIndex4 == -1 ? 0L : query.getLong(columnIndex4);
                long j3 = columnIndex5 == -1 ? 0L : query.getLong(columnIndex5);
                long j4 = columnIndex6 == -1 ? 0L : query.getLong(columnIndex6);
                int i3 = columnIndex7 == -1 ? 0 : query.getInt(columnIndex7);
                if (columnIndex8 == -1) {
                    intToBackoffPolicy = null;
                } else {
                    int i4 = query.getInt(columnIndex8);
                    WorkTypeConverters workTypeConverters2 = WorkTypeConverters.INSTANCE;
                    intToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(i4);
                }
                long j5 = columnIndex9 == -1 ? 0L : query.getLong(columnIndex9);
                long j6 = columnIndex10 == -1 ? 0L : query.getLong(columnIndex10);
                int i5 = i == -1 ? 0 : query.getInt(i);
                int i6 = i;
                int i7 = columnIndex12 == -1 ? 0 : query.getInt(columnIndex12);
                long j7 = columnIndex13 == -1 ? 0L : query.getLong(columnIndex13);
                int i8 = columnIndex13;
                int i9 = columnIndex14 == -1 ? 0 : query.getInt(columnIndex14);
                if (columnIndex15 == -1) {
                    intToNetworkType = null;
                } else {
                    int i10 = query.getInt(columnIndex15);
                    WorkTypeConverters workTypeConverters3 = WorkTypeConverters.INSTANCE;
                    intToNetworkType = WorkTypeConverters.intToNetworkType(i10);
                }
                if (columnIndex16 == -1) {
                    networkRequest$work_runtime_release = null;
                } else {
                    byte[] blob = query.getBlob(columnIndex16);
                    WorkTypeConverters workTypeConverters4 = WorkTypeConverters.INSTANCE;
                    networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(blob);
                }
                if (columnIndex17 == -1) {
                    z = false;
                } else {
                    z = query.getInt(columnIndex17) != 0;
                }
                if (columnIndex18 == -1) {
                    z2 = false;
                } else {
                    z2 = query.getInt(columnIndex18) != 0;
                }
                if (columnIndex19 == -1) {
                    z3 = false;
                } else {
                    z3 = query.getInt(columnIndex19) != 0;
                }
                if (columnIndex20 == -1) {
                    z4 = false;
                } else {
                    z4 = false;
                    if (query.getInt(columnIndex20) != 0) {
                        z4 = true;
                    }
                }
                long j8 = columnIndex21 == -1 ? 0L : query.getLong(columnIndex21);
                if (columnIndex22 != -1) {
                    j = query.getLong(columnIndex22);
                }
                if (columnIndex23 == -1) {
                    byteArrayToSetOfTriggers = null;
                } else {
                    byte[] blob2 = query.getBlob(columnIndex23);
                    WorkTypeConverters workTypeConverters5 = WorkTypeConverters.INSTANCE;
                    byteArrayToSetOfTriggers = WorkTypeConverters.byteArrayToSetOfTriggers(blob2);
                }
                arrayList.add(new WorkSpec.WorkInfoPojo(string3, intToState, fromByteArray, j2, j3, j4, new Constraints(networkRequest$work_runtime_release, intToNetworkType, z, z2, z3, z4, j8, j, byteArrayToSetOfTriggers), i3, intToBackoffPolicy, j5, j6, i5, i7, j7, i9, hashMap.get(query.getString(columnIndex)), hashMap2.get(query.getString(columnIndex))));
                columnIndex13 = i8;
                i = i6;
            }
            return arrayList;
        } finally {
            query.close();
        }
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public Flow<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosFlow(SupportSQLiteQuery supportSQLiteQuery) {
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, new Callable<List<WorkSpec.WorkInfoPojo>>(this, supportSQLiteQuery) { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.2
            final RawWorkInfoDao_Impl this$0;
            final SupportSQLiteQuery val$query;

            {
                this.this$0 = this;
                this.val$query = supportSQLiteQuery;
            }

            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                WorkInfo.State intToState;
                BackoffPolicy intToBackoffPolicy;
                NetworkType intToNetworkType;
                NetworkRequestCompat networkRequest$work_runtime_release;
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                Set<Constraints.ContentUriTrigger> byteArrayToSetOfTriggers;
                Cursor query = DBUtil.query(this.this$0.__db, this.val$query, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(query, "id");
                    int columnIndex2 = CursorUtil.getColumnIndex(query, "state");
                    int columnIndex3 = CursorUtil.getColumnIndex(query, "output");
                    int columnIndex4 = CursorUtil.getColumnIndex(query, "initial_delay");
                    int columnIndex5 = CursorUtil.getColumnIndex(query, "interval_duration");
                    int columnIndex6 = CursorUtil.getColumnIndex(query, "flex_duration");
                    int columnIndex7 = CursorUtil.getColumnIndex(query, "run_attempt_count");
                    int columnIndex8 = CursorUtil.getColumnIndex(query, "backoff_policy");
                    int columnIndex9 = CursorUtil.getColumnIndex(query, "backoff_delay_duration");
                    int columnIndex10 = CursorUtil.getColumnIndex(query, "last_enqueue_time");
                    int columnIndex11 = CursorUtil.getColumnIndex(query, "period_count");
                    int columnIndex12 = CursorUtil.getColumnIndex(query, "generation");
                    int columnIndex13 = CursorUtil.getColumnIndex(query, "next_schedule_time_override");
                    int columnIndex14 = CursorUtil.getColumnIndex(query, "stop_reason");
                    int columnIndex15 = CursorUtil.getColumnIndex(query, "required_network_type");
                    int columnIndex16 = CursorUtil.getColumnIndex(query, "required_network_request");
                    int columnIndex17 = CursorUtil.getColumnIndex(query, "requires_charging");
                    int columnIndex18 = CursorUtil.getColumnIndex(query, "requires_device_idle");
                    int columnIndex19 = CursorUtil.getColumnIndex(query, "requires_battery_not_low");
                    int columnIndex20 = CursorUtil.getColumnIndex(query, "requires_storage_not_low");
                    int columnIndex21 = CursorUtil.getColumnIndex(query, "trigger_content_update_delay");
                    int columnIndex22 = CursorUtil.getColumnIndex(query, "trigger_max_content_delay");
                    int columnIndex23 = CursorUtil.getColumnIndex(query, "content_uri_triggers");
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    while (query.moveToNext()) {
                        String string = query.getString(columnIndex);
                        if (!hashMap.containsKey(string)) {
                            hashMap.put(string, new ArrayList());
                        }
                        String string2 = query.getString(columnIndex);
                        if (!hashMap2.containsKey(string2)) {
                            hashMap2.put(string2, new ArrayList());
                        }
                    }
                    query.moveToPosition(-1);
                    this.this$0.__fetchRelationshipWorkTagAsjavaLangString(hashMap);
                    this.this$0.__fetchRelationshipWorkProgressAsandroidxWorkData(hashMap2);
                    ArrayList arrayList = new ArrayList(query.getCount());
                    int i = columnIndex11;
                    int i2 = columnIndex12;
                    while (query.moveToNext()) {
                        String string3 = columnIndex == -1 ? null : query.getString(columnIndex);
                        if (columnIndex2 == -1) {
                            intToState = null;
                        } else {
                            int i3 = query.getInt(columnIndex2);
                            WorkTypeConverters workTypeConverters = WorkTypeConverters.INSTANCE;
                            intToState = WorkTypeConverters.intToState(i3);
                        }
                        Data fromByteArray = columnIndex3 == -1 ? null : Data.fromByteArray(query.getBlob(columnIndex3));
                        long j = 0;
                        long j2 = columnIndex4 == -1 ? 0L : query.getLong(columnIndex4);
                        long j3 = columnIndex5 == -1 ? 0L : query.getLong(columnIndex5);
                        long j4 = columnIndex6 == -1 ? 0L : query.getLong(columnIndex6);
                        int i4 = columnIndex7 == -1 ? 0 : query.getInt(columnIndex7);
                        if (columnIndex8 == -1) {
                            intToBackoffPolicy = null;
                        } else {
                            int i5 = query.getInt(columnIndex8);
                            WorkTypeConverters workTypeConverters2 = WorkTypeConverters.INSTANCE;
                            intToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(i5);
                        }
                        long j5 = columnIndex9 == -1 ? 0L : query.getLong(columnIndex9);
                        long j6 = columnIndex10 == -1 ? 0L : query.getLong(columnIndex10);
                        int i6 = i == -1 ? 0 : query.getInt(i);
                        int i7 = i;
                        int i8 = i2 == -1 ? 0 : query.getInt(i2);
                        int i9 = i2;
                        long j7 = columnIndex13 == -1 ? 0L : query.getLong(columnIndex13);
                        int i10 = columnIndex14 == -1 ? 0 : query.getInt(columnIndex14);
                        if (columnIndex15 == -1) {
                            intToNetworkType = null;
                        } else {
                            int i11 = query.getInt(columnIndex15);
                            WorkTypeConverters workTypeConverters3 = WorkTypeConverters.INSTANCE;
                            intToNetworkType = WorkTypeConverters.intToNetworkType(i11);
                        }
                        if (columnIndex16 == -1) {
                            networkRequest$work_runtime_release = null;
                        } else {
                            byte[] blob = query.getBlob(columnIndex16);
                            WorkTypeConverters workTypeConverters4 = WorkTypeConverters.INSTANCE;
                            networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(blob);
                        }
                        if (columnIndex17 == -1) {
                            z = false;
                        } else {
                            z = query.getInt(columnIndex17) != 0;
                        }
                        if (columnIndex18 == -1) {
                            z2 = false;
                        } else {
                            z2 = query.getInt(columnIndex18) != 0;
                        }
                        if (columnIndex19 == -1) {
                            z3 = false;
                        } else {
                            z3 = query.getInt(columnIndex19) != 0;
                        }
                        if (columnIndex20 == -1) {
                            z4 = false;
                        } else {
                            z4 = false;
                            if (query.getInt(columnIndex20) != 0) {
                                z4 = true;
                            }
                        }
                        long j8 = columnIndex21 == -1 ? 0L : query.getLong(columnIndex21);
                        if (columnIndex22 != -1) {
                            j = query.getLong(columnIndex22);
                        }
                        if (columnIndex23 == -1) {
                            byteArrayToSetOfTriggers = null;
                        } else {
                            byte[] blob2 = query.getBlob(columnIndex23);
                            WorkTypeConverters workTypeConverters5 = WorkTypeConverters.INSTANCE;
                            byteArrayToSetOfTriggers = WorkTypeConverters.byteArrayToSetOfTriggers(blob2);
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, intToState, fromByteArray, j2, j3, j4, new Constraints(networkRequest$work_runtime_release, intToNetworkType, z, z2, z3, z4, j8, j, byteArrayToSetOfTriggers), i4, intToBackoffPolicy, j5, j6, i6, i8, j7, i10, (ArrayList) hashMap.get(query.getString(columnIndex)), (ArrayList) hashMap2.get(query.getString(columnIndex))));
                        i2 = i9;
                        i = i7;
                    }
                    return arrayList;
                } finally {
                    query.close();
                }
            }
        });
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosLiveData(SupportSQLiteQuery supportSQLiteQuery) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new Callable<List<WorkSpec.WorkInfoPojo>>(this, supportSQLiteQuery) { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.1
            final RawWorkInfoDao_Impl this$0;
            final SupportSQLiteQuery val$query;

            {
                this.this$0 = this;
                this.val$query = supportSQLiteQuery;
            }

            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                WorkInfo.State intToState;
                BackoffPolicy intToBackoffPolicy;
                NetworkType intToNetworkType;
                NetworkRequestCompat networkRequest$work_runtime_release;
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                Set<Constraints.ContentUriTrigger> byteArrayToSetOfTriggers;
                Cursor query = DBUtil.query(this.this$0.__db, this.val$query, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(query, "id");
                    int columnIndex2 = CursorUtil.getColumnIndex(query, "state");
                    int columnIndex3 = CursorUtil.getColumnIndex(query, "output");
                    int columnIndex4 = CursorUtil.getColumnIndex(query, "initial_delay");
                    int columnIndex5 = CursorUtil.getColumnIndex(query, "interval_duration");
                    int columnIndex6 = CursorUtil.getColumnIndex(query, "flex_duration");
                    int columnIndex7 = CursorUtil.getColumnIndex(query, "run_attempt_count");
                    int columnIndex8 = CursorUtil.getColumnIndex(query, "backoff_policy");
                    int columnIndex9 = CursorUtil.getColumnIndex(query, "backoff_delay_duration");
                    int columnIndex10 = CursorUtil.getColumnIndex(query, "last_enqueue_time");
                    int columnIndex11 = CursorUtil.getColumnIndex(query, "period_count");
                    int columnIndex12 = CursorUtil.getColumnIndex(query, "generation");
                    int columnIndex13 = CursorUtil.getColumnIndex(query, "next_schedule_time_override");
                    int columnIndex14 = CursorUtil.getColumnIndex(query, "stop_reason");
                    int columnIndex15 = CursorUtil.getColumnIndex(query, "required_network_type");
                    int columnIndex16 = CursorUtil.getColumnIndex(query, "required_network_request");
                    int columnIndex17 = CursorUtil.getColumnIndex(query, "requires_charging");
                    int columnIndex18 = CursorUtil.getColumnIndex(query, "requires_device_idle");
                    int columnIndex19 = CursorUtil.getColumnIndex(query, "requires_battery_not_low");
                    int columnIndex20 = CursorUtil.getColumnIndex(query, "requires_storage_not_low");
                    int columnIndex21 = CursorUtil.getColumnIndex(query, "trigger_content_update_delay");
                    int columnIndex22 = CursorUtil.getColumnIndex(query, "trigger_max_content_delay");
                    int columnIndex23 = CursorUtil.getColumnIndex(query, "content_uri_triggers");
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    while (query.moveToNext()) {
                        String string = query.getString(columnIndex);
                        if (!hashMap.containsKey(string)) {
                            hashMap.put(string, new ArrayList());
                        }
                        String string2 = query.getString(columnIndex);
                        if (!hashMap2.containsKey(string2)) {
                            hashMap2.put(string2, new ArrayList());
                        }
                    }
                    query.moveToPosition(-1);
                    this.this$0.__fetchRelationshipWorkTagAsjavaLangString(hashMap);
                    this.this$0.__fetchRelationshipWorkProgressAsandroidxWorkData(hashMap2);
                    ArrayList arrayList = new ArrayList(query.getCount());
                    int i = columnIndex11;
                    int i2 = columnIndex12;
                    while (query.moveToNext()) {
                        String string3 = columnIndex == -1 ? null : query.getString(columnIndex);
                        if (columnIndex2 == -1) {
                            intToState = null;
                        } else {
                            int i3 = query.getInt(columnIndex2);
                            WorkTypeConverters workTypeConverters = WorkTypeConverters.INSTANCE;
                            intToState = WorkTypeConverters.intToState(i3);
                        }
                        Data fromByteArray = columnIndex3 == -1 ? null : Data.fromByteArray(query.getBlob(columnIndex3));
                        long j = 0;
                        long j2 = columnIndex4 == -1 ? 0L : query.getLong(columnIndex4);
                        long j3 = columnIndex5 == -1 ? 0L : query.getLong(columnIndex5);
                        long j4 = columnIndex6 == -1 ? 0L : query.getLong(columnIndex6);
                        int i4 = columnIndex7 == -1 ? 0 : query.getInt(columnIndex7);
                        if (columnIndex8 == -1) {
                            intToBackoffPolicy = null;
                        } else {
                            int i5 = query.getInt(columnIndex8);
                            WorkTypeConverters workTypeConverters2 = WorkTypeConverters.INSTANCE;
                            intToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(i5);
                        }
                        long j5 = columnIndex9 == -1 ? 0L : query.getLong(columnIndex9);
                        long j6 = columnIndex10 == -1 ? 0L : query.getLong(columnIndex10);
                        int i6 = i == -1 ? 0 : query.getInt(i);
                        int i7 = i;
                        int i8 = i2 == -1 ? 0 : query.getInt(i2);
                        int i9 = i2;
                        long j7 = columnIndex13 == -1 ? 0L : query.getLong(columnIndex13);
                        int i10 = columnIndex14 == -1 ? 0 : query.getInt(columnIndex14);
                        if (columnIndex15 == -1) {
                            intToNetworkType = null;
                        } else {
                            int i11 = query.getInt(columnIndex15);
                            WorkTypeConverters workTypeConverters3 = WorkTypeConverters.INSTANCE;
                            intToNetworkType = WorkTypeConverters.intToNetworkType(i11);
                        }
                        if (columnIndex16 == -1) {
                            networkRequest$work_runtime_release = null;
                        } else {
                            byte[] blob = query.getBlob(columnIndex16);
                            WorkTypeConverters workTypeConverters4 = WorkTypeConverters.INSTANCE;
                            networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(blob);
                        }
                        if (columnIndex17 == -1) {
                            z = false;
                        } else {
                            z = query.getInt(columnIndex17) != 0;
                        }
                        if (columnIndex18 == -1) {
                            z2 = false;
                        } else {
                            z2 = query.getInt(columnIndex18) != 0;
                        }
                        if (columnIndex19 == -1) {
                            z3 = false;
                        } else {
                            z3 = query.getInt(columnIndex19) != 0;
                        }
                        if (columnIndex20 == -1) {
                            z4 = false;
                        } else {
                            z4 = false;
                            if (query.getInt(columnIndex20) != 0) {
                                z4 = true;
                            }
                        }
                        long j8 = columnIndex21 == -1 ? 0L : query.getLong(columnIndex21);
                        if (columnIndex22 != -1) {
                            j = query.getLong(columnIndex22);
                        }
                        if (columnIndex23 == -1) {
                            byteArrayToSetOfTriggers = null;
                        } else {
                            byte[] blob2 = query.getBlob(columnIndex23);
                            WorkTypeConverters workTypeConverters5 = WorkTypeConverters.INSTANCE;
                            byteArrayToSetOfTriggers = WorkTypeConverters.byteArrayToSetOfTriggers(blob2);
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, intToState, fromByteArray, j2, j3, j4, new Constraints(networkRequest$work_runtime_release, intToNetworkType, z, z2, z3, z4, j8, j, byteArrayToSetOfTriggers), i4, intToBackoffPolicy, j5, j6, i6, i8, j7, i10, (ArrayList) hashMap.get(query.getString(columnIndex)), (ArrayList) hashMap2.get(query.getString(columnIndex))));
                        i2 = i9;
                        i = i7;
                    }
                    return arrayList;
                } finally {
                    query.close();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$__fetchRelationshipWorkProgressAsandroidxWorkData$1$androidx-work-impl-model-RawWorkInfoDao_Impl  reason: not valid java name */
    public /* synthetic */ Unit m666x83915589(HashMap hashMap) {
        __fetchRelationshipWorkProgressAsandroidxWorkData(hashMap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$__fetchRelationshipWorkTagAsjavaLangString$0$androidx-work-impl-model-RawWorkInfoDao_Impl  reason: not valid java name */
    public /* synthetic */ Unit m667x653d68c(HashMap hashMap) {
        __fetchRelationshipWorkTagAsjavaLangString(hashMap);
        return Unit.INSTANCE;
    }
}
