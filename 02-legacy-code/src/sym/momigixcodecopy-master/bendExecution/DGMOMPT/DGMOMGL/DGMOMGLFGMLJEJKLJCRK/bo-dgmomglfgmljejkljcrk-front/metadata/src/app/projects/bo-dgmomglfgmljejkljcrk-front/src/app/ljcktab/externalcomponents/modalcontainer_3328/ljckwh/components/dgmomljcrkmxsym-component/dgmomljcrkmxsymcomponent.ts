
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

import { Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodel } from '../../viewmodels/dgmomljcrkmxsymcomponentviewmodel';
import { Modalcontainer3328ljckwhDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer3328ljckwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodelForm } from '../../viewmodels/form/dgmomljcrkmxsymcomponentviewmodelform';
import { Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomljcrkmxsymcomponentviewmodeluistate';
import { Modalcontainer3328ljckwhdgmomljcrkmxsymAddItem1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymadditem1handler';
import { Modalcontainer3328ljckwhdgmomljcrkmxsymRemoveItem1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymremoveitem1handler';
import { Modalcontainer3328ljckwhdgmomljcrkmxsymcomponentviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelbatchdelete1handler';
import { Modalcontainer3328ljckwhmomPartListMomPartListCompNameBeforeShowHandler } from '../../viewmodels/handlers/mompartlistmompartlistcompnamebeforeshowhandler';
import { Modalcontainer3328ljckwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShowHandler } from '../../viewmodels/handlers/momgoodsallocationmomgoodsallocationmomgoodsallocationbeforeshowhandler';
import { Modalcontainer3328ljckwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShowHandler } from '../../viewmodels/handlers/momreservoirareamomreservoirareamomreservoirareanamebeforeshowhandler';
import { Modalcontainer3328ljckwhdgmomljcrkmxsymcomponentviewmodelopenBatchEditDialog1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelopenbatcheditdialog1handler';
import { Modalcontainer3328ljckwhdgmomljcrkmxsymcomponentviewmodelOpenHiddenHelp1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelopenhiddenhelp1handler';
import { Modalcontainer3328ljckwhdgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelbatchappendbypathbasedonhelpselections1handler';
import { Modalcontainer3328ljckwhdgmomljcrkmxsymcomponentviewmodelSave1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelsave1handler';
import { Modalcontainer3328ljckwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChangedHandler } from '../../viewmodels/handlers/momreservoirareamomreservoirareamomreservoirareanamefieldvaluechangedhandler';
import { Modalcontainer3328ljckwhmomPartListMomPartListCompNameFieldValueChangedHandler } from '../../viewmodels/handlers/mompartlistmompartlistcompnamefieldvaluechangedhandler';
import { LJCKWHFrmControllerService as LJCKWHFrmControllerService1 } from '../../services/ljckwh_frm_controller';

@Component({
    selector: 'app-dgmomljcrkmxsymcomponent',
    templateUrl: './dgmomljcrkmxsymcomponent.html',
    styleUrls: ['./dgmomljcrkmxsymcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'LJCKWH-0uzv-component_ljckwh_dgmomljcrkmxsym-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3328ljckwhDGMOMLJCRKSYMRepository },
        Modalcontainer3328ljckwhLangService,
        { provide: NAMESPACE, useValue: 'LJCKWH-0uzv-component_ljckwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodelUIState },
        LJCKWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhdgmomljcrkmxsymAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhdgmomljcrkmxsymRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhdgmomljcrkmxsymcomponentviewmodelbatchDelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhmomPartListMomPartListCompNameBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhdgmomljcrkmxsymcomponentviewmodelopenBatchEditDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhdgmomljcrkmxsymcomponentviewmodelOpenHiddenHelp1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhdgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhdgmomljcrkmxsymcomponentviewmodelSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhmomPartListMomPartListCompNameFieldValueChangedHandler, multi: true },
        ]
})
export class Modalcontainer3328ljckwhDgmomljcrkmxsymComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('helpId')
    helpId: LookupGridComponent;
            
    @ViewChild('dataGrid_dgmomljcrkmxsymDataGrid')
    dataGrid_dgmomljcrkmxsymDataGrid: DatagridComponent;
    dataGrid_dgmomljcrkmxsymColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3328ljckwhLangService,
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
                    id: 'momPartList_MomPartList_CompName_486c60de_u102',
                    field: 'momPartList.momPartList_CompName',
                    width: 200,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momPartList_MomPartList_CompName_486c60de_u102", this.lang, "零件名称"),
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
                            "uri": 'DGMOMLJCRKMXSYM.momPartList_MomPartList_CompName',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momPartList.momPartList_CompName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'momPartList.momPartList':'momPartList.momPartList','momPartList.momPartList_Drawing':'momPartList.momPartList_Drawing','momPartList.momPartList_CompCode':'momPartList.momPartList_CompCode','momPartList.momPartList_CompName':'momPartList.momPartList_CompName','momPartList.momPartList_Mrl':'momPartList.momPartList_Mrl','momPartList.momPartList_SingleWeight':'momPartList.momPartList_SingleWeight','momPartList.momPartList_PlmGuige':'momPartList.momPartList_PlmGuige','momPartList.momPartList_RouteLine':'momPartList.momPartList_RouteLine','currentInventory':'momCurrentInventory','momReservoirArea.momReservoirArea':'momReservoirArea.momReservoirArea','momReservoirArea.momReservoirArea_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momGoodsAllocation.momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momBoxNo':'momBoxNo','id':'momCopyId','momPartList.momPartList_Qty':'momNumber'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_3328_ljckwh_GridField/momPartList_MomPartList_CompName_486c60de_u102/editor/LookupEdit/momPartList_MomPartList_CompName_486c60de_66m8/dialogTitle", this.lang, "零件名称"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "beforeShow": this.viewModel.momPartListMomPartListCompNameBeforeShow,
                            "enableClear": true,
                            "isRecordSize": false
        }
                    },
                    fixed: 'left',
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
                    id: 'momPartList_MomPartList_Drawing_b97882fa_id9z',
                    field: 'momPartList.momPartList_Drawing',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momPartList_MomPartList_Drawing_b97882fa_id9z", this.lang, "零件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_Drawing_b97882fa_6xou","title":"零件图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_CompCode_152aa73b_p4vq',
                    field: 'momPartList.momPartList_CompCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momPartList_MomPartList_CompCode_152aa73b_p4vq", this.lang, "零件编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_CompCode_152aa73b_mmlv","title":"零件编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_Mrl_1b1f8f26_pc29',
                    field: 'momPartList.momPartList_Mrl',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momPartList_MomPartList_Mrl_1b1f8f26_pc29", this.lang, "材料"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_Mrl_1b1f8f26_mw5a","title":"材料","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_PlmGuige_13ffe5f4_tpbu',
                    field: 'momPartList.momPartList_PlmGuige',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momPartList_MomPartList_PlmGuige_13ffe5f4_tpbu", this.lang, "PLM零件规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_PlmGuige_13ffe5f4_5juk","title":"PLM零件规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_SingleWeight_01aa6e84_jg09',
                    field: 'momPartList.momPartList_SingleWeight',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momPartList_MomPartList_SingleWeight_01aa6e84_jg09", this.lang, "重量/kg"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_SingleWeight_01aa6e84_ore9","title":"重量/kg","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_RouteLine_1ac5756d_uje3',
                    field: 'momPartList.momPartList_RouteLine',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momPartList_MomPartList_RouteLine_1ac5756d_uje3", this.lang, "工艺路线"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_RouteLine_1ac5756d_aym3","title":"工艺路线","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momCurrentInventory_88224c75_kixy',
                    field: 'momCurrentInventory',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momCurrentInventory_88224c75_kixy", this.lang, "可用库存"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momCurrentInventory_88224c75_jc8n","title":"可用库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momNumber_19616e9c_lghu',
                    field: 'momNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momNumber_19616e9c_lghu", this.lang, "出库数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momNumber_19616e9c_pr63","title":"出库数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc',
                    field: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
                    width: 200,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc", this.lang, "出库货位"),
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
                            "mapFields": {'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaName_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_3328_ljckwh_GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_pgtw/dialogTitle", this.lang, "出库货位"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "beforeShow": this.viewModel.momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow,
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
                    id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux',
                    field: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
                    width: 200,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux", this.lang, "出库库区"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMLJCRKMXSYM.momReservoirArea_MomReservoirArea_MomReservoirAreaName',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momReservoirAreaName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momReservoirArea.momReservoirArea','momReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_3328_ljckwh_GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux/editor/LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_mykg/dialogTitle", this.lang, "出库库区"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "beforeShow": this.viewModel.momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow,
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
                    id: 'momBoxNo_2e46baba_dhz0',
                    field: 'momBoxNo',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momBoxNo_2e46baba_dhz0", this.lang, "箱号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBoxNo_2e46baba_yq3q","title":"箱号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momNotes_25fca408_u1ro',
                    field: 'momNotes',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_momNotes_25fca408_u1ro", this.lang, "备注"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTAREA,
                        options: {"id":"momNotes_25fca408_vxf5","title":"备注","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTAREA","editType":"default","enableWordCount":false,"countType":"surplus","onlyShowInDialog":false}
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
    momPartListMomPartListCompName486c60de66m8LookupPicking = (data) => {
        return this.viewModel.momPartListMomPartListCompNameBeforeShow.call(this, data);
    }; 
    momGoodsAllocationMomGoodsAllocationMomGoodsAllocationD3af67afPgtwLookupPicking = (data) => {
        return this.viewModel.momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow.call(this, data);
    }; 
    momReservoirAreaMomReservoirAreaMomReservoirAreaName2287302aMykgLookupPicking = (data) => {
        return this.viewModel.momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow.call(this, data);
    }; 
    helpIdLookupPicking = (data) => {
        return this.viewModel.momPartListMomPartListCompNameBeforeShow.call(this, data);
    }; 
    helpIdLookupPicked = (data) => {
        return this.viewModel.dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    LookupEdithelpIdDialogTitle = this.langService.transform("modalcontainer_3328_ljckwh_LookupEdit/helpId/dialogTitle", this.lang, "");
    helpId_PlaceHolder = this.langService.transform("modalcontainer_3328_ljckwh_LookupEdit/helpId/placeHolder", this.lang, "");
    helpIdQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    dataGrid_dgmomljcrkmxsymlineNumberTitle = this.langService.transform("modalcontainer_3328_ljckwh_DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle", this.lang, "");
}