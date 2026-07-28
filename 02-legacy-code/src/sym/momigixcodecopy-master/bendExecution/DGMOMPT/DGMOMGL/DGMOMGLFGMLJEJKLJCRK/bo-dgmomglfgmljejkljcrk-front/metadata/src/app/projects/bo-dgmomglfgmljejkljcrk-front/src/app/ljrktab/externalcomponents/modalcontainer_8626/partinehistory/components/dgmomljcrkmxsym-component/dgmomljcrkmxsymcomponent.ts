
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

import { Modalcontainer8626partinehistoryDgmomljcrkmxsymComponentViewmodel } from '../../viewmodels/dgmomljcrkmxsymcomponentviewmodel';
import { Modalcontainer8626partinehistoryDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer8626partinehistoryLangService } from '../../lang/lang-pipe';

import { Modalcontainer8626partinehistoryDgmomljcrkmxsymComponentViewmodelForm } from '../../viewmodels/form/dgmomljcrkmxsymcomponentviewmodelform';
import { Modalcontainer8626partinehistoryDgmomljcrkmxsymComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomljcrkmxsymcomponentviewmodeluistate';
import { Modalcontainer8626partinehistorydgmomljcrkmxsymAddItem1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymadditem1handler';
import { Modalcontainer8626partinehistorydgmomljcrkmxsymRemoveItem1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymremoveitem1handler';
import { Modalcontainer8626partinehistorydgmomljcrkmxsymcomponentviewmodelLoad1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelload1handler';
import { Modalcontainer8626partinehistorydgmomljcrkmxsymcomponentviewmodelFilter1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelfilter1handler';

@Component({
    selector: 'app-dgmomljcrkmxsymcomponent',
    templateUrl: './dgmomljcrkmxsymcomponent.html',
    styleUrls: ['./dgmomljcrkmxsymcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PartInehistory-lcgs-component_partinehistory_dgmomljcrkmxsym-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8626partinehistoryDGMOMLJCRKSYMRepository },
        Modalcontainer8626partinehistoryLangService,
        { provide: NAMESPACE, useValue: 'PartInehistory-lcgs-component_partinehistory' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer8626partinehistoryDgmomljcrkmxsymComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer8626partinehistoryDgmomljcrkmxsymComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer8626partinehistoryDgmomljcrkmxsymComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8626partinehistorydgmomljcrkmxsymAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8626partinehistorydgmomljcrkmxsymRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8626partinehistorydgmomljcrkmxsymcomponentviewmodelLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8626partinehistorydgmomljcrkmxsymcomponentviewmodelFilter1Handler, multi: true },
        ]
})
export class Modalcontainer8626partinehistoryDgmomljcrkmxsymComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomljcrkmxsymDataGrid')
    dataGrid_dgmomljcrkmxsymDataGrid: DatagridComponent;
    dataGrid_dgmomljcrkmxsymColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer8626partinehistoryDgmomljcrkmxsymComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8626partinehistoryLangService,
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
                    id: 'momPartList_MomPartList_CompName_206bc2aa_uw8h',
                    field: 'momPartList.momPartList_CompName',
                    width: 200,
                    title: this.langService.transform("modalcontainer_8626_partinehistory_momPartList_MomPartList_CompName_206bc2aa_uw8h", this.lang, "零件名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_CompName_206bc2aa_0w8z","title":"零件名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        calculationType: CalculationType.sum,
                        },
                    formatter:   (value, rowData) => {
    return '合计';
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
                    id: 'momPartList_MomPartList_Drawing_c393e8cc_dve6',
                    field: 'momPartList.momPartList_Drawing',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8626_partinehistory_momPartList_MomPartList_Drawing_c393e8cc_dve6", this.lang, "零件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_Drawing_c393e8cc_fg4d","title":"零件图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_Mrl_07ac71fd_i2i4',
                    field: 'momPartList.momPartList_Mrl',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8626_partinehistory_momPartList_MomPartList_Mrl_07ac71fd_i2i4", this.lang, "材料"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_Mrl_07ac71fd_fff5","title":"材料","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    formatter:  (value, rowData) => {
    return value;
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
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momNumber_42c93308_34qi',
                    field: 'momNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8626_partinehistory_momNumber_42c93308_34qi", this.lang, "数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momNumber_42c93308_3in0","title":"数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    formatter:  (value, rowData) => {
    return value;
  },
                    styler: (value, rowData, rowIndex) => {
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
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momPartList_MomPartList_SingleWeight_36260fb6_ml84',
                    field: 'momPartList.momPartList_SingleWeight',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8626_partinehistory_momPartList_MomPartList_SingleWeight_36260fb6_ml84", this.lang, "重量/kg"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_SingleWeight_36260fb6_0fzw","title":"重量/kg","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    formatter:   (value, rowData) => {
    return value;
  },
                    styler: (value, rowData, rowIndex) => {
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
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_w9y0',
                    field: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8626_partinehistory_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_w9y0", this.lang, "入库货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_hc0e","title":"入库货位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_89yf',
                    field: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8626_partinehistory_momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_89yf", this.lang, "入库库区"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_znrx","title":"入库库区","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momBoxNo_332e73d0_8aze',
                    field: 'momBoxNo',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8626_partinehistory_momBoxNo_332e73d0_8aze", this.lang, "箱号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBoxNo_332e73d0_r3le","title":"箱号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momNotes_15716e25_u46i',
                    field: 'momNotes',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8626_partinehistory_momNotes_15716e25_u46i", this.lang, "备注"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTAREA,
                        options: {"id":"momNotes_15716e25_hjdc","title":"备注","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTAREA","editType":"default","enableWordCount":false,"countType":"surplus","onlyShowInDialog":false}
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
                    id: 'momFlag_a66c6810_lmo8',
                    field: 'momFlag',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8626_partinehistory_momFlag_a66c6810_lmo8", this.lang, "红冲后新数据的id"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momFlag_a66c6810_c32z","title":"红冲后新数据的id","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
    dataGrid_dgmomljcrkmxsymRowStyle= (rowData) => {
    if ((rowData.momFlag=="" && rowData.momRedRush == '1') || (rowData.momFlag==null && rowData.momRedRush == '1')) {
        return {
            style: {
                color: '#d13d48',
                background: '#fff'
            }
        }
    }
    else if (rowData.momFlag && rowData.momRedRush=='1') {
        return {
            style: {
                color: '#07bad6',
                background: '#fff'
            }
        }
    } else {
        return {
            style: {
                color: '#1e1e1e',
                background: '#fff'
            }
        }
    }
}
    dataGrid_dgmomljcrkmxsymFooterStyle= () => {
    return {
        style: {
            color: '#5A8129',
            background: '#CCE7A4'
        }
    };
}
    dataGrid_dgmomljcrkmxsymlineNumberTitle = this.langService.transform("modalcontainer_8626_partinehistory_DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle", this.lang, "");
}