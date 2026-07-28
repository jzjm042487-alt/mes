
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

import { DgmomglhqyhbjhmxComponentViewmodel } from '../../viewmodels/dgmomglhqyhbjhmxcomponentviewmodel';
import { DGMOMGLHQYHBJHRepository } from '../../models/dgmomglhqyhbjhrepository';
import { LangService } from '../../lang/lang-pipe';

import { DgmomglhqyhbjhmxComponentViewmodelForm } from '../../viewmodels/form/dgmomglhqyhbjhmxcomponentviewmodelform';
import { DgmomglhqyhbjhmxComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglhqyhbjhmxcomponentviewmodeluistate';
import { dgmomglhqyhbjhmxAddItem1Handler } from '../../viewmodels/handlers/dgmomglhqyhbjhmxadditem1handler';
import { dgmomglhqyhbjhmxRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglhqyhbjhmxremoveitem1handler';
import { dgmomglhqyhbjhmxcomponentviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/dgmomglhqyhbjhmxcomponentviewmodelbatchdelete1handler';
import { rootviewmodelRemoveItem1Handler } from '../../viewmodels/handlers/rootviewmodelremoveitem1handler';
import { momMaterialIDMomMaterialIDMomMaterialNameOnHiddenHandler } from '../../viewmodels/handlers/mommaterialidmommaterialidmommaterialnameonhiddenhandler';
import { componentAfterViewInitHandler } from '../../viewmodels/handlers/componentafterviewinithandler';
import { dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit1Handler } from '../../viewmodels/handlers/dgmomglhqyhbjhmxcomponentviewmodelcomponentafterviewinit1handler';
import { dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2Handler } from '../../viewmodels/handlers/dgmomglhqyhbjhmxcomponentviewmodelcomponentafterviewinit2handler';
import { momNumberFieldValueChangedHandler } from '../../viewmodels/handlers/momnumberfieldvaluechangedhandler';
import { dgmomglhqyhbjhmxcomponentviewmodelsontablenumclick1Handler } from '../../viewmodels/handlers/dgmomglhqyhbjhmxcomponentviewmodelsontablenumclick1handler';
import { dgmomglhqyhbjhmxcomponentviewmodelopenDialog2Handler } from '../../viewmodels/handlers/dgmomglhqyhbjhmxcomponentviewmodelopendialog2handler';
import { momProductionOrderIdMomProductionOrderIdmomJobNumberClearHandler } from '../../viewmodels/handlers/momproductionorderidmomproductionorderidmomjobnumberclearhandler';
import { momMaterialIDMomMaterialIDMomMaterialCodeFieldValueChangingHandler } from '../../viewmodels/handlers/mommaterialidmommaterialidmommaterialcodefieldvaluechanginghandler';
import { momMaterialIDMomMaterialIDMomMaterialCodeOnShownHandler } from '../../viewmodels/handlers/mommaterialidmommaterialidmommaterialcodeonshownhandler';
import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Component({
    selector: 'app-dgmomglhqyhbjhmxcomponent',
    templateUrl: './dgmomglhqyhbjhmxcomponent.html',
    styleUrls: ['./dgmomglhqyhbjhmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'dgmomglhqyhbjhmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYHBJHRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: DgmomglhqyhbjhmxComponentViewmodelForm },
        { provide: UIState, useClass: DgmomglhqyhbjhmxComponentViewmodelUIState },
        BakingPlanWHFrmControllerService1,
        { provide: ViewModel, useClass: DgmomglhqyhbjhmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglhqyhbjhmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglhqyhbjhmxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglhqyhbjhmxcomponentviewmodelbatchDelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momMaterialIDMomMaterialIDMomMaterialNameOnHiddenHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: componentAfterViewInitHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momNumberFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglhqyhbjhmxcomponentviewmodelsontablenumclick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglhqyhbjhmxcomponentviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momProductionOrderIdMomProductionOrderIdmomJobNumberClearHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momMaterialIDMomMaterialIDMomMaterialCodeFieldValueChangingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momMaterialIDMomMaterialIDMomMaterialCodeOnShownHandler, multi: true },
        ]
})
export class DgmomglhqyhbjhmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglhqyhbjhmxDataGrid')
    dataGrid_dgmomglhqyhbjhmxDataGrid: DatagridComponent;
    dataGrid_dgmomglhqyhbjhmxColumns =[];
    @ViewChild('dataGrid_dgmomglhqyhbjhmxmanageTemplate') dataGrid_dgmomglhqyhbjhmxmanageTemplate: TemplateRef<any>;

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: DgmomglhqyhbjhmxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: LangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglhqyhbjhmxDataGrid);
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
        this.dataGrid_dgmomglhqyhbjhmxColumns =[
            [
                {
                    id: 'momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_lquh',
                    field: 'momProductionOrderId.momProductionOrderId_momJobNumber',
                    width: 150,
                    title: this.langService.transform("momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_lquh", this.lang, "工号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLHQYHBJHMX.momProductionOrderId_MomProductionOrderId_momJobNumber',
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
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("GridField/momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_lquh/editor/LookupEdit/momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_d8mu/dialogTitle", this.lang, "工号"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "clear": this.viewModel.momProductionOrderIdMomProductionOrderIdmomJobNumberClear,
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
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_b16fe1be_k29h',
                    field: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
                    width: 120,
                    title: this.langService.transform("momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_b16fe1be_k29h", this.lang, "部件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_b16fe1be_6e4t","title":"部件图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    visible: (rowData) => {
                return this.viewModel.expression.eval('b16fe1be-8f9f-410a-8798-ca865a6aed18_visible', this.viewModel, rowData);
            },
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_wefo',
                    field: 'momMaterialID.momMaterialID_MomMaterialCode',
                    width: 350,
                    title: this.langService.transform("momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_wefo", this.lang, "物料编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLHQYHBJHMX.momMaterialID_MomMaterialID_MomMaterialCode',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momMaterialCode',
                            "valueField": 'momMark',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momMaterialID.momMaterialID,momMaterialID.momMaterialID_ID','momMaterialCode':'momMaterialID.momMaterialID_MomMaterialCode','momMaterialName':'momMaterialID.momMaterialID_MomMaterialName','momMark':'momMaterialID.momMaterialID_MomMark','momSpecifications':'momMaterialID.momMaterialID_MomSpecifications','momUnit':'momMaterialID.momMaterialID_MomUnit','momPeriodValidity':'momInventory.momInventory_MomMaterialId_MomPeriodValidity'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("GridField/momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_wefo/editor/LookupEdit/momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_95gj/dialogTitle", this.lang, "物料编码"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "clear": this.viewModel.momProductionOrderIdMomProductionOrderIdmomJobNumberClear,
                            "showPanel": this.viewModel.momMaterialIDMomMaterialIDMomMaterialCodeOnShown,
                            "beforeShow": this.viewModel.momMaterialIDMomMaterialIDMomMaterialCodeOnShown,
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
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momMaterialID_MomMaterialID_MomMaterialName_064b5b46_qpa5',
                    field: 'momMaterialID.momMaterialID_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("momMaterialID_MomMaterialID_MomMaterialName_064b5b46_qpa5", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialID_MomMaterialID_MomMaterialName_064b5b46_6scj","title":"物料名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialID_MomMaterialID_MomMark_270eebf1_56xd',
                    field: 'momMaterialID.momMaterialID_MomMark',
                    width: 120,
                    title: this.langService.transform("momMaterialID_MomMaterialID_MomMark_270eebf1_56xd", this.lang, "牌号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialID_MomMaterialID_MomMark_270eebf1_42ws","title":"牌号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialID_MomMaterialID_MomSpecifications_5fb6bcae_y2lj',
                    field: 'momMaterialID.momMaterialID_MomSpecifications',
                    width: 120,
                    title: this.langService.transform("momMaterialID_MomMaterialID_MomSpecifications_5fb6bcae_y2lj", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialID_MomMaterialID_MomSpecifications_5fb6bcae_5z6g","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialID_MomMaterialID_MomUnit_23282024_9v80',
                    field: 'momMaterialID.momMaterialID_MomUnit',
                    width: 120,
                    title: this.langService.transform("momMaterialID_MomMaterialID_MomUnit_23282024_9v80", this.lang, "单位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialID_MomMaterialID_MomUnit_23282024_aigi","title":"单位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momAvailableStock_5bfc32f1_st7f',
                    field: 'momAvailableStock',
                    width: 120,
                    title: this.langService.transform("momAvailableStock_5bfc32f1_st7f", this.lang, "通用料数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momAvailableStock_5bfc32f1_k6x3","title":"通用料数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":0,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'dedicatedQuantity_ff00d37d_3snv',
                    field: 'dedicatedQuantity',
                    width: 120,
                    title: this.langService.transform("dedicatedQuantity_ff00d37d_3snv", this.lang, "专用料数量"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"dedicatedQuantity_ff00d37d_3n3u","title":"专用料数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momNumber_bfbff178_ssz6',
                    field: 'momNumber',
                    width: 120,
                    title: this.langService.transform("momNumber_bfbff178_ssz6", this.lang, "数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momNumber_bfbff178_1s9u","title":"数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
                    footer: {
                
                        options: {
                    
                        calculationType: CalculationType.sum,
                        },
                    formatter: 
  (value, rowData) => {
    return value;
  },
                    align: 'left'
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
                    id: 'momBakedInventory_3e2c8f6d_phis',
                    field: 'momBakedInventory',
                    width: 120,
                    title: this.langService.transform("momBakedInventory_3e2c8f6d_phis", this.lang, "已烘焙库存"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBakedInventory_3e2c8f6d_tns2","title":"已烘焙库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momNetRequirement_745cff48_4rlt',
                    field: 'momNetRequirement',
                    width: 120,
                    title: this.langService.transform("momNetRequirement_745cff48_4rlt", this.lang, "净需求量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momNetRequirement_745cff48_cpgn","title":"净需求量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momNotes_f74c7a92_9wlg',
                    field: 'momNotes',
                    width: 200,
                    title: this.langService.transform("momNotes_f74c7a92_9wlg", this.lang, "备注"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTAREA,
                        options: {"id":"momNotes_f74c7a92_5eqo","title":"备注","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTAREA","editType":"default","enableWordCount":false,"countType":"surplus","onlyShowInDialog":false,"maxLength":999}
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
                    id: 'dataGrid_dgmomglhqyhbjhmx_caozuolie',
                    width: 120,
                    title: this.langService.transform("DataGrid/dataGrid_dgmomglhqyhbjhmx/OperateColumn", this.lang, "操作"),
                    dataType: 'string',
                    template: this.dataGrid_dgmomglhqyhbjhmxmanageTemplate,
                    align: 'center',
                    halign: 'center',
                    isMultilingualField: false,
                    fixed: 'right',
                    visible: () => { return true;},
                    filter: false,
                }
            ]
        ]; 
        this.viewModel.dataGrid_dgmomglhqyhbjhmxColumns= this.dataGrid_dgmomglhqyhbjhmxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglhqyhbjhmxColumns";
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
    momMaterialIDMomMaterialIDMomMaterialCode2a7f28c195gjLookupPicking = (data) => {
        return this.viewModel.momMaterialIDMomMaterialIDMomMaterialCodeOnShown.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    dataGrid_dgmomglhqyhbjhmxFooterStyle= () => {
    return {
        style: {
            color: '#5A8129',
            background: '#CCE7A4'
        }
    };
}
    dataGrid_dgmomglhqyhbjhmxlineNumberTitle = this.langService.transform("DataGrid/dataGrid_dgmomglhqyhbjhmx/lineNumberTitle", this.lang, "");
}