
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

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

import { Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodel } from '../../viewmodels/dgmomglykrwmxcomponentviewmodel';
import { Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWRepository } from '../../models/dgmomglykrwrepository';
import { Modalcontainer1923dgmomglykrwcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodelForm } from '../../viewmodels/form/dgmomglykrwmxcomponentviewmodelform';
import { Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglykrwmxcomponentviewmodeluistate';
import { Modalcontainer1923dgmomglykrwcarddgmomglykrwmxAddItem1Handler } from '../../viewmodels/handlers/dgmomglykrwmxadditem1handler';
import { Modalcontainer1923dgmomglykrwcarddgmomglykrwmxRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglykrwmxremoveitem1handler';
import { Modalcontainer1923dgmomglykrwcarddgmomglykrwmxcomponentviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/dgmomglykrwmxcomponentviewmodelbatchdelete1handler';
import { Modalcontainer1923dgmomglykrwcarddgmomglykrwmxcomponentviewmodelmomBasicDataMomBasicDataMomInspectionCodeLookupPicking1Handler } from '../../viewmodels/handlers/dgmomglykrwmxcomponentviewmodelmombasicdatamombasicdatamominspectioncodelookuppicking1handler';
import { Modalcontainer1923dgmomglykrwcardrootviewmodelopenBatchEditDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopenbatcheditdialog1handler';
import { Modalcontainer1923dgmomglykrwcardmomlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShowHandler } from '../../viewmodels/handlers/momlnventorymomlnventorymommaterialidmominspectioncodebeforeshowhandler';
import { Modalcontainer1923dgmomglykrwcardmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShowHandler } from '../../viewmodels/handlers/momgoodsallocationmoveonmomgoodsallocationmoveonmomgoodsallocationbeforeshowhandler';
import { Modalcontainer1923dgmomglykrwcarddgmomglykrwmxcomponentviewmodelmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow1Handler } from '../../viewmodels/handlers/dgmomglykrwmxcomponentviewmodelmomgoodsallocationmoveonmomgoodsallocationmoveonmomgoodsallocationbeforeshow1handler';
import { DGMOMGLYKRWCardFrmControllerService as DGMOMGLYKRWCardFrmControllerService1 } from '../../services/dgmomglykrwcard_frm_controller';

@Component({
    selector: 'app-dgmomglykrwmxcomponent',
    templateUrl: './dgmomglykrwmxcomponent.html',
    styleUrls: ['./dgmomglykrwmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard_dgmomglykrwmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWRepository },
        Modalcontainer1923dgmomglykrwcardLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodelUIState },
        DGMOMGLYKRWCardFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcarddgmomglykrwmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcarddgmomglykrwmxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcarddgmomglykrwmxcomponentviewmodelbatchDelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcarddgmomglykrwmxcomponentviewmodelmomBasicDataMomBasicDataMomInspectionCodeLookupPicking1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardrootviewmodelopenBatchEditDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardmomlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcarddgmomglykrwmxcomponentviewmodelmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow1Handler, multi: true },
]
})
export class Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglykrwmxDataGrid')
    dataGrid_dgmomglykrwmxDataGrid: DatagridComponent;
    dataGrid_dgmomglykrwmxColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer1923dgmomglykrwcardLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglykrwmxDataGrid);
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
        this.dataGrid_dgmomglykrwmxColumns =[
            [
                {
                    id: 'momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_ds9z',
                    field: 'momProductionOrderId.momProductionOrderId_momJobNumber',
                    width: 150,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_ds9z", this.lang, "工号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLYKRWMX.momProductionOrderId_MomProductionOrderId_momJobNumber',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momJobNumber',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momProductionOrderId.momProductionOrderId','momJobNumber':'momProductionOrderId.momProductionOrderId_momJobNumber','momPartsDrawingNumber':'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":false,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_1923_dgmomglykrwcard_GridField/momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_ds9z/editor/LookupEdit/momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_o5q3/dialogTitle", this.lang, "工号"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "enableClear": true,
                            "isRecordSize": false
        }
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
                    readonly: 
(rowData) => { 
    console.log("rowData", rowData)
    if (rowData['momEditState'] == '1') {
        return true;
    } else {
        return false;
    }
},
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_050d2e6d_ih8z',
                    field: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_050d2e6d_ih8z", this.lang, "部件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_050d2e6d_0hkg","title":"部件图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momInspectionCode_f7a8e763_aw7c',
                    field: 'momInspectionCode',
                    width: 400,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momInspectionCode_f7a8e763_aw7c", this.lang, "检验编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLYKRWMX.momInspectionCode',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momInspectionCode',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momlnventory.momlnventory','momInspectionCode':'momInspectionCode','momPeriodValidity':'momlnventory.momlnventory_MomMaterialId_MomPeriodValidity','momMaterialId.momMaterialId':'momBasicData.momBasicData','momMaterialId.momMaterialId_MomMaterialName':'momBasicData.momBasicData_MomMaterialName','momMaterialId.momMaterialId_MomMark':'momBasicData.momBasicData_MomMark','momMaterialId.momMaterialId_MomSpecifications':'momBasicData.momBasicData_MomSpecifications','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut','momReservoirAreaId.momReservoirAreaId':'momReservoirAreaMoveOut.momReservoirAreaMoveOut','momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomUnit':'momBasicData.momBasicData_MomUnit','momPhysicallnventory':'momlnventory.momlnventory_MomPhysicallnventory','momReservoirAreaId.momReservoirArea_MomReservoirAreaName':'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation','momMaterialId.momMaterialId_MomMaterialCode':'momBasicData.momBasicData_MomMaterialCode'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_1923_dgmomglykrwcard_GridField/momInspectionCode_f7a8e763_aw7c/editor/LookupEdit/momInspectionCode_f7a8e763_iznj/dialogTitle", this.lang, "检验编码"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "beforeShow": this.viewModel.momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow,
                            "enableClear": true,
                            "isRecordSize": false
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
                    readonly: (rowData) => { 
    if (rowData['momEditState'] == '1') {
        return true;
    } else {
        return false;
    }
},
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momBasicData_MomBasicData_MomMaterialName_f0076405_ayqf',
                    field: 'momBasicData.momBasicData_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMaterialName_f0076405_ayqf", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBasicData_MomBasicData_MomMaterialName_f0076405_non9","title":"物料名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momBasicData_MomBasicData_MomMark_2dcb0e0c_qe57',
                    field: 'momBasicData.momBasicData_MomMark',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMark_2dcb0e0c_qe57", this.lang, "牌号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBasicData_MomBasicData_MomMark_2dcb0e0c_44wx","title":"牌号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momBasicData_MomBasicData_MomSpecifications_d8f71468_k65h',
                    field: 'momBasicData.momBasicData_MomSpecifications',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomSpecifications_d8f71468_k65h", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBasicData_MomBasicData_MomSpecifications_d8f71468_6ejz","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momlnventory_Momlnventory_MomPhysicallnventory_feab0da8_luq5',
                    field: 'momlnventory.momlnventory_MomPhysicallnventory',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momlnventory_Momlnventory_MomPhysicallnventory_feab0da8_luq5", this.lang, "实物库存"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momlnventory_Momlnventory_MomPhysicallnventory_feab0da8_btus","title":"实物库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momNumber_f15316a3_e0jb',
                    field: 'momNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momNumber_f15316a3_e0jb", this.lang, "移库数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momNumber_f15316a3_d5xy","title":"移库数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0.01,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","prefix":"","suffix":"","decimal":"."}}
                },
                {
                    id: 'momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_6f930b29_b36b',
                    field: 'momlnventory.momlnventory_MomMaterialId_MomPeriodValidity',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_6f930b29_b36b", this.lang, "有效期"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.DATEPICKER,
                        options: {"id":"momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_6f930b29_xcxy","title":"有效期","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.DATEPICKER","format":"yyyy-MM-dd","dateRange":false,"showTime":true,"showType":1,"dateFormat":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","placeholder":"","showWeekNumbers":false,"dateRangeDatesDelimiter":"~","editable":true,"linkedLabelEnabled":false,"linkedLabelClick":"","hourStep":1,"minuteStep":1,"secondStep":1,"firstDayOfWeek":"mo"}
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
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_il1p',
                    field: 'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation',
                    width: 200,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_il1p", this.lang, "移入货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLYKRWMX.momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momGoodsAllocation',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn','momGoodsAllocation':'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirAreaMoveOn.momReservoirAreaMoveOn','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_1923_dgmomglykrwcard_GridField/momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_il1p/editor/LookupEdit/momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_pn06/dialogTitle", this.lang, "移入货位"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "beforeShow": this.viewModel.momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow,
                            "enableClear": true,
                            "isRecordSize": false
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
                    readonly: (rowData) => { 
    if (rowData['momEditState'] == '1') {
        return true;
    } else {
        return false;
    }
},
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation_b383a9f0_dja6',
                    field: 'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation_b383a9f0_dja6", this.lang, "移出货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation_b383a9f0_m520","title":"移出货位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_i8gx',
                    field: 'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName',
                    width: 200,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_i8gx", this.lang, "移入库区"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLYKRWMX.momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momReservoirAreaName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momReservoirAreaMoveOn.momReservoirAreaMoveOn','momReservoirAreaName':'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_1923_dgmomglykrwcard_GridField/momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_i8gx/editor/LookupEdit/momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_2m9c/dialogTitle", this.lang, "移入库区"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "beforeShow": this.viewModel.dgmomglykrwmxcomponentviewmodelmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow1,
                            "enableClear": true,
                            "isRecordSize": false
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
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName_7799cabf_91lo',
                    field: 'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName_7799cabf_91lo", this.lang, "移出库区"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName_7799cabf_jzb9","title":"移出库区","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momBasicData_MomBasicData_MomMaterialCode_32196e32_1qjz',
                    field: 'momBasicData.momBasicData_MomMaterialCode',
                    width: 200,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMaterialCode_32196e32_1qjz", this.lang, "物料编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLYKRWMX.momBasicData_MomBasicData_MomMaterialCode',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momMaterialId.momMaterialId_MomMaterialCode',
                            "valueField": 'momMaterialId.momMaterialId',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'momMaterialId.momMaterialId_MomMaterialCode':'momBasicData.momBasicData_MomMaterialCode','momMaterialId.momMaterialId_MomMaterialName':'momBasicData.momBasicData_MomMaterialName','momMaterialId.momMaterialId_MomSpecifications':'momBasicData.momBasicData_MomSpecifications','momMaterialId.momMaterialId_MomMark':'momBasicData.momBasicData_MomMark','momMaterialId.momMaterialId_MomPeriodValidity':'momBasicData.momBasicData_MomPeriodValidity','momMaterialId.momMaterialId_MomInspectionCode':'momInspectionCode','momPhysicallnventory':'momlnventory.momlnventory_MomPhysicallnventory','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation','momReservoirAreaId.momReservoirArea_MomReservoirAreaName':'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName','momMaterialId.momMaterialId_MomQuantity':'momNumber','id':'momlnventory.momlnventory','momMaterialId.momMaterialId':'momBasicData.momBasicData','momReservoirAreaId.momReservoirAreaId':'momReservoirAreaMoveOut.momReservoirAreaMoveOut','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_1923_dgmomglykrwcard_GridField/momBasicData_MomBasicData_MomMaterialCode_32196e32_1qjz/editor/LookupEdit/momBasicData_MomBasicData_MomMaterialCode_32196e32_khdz/dialogTitle", this.lang, "物料编码"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "enableClear": false,
                            "isRecordSize": false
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
                    readonly: (rowData) => { 
    if (rowData['momEditState'] == '1') {
        return true;
    } else {
        return false;
    }
},
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momBasicData_MomBasicData_MomUnit_1f0b4105_eyej',
                    field: 'momBasicData.momBasicData_MomUnit',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomUnit_1f0b4105_eyej", this.lang, "单位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBasicData_MomBasicData_MomUnit_1f0b4105_nred","title":"单位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
        this.viewModel.dataGrid_dgmomglykrwmxColumns= this.dataGrid_dgmomglykrwmxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglykrwmxColumns";
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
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
    momInspectionCodeF7a8e763IznjLookupPicking = (data) => {
        return this.viewModel.momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow.call(this, data);
    }; 
    momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationE6ec9102Pn06LookupPicking = (data) => {
        return this.viewModel.momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow.call(this, data);
    }; 
    momReservoirAreaMoveOnMomReservoirAreaMoveOnMomReservoirAreaName9fff51522m9cLookupPicking = (data) => {
        return this.viewModel.dgmomglykrwmxcomponentviewmodelmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow1.call(this, data);
    }; 
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    dataGrid_dgmomglykrwmxFooterStyle= () => {
    return {
        style: {
            color: '#5A8129',
            background: '#CCE7A4'
        }
    };
}
    
    dataGrid_dgmomglykrwmxlineNumberTitle = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_DataGrid/dataGrid_dgmomglykrwmx/lineNumberTitle", this.lang, "");
}