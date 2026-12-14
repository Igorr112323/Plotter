package com.example.xie.workbench;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.KeyboardType;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.machine.BoardParameter;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: BoardSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m444d2 = {"BoardSettingsScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class BoardSettingsScreenKt {
    static final Unit BoardSettingsScreen$lambda$22(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        BoardSettingsScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[LOOP:2: B:30:0x0099->B:32:0x009f, LOOP_END] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void BoardSettingsScreen(final WorkbenchState state, Composer composer, final int i) {
        Composer composer2;
        LinkedHashMap linkedHashMap;
        Object obj;
        int i2;
        String str;
        SnapshotStateMap snapshotStateMap;
        MachineConnectionState machineConnectionState;
        List<BoardParameter> list;
        boolean z;
        String str2;
        Composer composer3;
        Composer composer4;
        Composer composer5;
        Composer composer6;
        Object objM8696constructorimpl;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1774647582);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(BoardSettingsScreen)N(state)22@841L108,26@1272L1842:BoardSettingsScreen.kt#o00eoc");
        int i3 = (i & 6) == 0 ? i | (composerStartRestartGroup.changedInstance(state) ? 4 : 2) : i;
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1774647582, i3, -1, "com.example.xie.workbench.BoardSettingsScreen (BoardSettingsScreen.kt:19)");
            }
            final MachineConnectionState machine = state.getMachine();
            List<BoardParameter> boardParameters = machine != null ? machine.getBoardParameters() : null;
            if (boardParameters == null) {
                boardParameters = CollectionsKt.emptyList();
            }
            List<BoardParameter> list2 = boardParameters;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -334304818, "CC(remember):BoardSettingsScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(machine) | composerStartRestartGroup.changed(list2);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                SnapshotStateMap snapshotStateMapMutableStateMapOf = SnapshotStateKt.mutableStateMapOf();
                List<BoardParameter> list3 = list2;
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
                for (BoardParameter boardParameter : list3) {
                    Pair pairM451to = TuplesKt.m451to(Integer.valueOf(boardParameter.getNumber()), boardParameter.getValue());
                    linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
                }
                snapshotStateMapMutableStateMapOf.putAll(linkedHashMap);
                composerStartRestartGroup.updateRememberedValue(snapshotStateMapMutableStateMapOf);
                obj = snapshotStateMapMutableStateMapOf;
            } else {
                obj = objRememberedValue;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    SnapshotStateMap snapshotStateMapMutableStateMapOf2 = SnapshotStateKt.mutableStateMapOf();
                    List<BoardParameter> list4 = list2;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list4, 10)), 16));
                    while (r0.hasNext()) {
                        Pair pairM451to2 = TuplesKt.m451to(Integer.valueOf(boardParameter.getNumber()), boardParameter.getValue());
                        linkedHashMap.put(pairM451to2.getFirst(), pairM451to2.getSecond());
                    }
                    snapshotStateMapMutableStateMapOf2.putAll(linkedHashMap);
                    composerStartRestartGroup.updateRememberedValue(snapshotStateMapMutableStateMapOf2);
                    obj = snapshotStateMapMutableStateMapOf2;
                }
            }
            final SnapshotStateMap snapshotStateMap2 = (SnapshotStateMap) obj;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z2 = machine != null && machine.getCanReadBoardParameters();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                BoardParameter boardParameter2 = (BoardParameter) obj2;
                if (!BoardParameter.INSTANCE.sameValue((String) snapshotStateMap2.get(Integer.valueOf(boardParameter2.getNumber())), boardParameter2.getValue())) {
                    arrayList.add(obj2);
                }
            }
            ArrayList<BoardParameter> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList();
            for (BoardParameter boardParameter3 : arrayList2) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    BoardParameter.Companion companion2 = BoardParameter.INSTANCE;
                    int number = boardParameter3.getNumber();
                    String str3 = (String) snapshotStateMap2.get(Integer.valueOf(boardParameter3.getNumber()));
                    if (str3 == null) {
                        str3 = "";
                    }
                    objM8696constructorimpl = Result.m8696constructorimpl(companion2.validatedValue(number, str3));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(objM8696constructorimpl);
                Pair pairM451to3 = thM8699exceptionOrNullimpl != null ? TuplesKt.m451to(Integer.valueOf(boardParameter3.getNumber()), thM8699exceptionOrNullimpl.getMessage()) : null;
                if (pairM451to3 != null) {
                    arrayList3.add(pairM451to3);
                }
            }
            Map map = MapsKt.toMap(arrayList3);
            Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1449paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            boolean z3 = z2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 11831537, "C27@1386L401,41@2496L612,41@2346L762:BoardSettingsScreen.kt#o00eoc");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1710455813, "C28@1539L32,28@1455L116,29@1732L45,29@1584L193:BoardSettingsScreen.kt#o00eoc");
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "board_read");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 193725724, "CC(remember):BoardSettingsScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(machine);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BoardSettingsScreenKt.BoardSettingsScreen$lambda$21$lambda$11$lambda$8$lambda$7(machine);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComponentsKt.SecondaryButton("读取参数", modifierTestTag, false, z3, (Function0) objRememberedValue2, composerStartRestartGroup, 6, 4);
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "board_save");
            boolean z4 = machine != null && machine.getCanSaveBoardParameters() && !arrayList2.isEmpty() && map.isEmpty();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 193731913, "CC(remember):BoardSettingsScreen.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(machine) | composerStartRestartGroup.changed(snapshotStateMap2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BoardSettingsScreenKt.BoardSettingsScreen$lambda$21$lambda$11$lambda$10$lambda$9(machine, snapshotStateMap2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComponentsKt.PrimaryButton("保存", modifierTestTag2, z4, null, (Function0) objRememberedValue3, composerStartRestartGroup, 6, 8);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (machine == null || !machine.getConnected()) {
                map = map;
                i2 = 10402250;
                str = "CC(remember):BoardSettingsScreen.kt#9igjgp";
                snapshotStateMap = snapshotStateMap2;
                machineConnectionState = machine;
                list = list2;
                z = z3;
                str2 = null;
                composerStartRestartGroup.startReplaceGroup(12217579);
                ComposerKt.sourceInformation(composerStartRestartGroup, "32@1839L29,33@1905L37,33@1881L61");
                LocalizedUiKt.m8673UiTextIbK3jfQ("请先连接写字机", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composerStartRestartGroup, 390, 0, 262138);
                Composer composer7 = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerStart(composer7, -415245411, str);
                boolean zChangedInstance3 = composer7.changedInstance(state);
                Object objRememberedValue4 = composer7.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BoardSettingsScreenKt.BoardSettingsScreen$lambda$21$lambda$13$lambda$12(state);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComponentsKt.SecondaryButton("连接设备", null, false, false, (Function0) objRememberedValue4, composer7, 6, 14);
                composer7.endReplaceGroup();
                composer3 = composer7;
            } else {
                MotionController motion = machine.getMotion();
                if (motion == null || !motion.getBusy()) {
                    i2 = 10402250;
                    str = "CC(remember):BoardSettingsScreen.kt#9igjgp";
                    snapshotStateMap = snapshotStateMap2;
                    machineConnectionState = machine;
                    list = list2;
                    z = z3;
                    str2 = null;
                    composerStartRestartGroup.startReplaceGroup(10402250);
                    composer6 = composerStartRestartGroup;
                } else {
                    composerStartRestartGroup.startReplaceGroup(12377012);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "35@2002L30");
                    machineConnectionState = machine;
                    snapshotStateMap = snapshotStateMap2;
                    list = list2;
                    str2 = null;
                    z = z3;
                    i2 = 10402250;
                    str = "CC(remember):BoardSettingsScreen.kt#9igjgp";
                    LocalizedUiKt.m8673UiTextIbK3jfQ("请先结束当前任务", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composerStartRestartGroup, 390, 0, 262138);
                    composer6 = composerStartRestartGroup;
                }
                composer6.endReplaceGroup();
                composer3 = composer6;
            }
            String boardMessage = machineConnectionState != null ? machineConnectionState.getBoardMessage() : str2;
            if (boardMessage == null) {
                composer3.startReplaceGroup(12465516);
                composer3.endReplaceGroup();
                composer4 = composer3;
            } else {
                composer3.startReplaceGroup(12465517);
                ComposerKt.sourceInformation(composer3, "*38@2200L10,38@2092L129");
                Composer composer8 = composer3;
                LocalizedUiKt.m8673UiTextIbK3jfQ(boardMessage, TestTagKt.testTag(Modifier.INSTANCE, "board_result"), machineConnectionState.getBoardError() ? CloudColors.INSTANCE.m8565getRed0d7_KjU() : CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer8, 48, 0, 196600);
                Composer composer9 = composer8;
                Unit unit = Unit.INSTANCE;
                composer9.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
                composer4 = composer9;
            }
            if (!list.isEmpty() || machineConnectionState == null || !machineConnectionState.getConnected() || machineConnectionState.getBoardBusy()) {
                composer4.startReplaceGroup(i2);
                composer5 = composer4;
            } else {
                composer4.startReplaceGroup(-415232492);
                ComposerKt.sourceInformation(composer4, "40@2309L28");
                Composer composer10 = composer4;
                LocalizedUiKt.m8673UiTextIbK3jfQ("点击读取参数", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer10, 390, 0, 262138);
                composer5 = composer10;
            }
            composer5.endReplaceGroup();
            Modifier modifierTestTag3 = TestTagKt.testTag(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "board_parameters");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            PaddingValues paddingValuesM1444PaddingValuesa9UjIt4$default = PaddingKt.m1444PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, C1364Dp.m8149constructorimpl(12.0f), 7, null);
            Arrangement.HorizontalOrVertical horizontalOrVertical = horizontalOrVerticalM1317spacedBy0680j_6;
            ComposerKt.sourceInformationMarkerStart(composer5, -415225924, str);
            final List<BoardParameter> list5 = list;
            final SnapshotStateMap snapshotStateMap3 = snapshotStateMap;
            final boolean z5 = z;
            final Map map2 = map;
            boolean zChangedInstance4 = composer5.changedInstance(list5) | composer5.changed(snapshotStateMap3) | composer5.changed(z5) | composer5.changedInstance(map2);
            Object objRememberedValue5 = composer5.rememberedValue();
            if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return BoardSettingsScreenKt.BoardSettingsScreen$lambda$21$lambda$20$lambda$19(list5, snapshotStateMap3, z5, map2, (LazyListScope) obj3);
                    }
                };
                composer5.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer5);
            Composer composer11 = composer5;
            LazyDslKt.LazyColumn(modifierTestTag3, null, paddingValuesM1444PaddingValuesa9UjIt4$default, false, horizontalOrVertical, null, null, false, null, (Function1) objRememberedValue5, composer11, 24960, Videoio.CAP_PROP_XI_CC_MATRIX_23);
            Composer composer12 = composer11;
            ComposerKt.sourceInformationMarkerEnd(composer12);
            ComposerKt.sourceInformationMarkerEnd(composer12);
            composer12.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer12);
            ComposerKt.sourceInformationMarkerEnd(composer12);
            ComposerKt.sourceInformationMarkerEnd(composer12);
            composer2 = composer12;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer12;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return BoardSettingsScreenKt.BoardSettingsScreen$lambda$22(state, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    static final Unit BoardSettingsScreen$lambda$21$lambda$11$lambda$8$lambda$7(MachineConnectionState machineConnectionState) {
        if (machineConnectionState != null) {
            machineConnectionState.readBoardParameters();
        }
        return Unit.INSTANCE;
    }

    static final Unit BoardSettingsScreen$lambda$21$lambda$11$lambda$10$lambda$9(MachineConnectionState machineConnectionState, SnapshotStateMap snapshotStateMap) {
        if (machineConnectionState != null) {
            machineConnectionState.saveBoardParameters(snapshotStateMap.toMap());
        }
        return Unit.INSTANCE;
    }

    static final Unit BoardSettingsScreen$lambda$21$lambda$13$lambda$12(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.DEVICE_DETAIL);
        return Unit.INSTANCE;
    }

    static final Unit BoardSettingsScreen$lambda$21$lambda$20$lambda$19(final List list, final SnapshotStateMap snapshotStateMap, final boolean z, final Map map, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BoardSettingsScreenKt.BoardSettingsScreen$lambda$21$lambda$20$lambda$19$lambda$15((BoardParameter) obj);
            }
        };
        final C1831x9790a452 c1831x9790a452 = new Function1() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$lambda$21$lambda$20$lambda$19$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(BoardParameter boardParameter) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((BoardParameter) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$lambda$21$lambda$20$lambda$19$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$lambda$21$lambda$20$lambda$19$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return c1831x9790a452.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$lambda$21$lambda$20$lambda$19$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                boolean z2 = false;
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final BoardParameter boardParameter = (BoardParameter) list.get(i);
                composer.startReplaceGroup(-416105898);
                ComposerKt.sourceInformation(composer, "CN(row)*43@2607L22,46@2808L65,43@2561L523:BoardSettingsScreen.kt#o00eoc");
                String str = (String) snapshotStateMap.get(Integer.valueOf(boardParameter.getNumber()));
                if (str == null) {
                    str = "";
                }
                ComposableLambda composableLambdaRememberComposableLambda = null;
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "board_value_" + boardParameter.getNumber());
                if (z && boardParameter.getEditable()) {
                    z2 = true;
                }
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7833getDecimalPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                boolean zContainsKey = map.containsKey(Integer.valueOf(boardParameter.getNumber()));
                final String str2 = (String) map.get(Integer.valueOf(boardParameter.getNumber()));
                if (str2 == null) {
                    composer.startReplaceGroup(-415638885);
                } else {
                    composer.startReplaceGroup(-415638884);
                    ComposerKt.sourceInformation(composer, "*48@3059L23");
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1064227141, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$1$4$1$2$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i4) {
                            ComposerKt.sourceInformation(composer2, "C48@3060L21:BoardSettingsScreen.kt#o00eoc");
                            if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1064227141, i4, -1, "com.example.xie.workbench.BoardSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BoardSettingsScreen.kt:48)");
                            }
                            String str3 = str2;
                            if (str3 == null) {
                                str3 = "";
                            }
                            LocalizedUiKt.m8673UiTextIbK3jfQ(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer2, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54);
                }
                composer.endReplaceGroup();
                ComposableLambda composableLambda = composableLambdaRememberComposableLambda;
                ComposerKt.sourceInformationMarkerStart(composer, -13421800, "CC(remember):BoardSettingsScreen.kt#9igjgp");
                boolean zChanged = composer.changed(snapshotStateMap) | composer.changed(boardParameter);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final SnapshotStateMap snapshotStateMap2 = snapshotStateMap;
                    objRememberedValue = (Function1) new Function1<String, Unit>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$1$4$1$2$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                            invoke2(str3);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            snapshotStateMap2.put(Integer.valueOf(boardParameter.getNumber()), it);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                OutlinedTextFieldKt.OutlinedTextField(str, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1871402760, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$1$4$1$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C46@2830L23,46@2809L63:BoardSettingsScreen.kt#o00eoc");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1871402760, i4, -1, "com.example.xie.workbench.BoardSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BoardSettingsScreen.kt:46)");
                        }
                        LocalizedUiKt.m8673UiTextIbK3jfQ(boardParameter.getKey() + " · " + LocalizedUiKt.uiText(boardParameter.getDescription(), composer2, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer2, 0, 12582912, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) composableLambda, zContainsKey, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 12779520, 0, 8212400);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    static final Object BoardSettingsScreen$lambda$21$lambda$20$lambda$19$lambda$15(BoardParameter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getNumber());
    }
}
