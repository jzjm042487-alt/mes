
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

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer6460ljrkwhDgmomljcrkmxsymComponentViewmodel } from '../../viewmodels/dgmomljcrkmxsymcomponentviewmodel';
import { Modalcontainer6460ljrkwhDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer6460ljrkwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer6460ljrkwhDgmomljcrkmxsymComponentViewmodelForm } from '../../viewmodels/form/dgmomljcrkmxsymcomponentviewmodelform';
import { Modalcontainer6460ljrkwhDgmomljcrkmxsymComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomljcrkmxsymcomponentviewmodeluistate';
import { Modalcontainer6460ljrkwhdgmomljcrkmxsymAddItem1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymadditem1handler';
import { Modalcontainer6460ljrkwhdgmomljcrkmxsymRemoveItem1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymremoveitem1handler';
import { Modalcontainer6460ljrkwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShowHandler } from '../../viewmodels/handlers/momgoodsallocationmomgoodsallocationmomgoodsallocationbeforeshowhandler';
import { Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelmomreservoirareamomreservoirareamomreservoirareanamebeforeshow1handler';
import { Modalcontainer6460ljrkwhmomPartListMomPartListCompNameBeforeShowHandler } from '../../viewmodels/handlers/mompartlistmompartlistcompnamebeforeshowhandler';
import { Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelbatchdelete1handler';
import { Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelbatchappendbypathbasedonhelpselections1handler';
import { Modalcontainer6460ljrkwhlookupEditLookupPickingHandler } from '../../viewmodels/handlers/lookupeditlookuppickinghandler';
import { Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections2Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelbatchappendbypathbasedonhelpselections2handler';
import { Modalcontainer6460ljrkwhrootviewmodelopenBatchEditDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopenbatcheditdialog1handler';
import { Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelmomgoodsallocationmomgoodsallocationmomgoodsallocationbeforeshow1handler';
import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Component({
    selector: 'app-dgmomljcrkmxsymcomponent',
    templateUrl: './dgmomljcrkmxsymcomponent.html',
    styleUrls: ['./dgmomljcrkmxsymcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'LJRKWH-z71z-component_ljrkwh_dgmomljcrkmxsym-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6460ljrkwhDGMOMLJCRKSYMRepository },
        Modalcontainer6460ljrkwhLangService,
        { provide: NAMESPACE, useValue: 'LJRKWH-z71z-component_ljrkwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer6460ljrkwhDgmomljcrkmxsymComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer6460ljrkwhDgmomljcrkmxsymComponentViewmodelUIState },
        LJRKWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer6460ljrkwhDgmomljcrkmxsymComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhdgmomljcrkmxsymAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhdgmomljcrkmxsymRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhmomPartListMomPartListCompNameBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelbatchDelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhlookupEditLookupPickingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelopenBatchEditDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1Handler, multi: true },
        ]
})
export class Modalcontainer6460ljrkwhDgmomljcrkmxsymComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('helpId')
    helpId: LookupGridComponent;
            
    @ViewChild('dataGrid_dgmomljcrkmxsymDataGrid')
    dataGrid_dgmomljcrkmxsymDataGrid: DatagridComponent;
    dataGrid_dgmomljcrkmxsymColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer6460ljrkwhDgmomljcrkmxsymComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6460ljrkwhLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private farrisGridUtils: CommonUtils,
        private componentManagerService: ComponentManagerService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomljcrkmxsymDataGrid);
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
        this.dataGrid_dgmomljcrkmxsymColumns =[
            [
                {
                    id: 'momPartList_MomPartList_CompName_0941fbf1_k4wz',
                    field: 'momPartList.momPartList_CompName',
                    width: 200,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momPartList_MomPartList_CompName_0941fbf1_k4wz", this.lang, "零件名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMLJCRKMXSYM.momPartList_MomPartList_CompName',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'compName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momPartList.momPartList','drawing':'momPartList.momPartList_Drawing','compName':'momPartList.momPartList_CompName','mrl':'momPartList.momPartList_Mrl','singleWeight':'momPartList.momPartList_SingleWeight','plmGuige':'momPartList.momPartList_PlmGuige','routeLine':'momPartList.momPartList_RouteLine','qty':'momNumber','ssbjGuid':'momPartList.momPartList_SsbjGuid','compCode':'momMaterialCode,momPartList.momPartList_CompCode'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":"undefined",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_6460_ljrkwh_GridField/momPartList_MomPartList_CompName_0941fbf1_k4wz/editor/LookupEdit/momPartList_MomPartList_CompName_0941fbf1_upr8/dialogTitle", this.lang, "零件名称"),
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
                    fixed: 'left',
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
                    footer: {
                
                        options: {
                    
                        calculationType: CalculationType.sum,
                        },
                    formatter: (value, rowData) => {
    return '合计:';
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
                    id: 'momPartList_MomPartList_CompCode_74e7e231_uuf9',
                    field: 'momPartList.momPartList_CompCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momPartList_MomPartList_CompCode_74e7e231_uuf9", this.lang, "零件编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_CompCode_74e7e231_em9f","title":"零件编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_Drawing_389b0f8b_uyzd',
                    field: 'momPartList.momPartList_Drawing',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momPartList_MomPartList_Drawing_389b0f8b_uyzd", this.lang, "零件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_Drawing_389b0f8b_sh6a","title":"零件图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_Mrl_d150bff6_vq8f',
                    field: 'momPartList.momPartList_Mrl',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momPartList_MomPartList_Mrl_d150bff6_vq8f", this.lang, "材料"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_Mrl_d150bff6_ecox","title":"材料","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_PlmGuige_9761f4ec_ln4j',
                    field: 'momPartList.momPartList_PlmGuige',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momPartList_MomPartList_PlmGuige_9761f4ec_ln4j", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_PlmGuige_9761f4ec_22or","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_RouteLine_ed2a4645_hy4e',
                    field: 'momPartList.momPartList_RouteLine',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momPartList_MomPartList_RouteLine_ed2a4645_hy4e", this.lang, "工艺路线"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_RouteLine_ed2a4645_8naw","title":"工艺路线","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_SingleWeight_9f1019f1_rv2j',
                    field: 'momPartList.momPartList_SingleWeight',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momPartList_MomPartList_SingleWeight_9f1019f1_rv2j", this.lang, "重量/kg"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_SingleWeight_9f1019f1_eg2k","title":"重量/kg","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momCurrentInventory_f5b0eae2_3v8g',
                    field: 'momCurrentInventory',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momCurrentInventory_f5b0eae2_3v8g", this.lang, "当前库存"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momCurrentInventory_f5b0eae2_r7zz","title":"当前库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    visible: false,
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","prefix":"","suffix":"","decimal":"."}}
                },
                {
                    id: 'momNumber_5e7b061b_buek',
                    field: 'momNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momNumber_5e7b061b_buek", this.lang, "入库数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momNumber_5e7b061b_raq8","title":"入库数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
                    footer: {
                
                        options: {
                    
                        calculationType: CalculationType.sum,
                        },
                    formatter:  (value, rowData) => {
    return value
  },
                    styler: 
(value, rowData, rowIndex) => {
    return {
        style: {
            'color': 'red',
            'font-weight': 800
        }
    };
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
                    id: 'momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_n4ci',
                    field: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_n4ci", this.lang, "入库货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMLJCRKMXSYM.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momGoodsAllocation',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momGoodsAllocation.momGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":"undefined",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_6460_ljrkwh_GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_n4ci/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_0s3l/dialogTitle", this.lang, "入库货位"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "beforeShow": this.viewModel.dgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1,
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
                    id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_rxdk',
                    field: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
                    width: 200,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_rxdk", this.lang, "入库库区"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_ewum","title":"入库库区","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momBoxNo_487447b1_yn40',
                    field: 'momBoxNo',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momBoxNo_487447b1_yn40", this.lang, "箱号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBoxNo_487447b1_9rg4","title":"箱号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momNotes_799a8c7c_57ww',
                    field: 'momNotes',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_momNotes_799a8c7c_57ww", this.lang, "备注"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTAREA,
                        options: {"id":"momNotes_799a8c7c_dd4d","title":"备注","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTAREA","editType":"default","enableWordCount":false,"countType":"surplus","onlyShowInDialog":false}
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
        this.viewModel.dataGrid_dgmomljcrkmxsymColumns= this.dataGrid_dgmomljcrkmxsymColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomljcrkmxsymColumns";
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('helpId', this.helpId);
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
    momGoodsAllocationMomGoodsAllocationMomGoodsAllocationEcef61860s3lLookupPicking = (data) => {
        return this.viewModel.dgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1.call(this, data);
    }; 
    helpIdLookupPicking = (data) => {
        return this.viewModel.lookupEditLookupPicking.call(this, data);
    }; 
    helpIdLookupPicked = (data) => {
        return this.viewModel.dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    LookupEdithelpIdDialogTitle = this.langService.transform("modalcontainer_6460_ljrkwh_LookupEdit/helpId/dialogTitle", this.lang, "");
    helpId_PlaceHolder = this.langService.transform("modalcontainer_6460_ljrkwh_LookupEdit/helpId/placeHolder", this.lang, "");
    helpIdQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    dataGrid_dgmomljcrkmxsymFooterStyle= () => {
    return {
        style: {
            color: '#5A8129',
            background: '#CCE7A4'
        }
    };
}
    dataGrid_dgmomljcrkmxsymlineNumberTitle = this.langService.transform("modalcontainer_6460_ljrkwh_DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle", this.lang, "");
}