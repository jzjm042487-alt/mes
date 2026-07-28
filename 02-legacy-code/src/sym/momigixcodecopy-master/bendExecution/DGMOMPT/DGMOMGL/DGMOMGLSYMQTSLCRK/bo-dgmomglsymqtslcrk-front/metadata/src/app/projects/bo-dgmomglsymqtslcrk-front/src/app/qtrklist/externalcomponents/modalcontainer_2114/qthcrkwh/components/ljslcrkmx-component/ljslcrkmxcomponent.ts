
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { EditorTypes } from '@farris/ui-datagrid-editors';
import { CalculationType, DatagridComponent, GRID_SETTINGS_HTTP } from '@farris/ui-datagrid';
import { CommonUtils } from '@farris/ui-common';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer2114qthcrkwhLjslcrkmxComponentViewmodel } from '../../viewmodels/ljslcrkmxcomponentviewmodel';
import { Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKRepository } from '../../models/dgmomglljjckglslcrkrepository';
import { Modalcontainer2114qthcrkwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer2114qthcrkwhLjslcrkmxComponentViewmodelForm } from '../../viewmodels/form/ljslcrkmxcomponentviewmodelform';
import { Modalcontainer2114qthcrkwhLjslcrkmxComponentViewmodelUIState } from '../../viewmodels/uistate/ljslcrkmxcomponentviewmodeluistate';
import { Modalcontainer2114qthcrkwhljslcrkmxAddItem1Handler } from '../../viewmodels/handlers/ljslcrkmxadditem1handler';
import { Modalcontainer2114qthcrkwhljslcrkmxRemoveItem1Handler } from '../../viewmodels/handlers/ljslcrkmxremoveitem1handler';
import { Modalcontainer2114qthcrkwhrootviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/rootviewmodelbatchdelete1handler';
import { Modalcontainer2114qthcrkwhmomIsSpecialUseValueChangedHandler } from '../../viewmodels/handlers/momisspecialusevaluechangedhandler';
import { Modalcontainer2114qthcrkwhmomIsSpecialUseFieldValueChangedHandler } from '../../viewmodels/handlers/momisspecialusefieldvaluechangedhandler';
import { Modalcontainer2114qthcrkwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPickingHandler } from '../../viewmodels/handlers/momgoodsallocationmomgoodsallocationmomgoodsallocationlookuppickinghandler';
import { Modalcontainer2114qthcrkwhmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChangedHandler } from '../../viewmodels/handlers/mommaterialidmommaterialidmommaterialnamefieldvaluechangedhandler';
import { QTHCRKWHFrmControllerService as QTHCRKWHFrmControllerService1 } from '../../services/qthcrkwh_frm_controller';

@Component({
    selector: 'app-ljslcrkmxcomponent',
    templateUrl: './ljslcrkmxcomponent.html',
    styleUrls: ['./ljslcrkmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'QTHCRKWH-6s0n-component_qthcrkwh_ljslcrkmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKRepository },
        Modalcontainer2114qthcrkwhLangService,
        { provide: NAMESPACE, useValue: 'QTHCRKWH-6s0n-component_qthcrkwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer2114qthcrkwhLjslcrkmxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer2114qthcrkwhLjslcrkmxComponentViewmodelUIState },
        QTHCRKWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer2114qthcrkwhLjslcrkmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhljslcrkmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhljslcrkmxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhrootviewmodelbatchDelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhmomIsSpecialUseValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhmomIsSpecialUseFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPickingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChangedHandler, multi: true },
        ]
})
export class Modalcontainer2114qthcrkwhLjslcrkmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_ljslcrkmxDataGrid')
    dataGrid_ljslcrkmxDataGrid: DatagridComponent;
    dataGrid_ljslcrkmxColumns =[];
    @ViewChild('dataGrid_ljslcrkmxmomIsSpecialUseTemplate') dataGrid_ljslcrkmxmomIsSpecialUseTemplate: TemplateRef<any>;

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer2114qthcrkwhLjslcrkmxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2114qthcrkwhLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private farrisGridUtils: CommonUtils,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_ljslcrkmxDataGrid);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.dataGrid_ljslcrkmxColumns =[
            [
                {
                    id: 'momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt',
                    field: 'momMaterialId.momMaterialId_MomMaterialName',
                    width: 300,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.LOOKUP,
                        options: {
                            "type": 'EditorTypes.LOOKUP',
                            "uri": 'LJSLCRKMX.momMaterialId_MomMaterialId_MomMaterialName',
                            "readonly": false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momMaterialName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageIndex": null,
                            "displayType": 'List',
                            "mapFields": {'id':'momMaterialId.momMaterialId','momMaterialCode':'momMaterialId.momMaterialId_MomMaterialCode','momMaterialName':'momMaterialId.momMaterialId_MomMaterialName','momMark':'momMaterialId.momMaterialId_MomMark','momSpecifications':'momMaterialId.momMaterialId_MomSpecifications','momUnit':'momMaterialId.momMaterialId_MomUnit','momPeriodValidity':'momPeriodValidity','momInspectionCode':'momInspectionCode'},
                            "expandLevel":-1,
                            "showNavigation": true,
                            "cascadeStatus": 'enable',
                            "multipleChoiceSeparator": ',',
                            "useNewLayout": false,
                            "enableMultiFieldSearch": false,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable": true,
                            "enableCascade": false,
                            "showSelected": false,
                            "quickSelect": {
                                "enable": false,
                                "showItemsCount": 10,
                                "showMore": true
                            },
                            "useFavorite": true,
                            "enableFullTree": false,
                            "enableClear": false,
                            "loadTreeDataType": 'default',
                            "useTip": false,
                            "selectFirstInNav": false,
                            "loadDataWhenOpen": true,
                            "title": this.langService.transform("modalcontainer_2114_qthcrkwh_GridField/momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialName_510cd790_gr60/dialogTitle", this.lang, ""),
                            "nosearch": false,
                            "context": {
                                "enableExtendLoadMethod": true
                            },
                            "dictPicked": this.viewModel.momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged,
                            "isRecordSize": false,
                            "pageSize": 20,
                            "pageList": [10,20,30,50],
                            "viewType": 'text'
                        }
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_1pmi',
                    field: 'momMaterialId.momMaterialId_MomMaterialCode',
                    width: 300,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_1pmi", this.lang, "物料编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_5op8","title":"物料编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momMaterialId_MomMaterialId_MomMark_a9deeb5f_kb7f',
                    field: 'momMaterialId.momMaterialId_MomMark',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMark_a9deeb5f_kb7f", this.lang, "牌号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMark_a9deeb5f_s5fs","title":"牌号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momInspectionCode_a3fa103a_i4la',
                    field: 'momInspectionCode',
                    width: 300,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momInspectionCode_a3fa103a_i4la", this.lang, "检验编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInspectionCode_a3fa103a_b49w","title":"检验编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momPeriodValidity_335754bd_ensv',
                    field: 'momPeriodValidity',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momPeriodValidity_335754bd_ensv", this.lang, "有效期"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.DATEPICKER,
                        options: {"id":"momPeriodValidity_335754bd_l97m","title":"有效期","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.DATEPICKER","dateRange":false,"showTime":true,"showType":1,"dateFormat":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd HH:mm:ss","placeholder":"","showWeekNumbers":false,"dateRangeDatesDelimiter":"~","editable":true,"linkedLabelEnabled":false,"linkedLabelClick":"","hourStep":1,"minuteStep":1,"secondStep":1,"firstDayOfWeek":"mo"}
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd"}}
                },
                {
                    id: 'momBakingCount_2ee298ac_qhrp',
                    field: 'momBakingCount',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momBakingCount_2ee298ac_qhrp", this.lang, "烘焙次数"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momBakingCount_2ee298ac_0gih","title":"烘焙次数","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":0,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: (rowData) => { 

    if (rowData['momMaterialId']['momMaterialId_MomMaterialName'] == '焊丝') {
        return true;
    } else {
        return false;
    }
},
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momQuantity_77d9f688_rmcq',
                    field: 'momQuantity',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momQuantity_77d9f688_rmcq", this.lang, "入库数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momQuantity_77d9f688_3d4w","title":"入库数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um',
                    field: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um", this.lang, "货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.LOOKUP,
                        options: {
                            "type": 'EditorTypes.LOOKUP',
                            "uri": 'LJSLCRKMX.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation',
                            "readonly": false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momGoodsAllocation',
                            "valueField": 'id',
                            "pagination": null,
                            "pageIndex": null,
                            "displayType": 'List',
                            "mapFields": {'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'},
                            "expandLevel":-1,
                            "showNavigation": true,
                            "cascadeStatus": 'enable',
                            "multipleChoiceSeparator": ',',
                            "useNewLayout": false,
                            "enableMultiFieldSearch": false,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable": true,
                            "enableCascade": false,
                            "showSelected": false,
                            "quickSelect": {
                                "enable": false,
                                "showItemsCount": 10,
                                "showMore": true
                            },
                            "useFavorite": true,
                            "enableFullTree": false,
                            "enableClear": true,
                            "loadTreeDataType": 'default',
                            "useTip": false,
                            "selectFirstInNav": false,
                            "loadDataWhenOpen": true,
                            "title": this.langService.transform("modalcontainer_2114_qthcrkwh_GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_uz29/dialogTitle", this.lang, ""),
                            "nosearch": false,
                            "context": {
                                "enableExtendLoadMethod": true
                            },
                            "dictPicking": this.momGoodsAllocationMomGoodsAllocationMomGoodsAllocation77f232f3Uz29LookupPicking,
                            "isRecordSize": false,
                            "pageSize": 20,
                            "pageList": [10,20,30,50],
                            "viewType": 'text'
                        }
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momMaterialId_MomMaterialId_MomSpecifications_cd59270c_l6lh',
                    field: 'momMaterialId.momMaterialId_MomSpecifications',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomSpecifications_cd59270c_l6lh", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomSpecifications_cd59270c_pqu2","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momMaterialId_MomMaterialId_MomUnit_5fc14fd2_aaif',
                    field: 'momMaterialId.momMaterialId_MomUnit',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomUnit_5fc14fd2_aaif", this.lang, "单位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomUnit_5fc14fd2_7r73","title":"单位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_lgrb',
                    field: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_lgrb", this.lang, "库区名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_5q4t","title":"库区名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momIsSpecialUse_5b223a25_xcox',
                    field: 'momIsSpecialUse',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momIsSpecialUse_5b223a25_xcox", this.lang, "是否专用"),
                    dataType: 'enum',
                    template: this.dataGrid_ljslcrkmxmomIsSpecialUseTemplate,
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"momIsSpecialUse_5b223a25_smqg","title":"是否专用","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"valueChange":this.viewModel.momIsSpecialUseValueChanged,"data":[{"value": "0","name": this.langService.transform("modalcontainer_2114_qthcrkwh_GridField/momIsSpecialUse_5b223a25_xcox/enumData/0", this.lang, "否")},{"value": "1","name": this.langService.transform("modalcontainer_2114_qthcrkwh_GridField/momIsSpecialUse_5b223a25_xcox/enumData/1", this.lang, "是")}],"autoWidth":true,"showDisabledItem":true}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: 
                    {
                        "type": "enum",
                        "options":
                        {
                            "valueField": "value",
                            "textField": "name",
                            "data": [
                                {
                                    "value": "0",
                                    "name": this.langService.transform("modalcontainer_2114_qthcrkwh_GridField/momIsSpecialUse_5b223a25_xcox/enumData/0", this.lang, "否")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("modalcontainer_2114_qthcrkwh_GridField/momIsSpecialUse_5b223a25_xcox/enumData/1", this.lang, "是")
                                }]
                        }
                    }
                },
                {
                    id: 'momJobNumber_a4ae188b_xni0',
                    field: 'momJobNumber',
                    width: 400,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momJobNumber_a4ae188b_xni0", this.lang, "工号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTAREA,
                        options: {"id":"momJobNumber_a4ae188b_p8yp","title":"工号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTAREA","editType":"dialog","dialogWidth":500,"dialogHeight":400,"enableWordCount":false,"countType":"surplus","onlyShowInDialog":false,"maxLength":255}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: (rowData) => {
                return this.viewModel.expression.eval('a4ae188b-964a-438c-b814-4a0a1451a984_readonly', this.viewModel, rowData);
            },
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momComponentDrawing_4a4c2665_njur',
                    field: 'momComponentDrawing',
                    width: 300,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momComponentDrawing_4a4c2665_njur", this.lang, "部件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momComponentDrawing_4a4c2665_9yoo","title":"部件图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momWorkOrderRemarks_22eb2b85_11wa',
                    field: 'momWorkOrderRemarks',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_momWorkOrderRemarks_22eb2b85_11wa", this.lang, "备注"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momWorkOrderRemarks_22eb2b85_3lfy","title":"备注","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":4000}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                }
            ]
        ]; 
        this.viewModel.dataGrid_ljslcrkmxColumns= this.dataGrid_ljslcrkmxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_ljslcrkmxColumns";
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.farrisGridUtils = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    momMaterialIdMomMaterialIdMomMaterialName510cd790Gr60LookupPicked = (data) => {
        return this.viewModel.momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged.call(this, data);
    }; 
    momGoodsAllocationMomGoodsAllocationMomGoodsAllocation77f232f3Uz29LookupPicking = (data) => {
        return this.viewModel.momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    dataGrid_ljslcrkmxRowStyle= (rowData) => {
    return {
        style: {
            "font-size": "20px",
        }
    };
}
    dataGrid_ljslcrkmxlineNumberTitle = this.langService.transform("modalcontainer_2114_qthcrkwh_DataGrid/dataGrid_ljslcrkmx/lineNumberTitle", this.lang, "");
}