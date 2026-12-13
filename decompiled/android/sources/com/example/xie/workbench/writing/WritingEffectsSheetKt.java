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
import org.json.JSONObject;

/* compiled from: WritingEffectsSheet.kt */
@Metadata(m443d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0016\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u008a\u008e\u0002²\u0006\f\u0010\u000b\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002"}, m444d2 = {"WritingEffectsSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "app", "values", "", "", "error"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class WritingEffectsSheetKt {
    /* renamed from: WritingEffectsSheet$lambda$23$lambda$22$lambda$21$lambda$19$lambda$18 */
    static final WritingEffects m335xf56645e5(WritingEffects writingEffects, WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return writingEffects;
    }

    static final Unit WritingEffectsSheet$lambda$31(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        WritingEffectsSheet(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WritingEffectsSheet(final WorkbenchState state, final CreationMode mode, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer startRestartGroup = composer.startRestartGroup(149573984);
        ComposerKt.sourceInformation(startRestartGroup, "C(WritingEffectsSheet)N(state,mode)17@598L141,24@1372L110,24@1355L127,25@1500L40,26@1565L18,26@1591L1013,36@2606L545,26@1545L1606:WritingEffectsSheet.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(149573984, i2, -1, "com.example.xie.workbench.writing.WritingEffectsSheet (WritingEffectsSheet.kt:16)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2006681005, "CC(remember):WritingEffectsSheet.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = WritingEffectsJson.INSTANCE.encode(state.getRoute() == Route.CHARACTER ? state.characterEffects() : ((EditorDraft) MapsKt.getValue(state.getDrafts(), mode)).getWritingEffects());
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final JSONObject jSONObject = (JSONObject) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final List listOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to("seed", "书写效果随机种子"), TuplesKt.m451to("fontSeed", "字体混排随机种子"), TuplesKt.m451to("jitter", "上下浮动（0–100）"), TuplesKt.m451to("lineStart", "行首随机留白上限（mm）"), TuplesKt.m451to("lineEnd", "行末随机留白上限（mm）"), TuplesKt.m451to("sizeMin", "随机大小最小值（%）"), TuplesKt.m451to("sizeMax", "随机大小最大值（%）"), TuplesKt.m451to("spacingMin", "随机间距最小值（%）"), TuplesKt.m451to("spacingMax", "随机间距最大值（%）"), TuplesKt.m451to("horizontalMin", "随机水平拉伸最小值（%）"), TuplesKt.m451to("horizontalMax", "随机水平拉伸最大值（%）"), TuplesKt.m451to("verticalMin", "随机垂直拉伸最小值（%）"), TuplesKt.m451to("verticalMax", "随机垂直拉伸最大值（%）"), TuplesKt.m451to("rotationMin", "随机倾斜最小角度（°）"), TuplesKt.m451to("rotationMax", "随机倾斜最大角度（°）"), TuplesKt.m451to("naturalness", "笔画自然度（0–100）"), TuplesKt.m451to("leftIncrease", "字符左侧增加（mm）"), TuplesKt.m451to("rightIncrease", "字符右侧增加（mm）")});
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2006705742, "CC(remember):WritingEffectsSheet.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(jSONObject);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WritingEffectsSheetKt.WritingEffectsSheet$lambda$3$lambda$2(listOf, jSONObject);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue2, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2006709768, "CC(remember):WritingEffectsSheet.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2006711826, "CC(remember):WritingEffectsSheet.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(state);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WritingEffectsSheetKt.WritingEffectsSheet$lambda$10$lambda$9(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EditorSheetsKt.SheetFrame("真实书写效果", (Function0) rememberedValue4, ComposableLambdaKt.rememberComposableLambda(-929412253, true, new Function2() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WritingEffectsSheetKt.WritingEffectsSheet$lambda$23(jSONObject, mutableState, state, listOf, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(1495530641, true, new Function3() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return WritingEffectsSheetKt.WritingEffectsSheet$lambda$30(WorkbenchState.this, listOf, mutableState2, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WritingEffectsSheetKt.WritingEffectsSheet$lambda$31(WorkbenchState.this, mode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final MutableState WritingEffectsSheet$lambda$3$lambda$2(List list, JSONObject jSONObject) {
        List<Pair> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Pair pair : list2) {
            Pair m451to = TuplesKt.m451to(pair.getFirst(), jSONObject.get((String) pair.getFirst()).toString());
            linkedHashMap.put(m451to.getFirst(), m451to.getSecond());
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
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "save_writing_effects");
            ComposerKt.sourceInformationMarkerStart(composer, 188025462, "CC(remember):WritingEffectsSheet.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(jSONObject) | composer.changed(mutableState) | composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WritingEffectsSheetKt.WritingEffectsSheet$lambda$23$lambda$22$lambda$21(jSONObject, mutableState, list, workbenchState, mutableState2);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存书写效果", testTag, false, null, (Function0) rememberedValue, composer, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0057. Please report as an issue. */
    static final Unit WritingEffectsSheet$lambda$23$lambda$22$lambda$21(JSONObject jSONObject, MutableState mutableState, List list, WorkbenchState workbenchState, MutableState mutableState2) {
        Object m8696constructorimpl;
        ClosedFloatingPointRange<Double> rangeTo;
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
                double doubleValue = doubleOrNull.doubleValue();
                if (Math.abs(doubleValue) > Double.MAX_VALUE || doubleValue % 1.0d != 0.0d) {
                    for (Object obj2 : list) {
                        if (Intrinsics.areEqual(((Pair) obj2).getFirst(), key)) {
                            throw new IllegalArgumentException((((Pair) obj2).getSecond() + " 需要整数").toString());
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                switch (key.hashCode()) {
                    case -1963291799:
                        if (!key.equals("leftIncrease")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 100.0d);
                        break;
                    case -1807156018:
                        if (!key.equals("lineStart")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 100.0d);
                        break;
                    case -1130706818:
                        if (!key.equals("rightIncrease")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 100.0d);
                        break;
                    case -186614112:
                        if (!key.equals("horizontalMax")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        break;
                    case -186613874:
                        if (key.equals("horizontalMin")) {
                            rangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                            break;
                        }
                        rangeTo = null;
                        break;
                    case 176876615:
                        if (!key.equals("lineEnd")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 100.0d);
                        break;
                    case 632569377:
                        if (!key.equals("spacingMax")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        break;
                    case 632569615:
                        if (!key.equals("spacingMin")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        break;
                    case 2077035022:
                        if (!key.equals("verticalMax")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        break;
                    case 2077035260:
                        if (!key.equals("verticalMin")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        break;
                    case 2105524643:
                        if (!key.equals("sizeMax")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        break;
                    case 2105524881:
                        if (!key.equals("sizeMin")) {
                            rangeTo = null;
                            break;
                        }
                        rangeTo = RangesKt.rangeTo(0.0d, 200.0d);
                        break;
                    default:
                        rangeTo = null;
                        break;
                }
                if (rangeTo != null && !rangeTo.contains(Double.valueOf(doubleValue))) {
                    for (Object obj3 : list) {
                        if (Intrinsics.areEqual(((Pair) obj3).getFirst(), key)) {
                            Object second = ((Pair) obj3).getSecond();
                            Intrinsics.checkNotNull(rangeTo);
                            throw new IllegalArgumentException((second + " 范围 " + ((int) rangeTo.getStart().doubleValue()) + "–" + ((int) rangeTo.getEndInclusive().doubleValue())).toString());
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                jSONObject2.put(key, doubleValue);
            }
            m8696constructorimpl = Result.m8696constructorimpl(WritingEffectsJson.INSTANCE.decode(jSONObject2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8703isSuccessimpl(m8696constructorimpl)) {
            final WritingEffects writingEffects = (WritingEffects) m8696constructorimpl;
            if (workbenchState.getRoute() == Route.CHARACTER) {
                workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return WritingEffectsSheetKt.m335xf56645e5(WritingEffects.this, (WritingEffects) obj4);
                    }
                });
            } else {
                WorkbenchState.applySharedCharacterEffects$default(workbenchState, writingEffects, null, 2, null);
            }
            workbenchState.setSheet(null);
        }
        Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(m8696constructorimpl);
        if (m8699exceptionOrNullimpl != null) {
            String message = m8699exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "请检查数值范围";
            }
            mutableState2.setValue(message);
        }
        return Unit.INSTANCE;
    }

    static final Unit WritingEffectsSheet$lambda$30(WorkbenchState workbenchState, List list, MutableState mutableState, final MutableState mutableState2, ColumnScope SheetFrame, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer2, "C37@2616L116,40@3110L10,40@2999L146:WritingEffectsSheet.kt#ccbhr6");
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1495530641, i, -1, "com.example.xie.workbench.writing.WritingEffectsSheet.<anonymous> (WritingEffectsSheet.kt:37)");
            }
            ComponentsKt.Notice(workbenchState.getRoute() == Route.CHARACTER ? "确认后返回字符设置，点击页面底部保存统一应用。关闭字符设置会放弃未保存修改。" : "参数与 Windows 相同，保存后统一应用到笔记和格子。", null, false, composer2, 0, 6);
            String WritingEffectsSheet$lambda$7 = WritingEffectsSheet$lambda$7(mutableState);
            if (WritingEffectsSheet$lambda$7 == null) {
                composer2.startReplaceGroup(1657706294);
            } else {
                composer2.startReplaceGroup(1657706295);
                ComposerKt.sourceInformation(composer2, "*38@2753L20");
                LocalizedUiKt.m8673UiTextIbK3jfQ(WritingEffectsSheet$lambda$7, null, CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, KyberEngine.KyberPolyBytes, 0, 262138);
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
                boolean changed = composer2.changed(mutableState2) | composer2.changed(str);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WritingEffectsSheetKt.WritingEffectsSheet$lambda$30$lambda$29$lambda$27$lambda$26(MutableState.this, str, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                OutlinedTextFieldKt.OutlinedTextField(str3, (Function1<? super String, Unit>) rememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "effect_" + str), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1416075342, true, new Function2() { // from class: com.example.xie.workbench.writing.WritingEffectsSheetKt$$ExternalSyntheticLambda2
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
        HashMap hashMap = new HashMap(WritingEffectsSheet$lambda$4(mutableState));
        hashMap.put(str, value);
        mutableState.setValue(hashMap);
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
