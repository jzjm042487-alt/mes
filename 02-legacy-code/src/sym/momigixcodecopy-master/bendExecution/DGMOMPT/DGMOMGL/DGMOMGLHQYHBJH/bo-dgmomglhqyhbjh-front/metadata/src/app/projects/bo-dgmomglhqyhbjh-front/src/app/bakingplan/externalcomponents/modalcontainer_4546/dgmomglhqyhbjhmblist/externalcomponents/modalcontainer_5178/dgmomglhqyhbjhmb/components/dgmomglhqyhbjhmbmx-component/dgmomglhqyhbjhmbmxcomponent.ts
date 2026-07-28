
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

import { Modalcontainer5178dgmomglhqyhbjhmbDgmomglhqyhbjhmbmxComponentViewmodel } from '../../viewmodels/dgmomglhqyhbjhmbmxcomponentviewmodel';
import { Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBRepository } from '../../models/dgmomglhqyhbjhmbrepository';
import { Modalcontainer5178dgmomglhqyhbjhmbLangService } from '../../lang/lang-pipe';

import { Modalcontainer5178dgmomglhqyhbjhmbDgmomglhqyhbjhmbmxComponentViewmodelForm } from '../../viewmodels/form/dgmomglhqyhbjhmbmxcomponentviewmodelform';
import { Modalcontainer5178dgmomglhqyhbjhmbDgmomglhqyhbjhmbmxComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglhqyhbjhmbmxcomponentviewmodeluistate';
import { Modalcontainer5178dgmomglhqyhbjhmbdgmomglhqyhbjhmbmxAddItem1Handler } from '../../viewmodels/handlers/dgmomglhqyhbjhmbmxadditem1handler';
import { Modalcontainer5178dgmomglhqyhbjhmbdgmomglhqyhbjhmbmxRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglhqyhbjhmbmxremoveitem1handler';
import { Modalcontainer5178dgmomglhqyhbjhmbrootviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/rootviewmodelbatchdelete1handler';

@Component({
    selector: 'app-dgmomglhqyhbjhmbmxcomponent',
    templateUrl: './dgmomglhqyhbjhmbmxcomponent.html',
    styleUrls: ['./dgmomglhqyhbjhmbmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYHBJHMB-zrma-component_dgmomglhqyhbjhmb_dgmomglhqyhbjhmbmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBRepository },
        Modalcontainer5178dgmomglhqyhbjhmbLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYHBJHMB-zrma-component_dgmomglhqyhbjhmb' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer5178dgmomglhqyhbjhmbDgmomglhqyhbjhmbmxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer5178dgmomglhqyhbjhmbDgmomglhqyhbjhmbmxComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer5178dgmomglhqyhbjhmbDgmomglhqyhbjhmbmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5178dgmomglhqyhbjhmbdgmomglhqyhbjhmbmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5178dgmomglhqyhbjhmbdgmomglhqyhbjhmbmxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5178dgmomglhqyhbjhmbrootviewmodelbatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer5178dgmomglhqyhbjhmbDgmomglhqyhbjhmbmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglhqyhbjhmbmxDataGrid')
    dataGrid_dgmomglhqyhbjhmbmxDataGrid: DatagridComponent;
    dataGrid_dgmomglhqyhbjhmbmxColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer5178dgmomglhqyhbjhmbDgmomglhqyhbjhmbmxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer5178dgmomglhqyhbjhmbLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglhqyhbjhmbmxDataGrid);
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
        this.dataGrid_dgmomglhqyhbjhmbmxColumns =[
            [
                {
                    id: 'momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk',
                    field: 'momMaterialId.momMaterialId_MomMaterialCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk", this.lang, "物料编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.LOOKUP,
                        options: {
                            "type": 'EditorTypes.LOOKUP',
                            "uri": 'DGMOMGLHQYHBJHMBMX.momMaterialId_MomMaterialId_MomMaterialCode',
                            "readonly": false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momMaterialCode',
                            "valueField": 'id',
                            "pagination": null,
                            "pageIndex": null,
                            "displayType": 'List',
                            "mapFields": {'id':'momMaterialId.momMaterialId','momMaterialCode':'momMaterialId.momMaterialId_MomMaterialCode','momMaterialName':'momMaterialId.momMaterialId_MomMaterialName','momMark':'momMaterialId.momMaterialId_MomMark','momSpecifications':'momMaterialId.momMaterialId_MomSpecifications'},
                            "expandLevel":-1,
                            "showNavigation": true,
                            "cascadeStatus": 'enable',
                            "multipleChoiceSeparator": ',',
                            "useNewLayout": false,
                            "enableMultiFieldSearch": false,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable": false,
                            "enableCascade": false,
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
                            "title": this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_ubpe/dialogTitle", this.lang, ""),
                            "nosearch": false,
                            "context": {
                                "enableExtendLoadMethod": true
                            },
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
                    id: 'momMaterialId_MomMaterialId_MomMaterialName_ade569fe_9qgt',
                    field: 'momMaterialId.momMaterialId_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomMaterialName_ade569fe_9qgt", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMaterialName_ade569fe_j5s7","title":"物料名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomMark_763fa0e0_rtwy',
                    field: 'momMaterialId.momMaterialId_MomMark',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomMark_763fa0e0_rtwy", this.lang, "牌号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMark_763fa0e0_f09b","title":"牌号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomSpecifications_71f393b8_nsp5',
                    field: 'momMaterialId.momMaterialId_MomSpecifications',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomSpecifications_71f393b8_nsp5", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomSpecifications_71f393b8_cs7g","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momSafetyStock_dbb9665e_mrlg',
                    field: 'momSafetyStock',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momSafetyStock_dbb9665e_mrlg", this.lang, "安全库存"),
                    dataType: 'NumericBox',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momSafetyStock_dbb9665e_n7yw","title":"安全库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":null,"step":1,"min":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                }
            ]
        ]; 
        this.viewModel.dataGrid_dgmomglhqyhbjhmbmxColumns= this.dataGrid_dgmomglhqyhbjhmbmxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglhqyhbjhmbmxColumns";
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
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    dataGrid_dgmomglhqyhbjhmbmxlineNumberTitle = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_DataGrid/dataGrid_dgmomglhqyhbjhmbmx/lineNumberTitle", this.lang, "");
}