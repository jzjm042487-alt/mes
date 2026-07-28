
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

import { DgmomglsympcjcsjwhmxComponentViewmodel } from '../../viewmodels/dgmomglsympcjcsjwhmxcomponentviewmodel';
import { DGMOMGLSYMPCJCSJWHRepository } from '../../models/dgmomglsympcjcsjwhrepository';
import { LangService } from '../../lang/lang-pipe';

import { DgmomglsympcjcsjwhmxComponentViewmodelForm } from '../../viewmodels/form/dgmomglsympcjcsjwhmxcomponentviewmodelform';
import { DgmomglsympcjcsjwhmxComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglsympcjcsjwhmxcomponentviewmodeluistate';
import { dgmomglsympcjcsjwhmxAddItem1Handler } from '../../viewmodels/handlers/dgmomglsympcjcsjwhmxadditem1handler';
import { dgmomglsympcjcsjwhmxRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglsympcjcsjwhmxremoveitem1handler';
import { momMaterialMomMaterialMomMaterialQualityLookupPickingHandler } from '../../viewmodels/handlers/mommaterialmommaterialmommaterialqualitylookuppickinghandler';
import { rootviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/rootviewmodelbatchdelete1handler';
import { PCSJWHFrmControllerService as PCSJWHFrmControllerService1 } from '../../services/pcsjwh_frm_controller';

@Component({
    selector: 'app-dgmomglsympcjcsjwhmxcomponent',
    templateUrl: './dgmomglsympcjcsjwhmxcomponent.html',
    styleUrls: ['./dgmomglsympcjcsjwhmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'dgmomglsympcjcsjwhmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMPCJCSJWHRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: DgmomglsympcjcsjwhmxComponentViewmodelForm },
        { provide: UIState, useClass: DgmomglsympcjcsjwhmxComponentViewmodelUIState },
        PCSJWHFrmControllerService1,
        { provide: ViewModel, useClass: DgmomglsympcjcsjwhmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglsympcjcsjwhmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglsympcjcsjwhmxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momMaterialMomMaterialMomMaterialQualityLookupPickingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelbatchDelete1Handler, multi: true },
        ]
})
export class DgmomglsympcjcsjwhmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglsympcjcsjwhmxDataGrid')
    dataGrid_dgmomglsympcjcsjwhmxDataGrid: DatagridComponent;
    dataGrid_dgmomglsympcjcsjwhmxColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: DgmomglsympcjcsjwhmxComponentViewmodel;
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglsympcjcsjwhmxDataGrid);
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
        this.dataGrid_dgmomglsympcjcsjwhmxColumns =[
            [
                {
                    id: 'momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug',
                    field: 'momMaterial.momMaterial_MomMaterialQuality',
                    width: 250,
                    title: this.langService.transform("momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug", this.lang, "材质"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.LOOKUP,
                        options: {
                            "type": 'EditorTypes.LOOKUP',
                            "uri": 'DGMOMGLSYMPCJCSJWHMX.momMaterial_MomMaterial_MomMaterialQuality',
                            "readonly": false,
                            "idField": 'id',
                            "singleSelect": false,
                            "textField": 'momMaterialQuality',
                            "valueField": 'id',
                            "pagination": null,
                            "pageIndex": null,
                            "displayType": 'List',
                            "mapFields": {'id':'momMaterial.momMaterial','momMaterialQuality':'momMaterialMW,momMaterial.momMaterial_MomMaterialQuality'},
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
                            "title": this.langService.transform("GridField/momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug/editor/LookupEdit/momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf/dialogTitle", this.lang, ""),
                            "nosearch": false,
                            "context": {
                                "enableExtendLoadMethod": true
                            },
                            "dictPicking": this.momMaterialMomMaterialMomMaterialQuality36dac535B7sfLookupPicking,
                            "isRecordSize": false,
                            "pageSize": 20,
                            "pageList": [10,20,30,50],
                            "viewType": 'text'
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
                    id: 'momDiameterUpper_cdea0551_gebr',
                    field: 'momDiameterUpper',
                    width: 120,
                    title: this.langService.transform("momDiameterUpper_cdea0551_gebr", this.lang, "外径上限"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momDiameterUpper_cdea0551_a04s","title":"外径上限","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momDiameterLower_80f9f3ed_rq3s',
                    field: 'momDiameterLower',
                    width: 120,
                    title: this.langService.transform("momDiameterLower_80f9f3ed_rq3s", this.lang, "外径下限"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momDiameterLower_80f9f3ed_3aaf","title":"外径下限","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momWallThicknessUpper_56c9a55e_2hrc',
                    field: 'momWallThicknessUpper',
                    width: 120,
                    title: this.langService.transform("momWallThicknessUpper_56c9a55e_2hrc", this.lang, "壁厚上限"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momWallThicknessUpper_56c9a55e_gszl","title":"壁厚上限","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momWallThicknessLower_ea4f5298_boyd',
                    field: 'momWallThicknessLower',
                    width: 120,
                    title: this.langService.transform("momWallThicknessLower_ea4f5298_boyd", this.lang, "壁厚下限"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momWallThicknessLower_ea4f5298_w3p9","title":"壁厚下限","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momCorrectionFactor_cb3cd05f_v1oa',
                    field: 'momCorrectionFactor',
                    width: 120,
                    title: this.langService.transform("momCorrectionFactor_cb3cd05f_v1oa", this.lang, "修正系数"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momCorrectionFactor_cb3cd05f_vhe3","title":"修正系数","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                }
            ]
        ]; 
        this.viewModel.dataGrid_dgmomglsympcjcsjwhmxColumns= this.dataGrid_dgmomglsympcjcsjwhmxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglsympcjcsjwhmxColumns";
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
    momMaterialMomMaterialMomMaterialQuality36dac535B7sfLookupPicking = (data) => {
        return this.viewModel.momMaterialMomMaterialMomMaterialQualityLookupPicking.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    dataGrid_dgmomglsympcjcsjwhmxlineNumberTitle = this.langService.transform("DataGrid/dataGrid_dgmomglsympcjcsjwhmx/lineNumberTitle", this.lang, "");
}