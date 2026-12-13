package com.example.xie.workbench.writing;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.Route;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WritingEffectsSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0016\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u008a\u008e\u0002²\u0006\f\u0010\u000b\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002"}, m444d2 = {"WritingEffectsSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "app", "values", "", "", "error"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class WritingEffectsSheetKt {
    /* JADX INFO: renamed from: WritingEffectsSheet$lambda$23$lambda$22$lambda$21$lambda$19$lambda$18 */
    static final WritingEffects m335xf56645e5(WritingEffects writingEffects, WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return writingEffects;
    }

    static final Unit WritingEffectsSheet$lambda$31(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) throws JSONException {
        WritingEffectsSheet(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WritingEffectsSheet(final WorkbenchState state, final CreationMode mode, Composer composer, final int i) throws JSONException {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(149573984);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WritingEffectsSheet)N(state,mode)17@598L141,24@1372L110,24@1355L127,25@1500L40,26@1565L18,26@1591L1013,36@2606L545,26@1545L1606:WritingEffectsSheet.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(149573984, i2, -1, "com.example.xie.workbench.writing.WritingEffectsSheet (WritingEffectsSheet.kt:16)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2006681005, "CC(remember):WritingEffectsSheet.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = WritingEffectsJson.INSTANCE.encode(state.getRoute() == Route.CHARACTER ? state.characterEffects() : ((EditorDraft) MapsKt.getValue(state.getDrafts(), mode)).getWritingEffects());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final JSONObject jSONObject = (JSONObject) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to("seed", "书写效果随机种子"), TuplesKt.m451to("fontSeed", "字体混排随机种子"), TuplesKt.m451to("jitter", "上下浮动（0–100）"), TuplesKt.m451to("lineStart", "行首随机留白上限（mm）"), TuplesKt.m451to("lineEnd", "行末随机留白上限（mm）"), TuplesKt.m451to("sizeMin", "随机大小最小值（%）"), TuplesKt.m451to("sizeMax", "随机大小最大值（%）"), TuplesKt.m451to("spacingMin", "随机间距最小值（%）"), TuplesKt.m451to("spacingMax", "随机间距最大值（%）"), TuplesKt.m451to("horizontalMin", "随机水平拉伸最小值（%）"), TuplesKt.m451to("horizontalMax", "随机水平拉伸最大值（%）"), TuplesKt.m451to("verticalMin", "随机垂直拉伸最小值（%）"), TuplesKt.m451to("verticalMax", "随机垂直拉伸最大值（%）"), TuplesKt.m451to("rotationMin", "随机倾斜最小角度（°）"), TuplesKt.m451to("rotationMax", "随机倾斜最大角度（°）"), TuplesKt.m451to("naturalness", "笔画自然度（0–100）"), TuplesKt.m451to("leftIncrease", "字符左侧增加（mm）"), TuplesKt.m451to("rightIncrease", "字符右侧增加（mm）")});
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2006705742, "CC(remember):WritingEffectsSheet.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(jSONObject);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WritingEffectsSheetKt.WritingEffectsSheet$lambda$3$lambda$2(listListOf, jSONObject);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue2, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2006709768, "CC(remember):WritingEffectsSheet.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2006711826, "CC(remember):WritingEffectsSheet.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WritingEffectsSheetKt.WritingEffectsSheet$lambda$10$lambda$9(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorSheetsKt.SheetFrame("真实书写效果", (Function0) objRememberedValue4, ComposableLambdaKt.rememberComposableLambda(-929412253, true, new Function2() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WritingEffectsSheetKt.WritingEffectsSheet$lambda$23(jSONObject, mutableState, state, listListOf, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(1495530641, true, new Function3() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return WritingEffectsSheetKt.WritingEffectsSheet$lambda$30(state, listListOf, mutableState2, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WritingEffectsSheetKt.WritingEffectsSheet$lambda$31(state, mode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final MutableState WritingEffectsSheet$lambda$3$lambda$2(List list, JSONObject jSONObject) {
        List<Pair> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Pair pair : list2) {
            Pair pairM451to = TuplesKt.m451to(pair.getFirst(), jSONObject.get((String) pair.getFirst()).toString());
            linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new HashMap(linkedHashMap), null, 2, null);
    }

    private static final Map<String, String> WritingEffectsSheet$lambda$4(MutableState<Map<String, String>> mutableState) {
        return mutableState.getValue();
    }

    private static final String WritingEffectsSheet$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit WritingEffectsSheet$lambda$10$lambda$9(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit WritingEffectsSheet$lambda$23(final JSONObject jSONObject, final MutableState mutableState, final WorkbenchState workbenchState, final List list, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C26@1656L947,26@1592L1011:WritingEffectsSheet.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-929412253, i, -1, "com.example.xie.workbench.writing.WritingEffectsSheet.<anonymous> (WritingEffectsSheet.kt:26)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "save_writing_effects");
            ComposerKt.sourceInformationMarkerStart(composer, 188025462, "CC(remember):WritingEffectsSheet.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(jSONObject) | composer.changed(mutableState) | composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WritingEffectsSheetKt.WritingEffectsSheet$lambda$23$lambda$22$lambda$21(jSONObject, mutableState, list, workbenchState, mutableState2);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存书写效果", modifierTestTag, false, null, (Function0) objRememberedValue, composer, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b2 A[Catch: all -> 0x01f9, TryCatch #0 {all -> 0x01f9, blocks: (B:3:0x0001, B:4:0x0018, B:6:0x001e, B:9:0x0038, B:11:0x0049, B:13:0x0053, B:14:0x0057, B:56:0x00de, B:59:0x00eb, B:60:0x00f1, B:62:0x00f7, B:65:0x0109, B:66:0x0153, B:67:0x0154, B:68:0x0159, B:69:0x015a, B:16:0x005c, B:43:0x00b2, B:19:0x0066, B:22:0x0070, B:25:0x007b, B:28:0x0085, B:31:0x008e, B:34:0x0097, B:53:0x00d4, B:37:0x00a0, B:40:0x00a9, B:44:0x00b9, B:47:0x00c2, B:50:0x00cb, B:70:0x015f, B:71:0x0165, B:73:0x016b, B:76:0x017d, B:77:0x019f, B:78:0x01a0, B:79:0x01a5, B:80:0x01a6, B:81:0x01ac, B:83:0x01b2, B:86:0x01c4, B:87:0x01e7, B:88:0x01e8, B:89:0x01ed, B:90:0x01ee), top: B:109:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4 A[Catch: all -> 0x01f9, TryCatch #0 {all -> 0x01f9, blocks: (B:3:0x0001, B:4:0x0018, B:6:0x001e, B:9:0x0038, B:11:0x0049, B:13:0x0053, B:14:0x0057, B:56:0x00de, B:59:0x00eb, B:60:0x00f1, B:62:0x00f7, B:65:0x0109, B:66:0x0153, B:67:0x0154, B:68:0x0159, B:69:0x015a, B:16:0x005c, B:43:0x00b2, B:19:0x0066, B:22:0x0070, B:25:0x007b, B:28:0x0085, B:31:0x008e, B:34:0x0097, B:53:0x00d4, B:37:0x00a0, B:40:0x00a9, B:44:0x00b9, B:47:0x00c2, B:50:0x00cb, B:70:0x015f, B:71:0x0165, B:73:0x016b, B:76:0x017d, B:77:0x019f, B:78:0x01a0, B:79:0x01a5, B:80:0x01a6, B:81:0x01ac, B:83:0x01b2, B:86:0x01c4, B:87:0x01e7, B:88:0x01e8, B:89:0x01ed, B:90:0x01ee), top: B:109:0x0001 }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0057. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    static final Unit WritingEffectsSheet$lambda$23$lambda$22$lambda$21(JSONObject jSONObject, MutableState mutableState, List list, WorkbenchState workbenchState, MutableState mutableState2) {
        Object objM8696constructorimpl;
        ClosedFloatingPointRange<Double> closedFloatingPointRangeRangeTo;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            for (Map.Entry<String, String> entry : WritingEffectsSheet$lambda$4(mutableState).entrySet()) {
                String key = entry.getKey();
                Double doubleOrNull = StringsKt.toDoubleOrNull(entry.getValue());
                if (doubleOrNull == null) {
                    for (Object obj : list) {
                        if (Intrinsics.areEqual(((Pair) obj).getFirst(), key)) {
                            throw new IllegalStateException(("请输入有效数字：" + ((Pair) obj).getSecond()).toString());
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                double dDoubleValue = doubleOrNull.doubleValue();
                if (Math.abs(dDoubleValue) > Double.MAX_VALUE || dDoubleValue % 1.0d != 0.0d) {
                    for (Object obj2 : list) {
                        if (Intrinsics.areEqual(((Pair) obj2).getFirst(), key)) {
                            throw new IllegalArgumentException((((Pair) obj2).getSecond() + " 需要整数").toString());
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                switch (key.hashCode()) {
                    case -1963291799:
                        if (key.equals("leftIncrease")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 100.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case -1807156018:
                        if (key.equals("lineStart")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 100.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case -1130706818:
                        if (key.equals("rightIncrease")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 100.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case -186614112:
                        if (key.equals("horizontalMax")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case -186613874:
                        if (key.equals("horizontalMin")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case 176876615:
                        if (key.equals("lineEnd")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 100.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case 632569377:
                        if (key.equals("spacingMax")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case 632569615:
                        if (key.equals("spacingMin")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case 2077035022:
                        if (key.equals("verticalMax")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case 2077035260:
                        if (key.equals("verticalMin")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case 2105524643:
                        if (key.equals("sizeMax")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    case 2105524881:
                        if (key.equals("sizeMin")) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        } else {
                            closedFloatingPointRangeRangeTo = null;
                        }
                        break;
                    default:
                        closedFloatingPointRangeRangeTo = null;
                        break;
                }
                if (closedFloatingPointRangeRangeTo != null && !closedFloatingPointRangeRangeTo.contains(Double.valueOf(dDoubleValue))) {
                    for (Object obj3 : list) {
                        if (Intrinsics.areEqual(((Pair) obj3).getFirst(), key)) {
                            Object second = ((Pair) obj3).getSecond();
                            Intrinsics.checkNotNull(closedFloatingPointRangeRangeTo);
                            throw new IllegalArgumentException((second + " 范围 " + ((int) closedFloatingPointRangeRangeTo.getStart().doubleValue()) + "–" + ((int) closedFloatingPointRangeRangeTo.getEndInclusive().doubleValue())).toString());
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                jSONObject2.put(key, dDoubleValue);
            }
            objM8696constructorimpl = Result.m8696constructorimpl(WritingEffectsJson.INSTANCE.decode(jSONObject2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8703isSuccessimpl(objM8696constructorimpl)) {
            final WritingEffects writingEffects = (WritingEffects) objM8696constructorimpl;
            if (workbenchState.getRoute() == Route.CHARACTER) {
                workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return WritingEffectsSheetKt.m335xf56645e5(writingEffects, (WritingEffects) obj4);
                    }
                });
            } else {
                WorkbenchState.applySharedCharacterEffects$default(workbenchState, writingEffects, null, 2, null);
            }
            workbenchState.setSheet(null);
        }
        Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(objM8696constructorimpl);
        if (thM8699exceptionOrNullimpl != null) {
            String message = thM8699exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "请检查数值范围";
            }
            mutableState2.setValue(message);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static final Unit WritingEffectsSheet$lambda$30(WorkbenchState workbenchState, List list, MutableState mutableState, final MutableState mutableState2, ColumnScope SheetFrame, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer2, "C37@2616L116,40@3110L10,40@2999L146:WritingEffectsSheet.kt#ccbhr6");
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1495530641, i, -1, "com.example.xie.workbench.writing.WritingEffectsSheet.<anonymous> (WritingEffectsSheet.kt:37)");
            }
            ComponentsKt.Notice(workbenchState.getRoute() == Route.CHARACTER ? "确认后返回字符设置，点击页面底部保存统一应用。关闭字符设置会放弃未保存修改。" : "参数与 Windows 相同，保存后统一应用到笔记和格子。", null, false, composer2, 0, 6);
            String strWritingEffectsSheet$lambda$7 = WritingEffectsSheet$lambda$7(mutableState);
            if (strWritingEffectsSheet$lambda$7 == null) {
                composer2.startReplaceGroup(1657706294);
            } else {
                composer2.startReplaceGroup(1657706295);
                ComposerKt.sourceInformation(composer2, "*38@2753L20");
                LocalizedUiKt.m8673UiTextIbK3jfQ(strWritingEffectsSheet$lambda$7, null, CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, KyberEngine.KyberPolyBytes, 0, 262138);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-1609092071);
            ComposerKt.sourceInformation(composer2, "*39@2851L54,39@2959L13,39@2812L177");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final String str = (String) pair.component1();
                final String str2 = (String) pair.component2();
                String str3 = (String) MapsKt.getValue(WritingEffectsSheet$lambda$4(mutableState2), str);
                ComposerKt.sourceInformationMarkerStart(composer2, 806578670, "CC(remember):WritingEffectsSheet.kt#9igjgp");
                boolean zChanged = composer2.changed(mutableState2) | composer2.changed(str);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WritingEffectsSheetKt.WritingEffectsSheet$lambda$30$lambda$29$lambda$27$lambda$26(mutableState2, str, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                OutlinedTextFieldKt.OutlinedTextField(str3, (Function1<? super String, Unit>) objRememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "effect_" + str), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1416075342, true, new Function2() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WritingEffectsSheetKt.WritingEffectsSheet$lambda$30$lambda$29$lambda$28(str2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 12582912, 0, 8257464);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            LocalizedUiKt.m8673UiTextIbK3jfQ("大小、字距、拉伸0–200%；旋转−180–180°；左右增加和行首/行末间隔0–100 mm，均为整数。两端相同为固定值。旧存档超范围值保留，编辑后需按此范围保存。", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit WritingEffectsSheet$lambda$30$lambda$29$lambda$27$lambda$26(MutableState mutableState, String str, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        HashMap map = new HashMap(WritingEffectsSheet$lambda$4(mutableState));
        map.put(str, value);
        mutableState.setValue(map);
        return Unit.INSTANCE;
    }

    static final Unit WritingEffectsSheet$lambda$30$lambda$29$lambda$28(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@2960L11:WritingEffectsSheet.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1416075342, i, -1, "com.example.xie.workbench.writing.WritingEffectsSheet.<anonymous>.<anonymous>.<anonymous> (WritingEffectsSheet.kt:39)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
