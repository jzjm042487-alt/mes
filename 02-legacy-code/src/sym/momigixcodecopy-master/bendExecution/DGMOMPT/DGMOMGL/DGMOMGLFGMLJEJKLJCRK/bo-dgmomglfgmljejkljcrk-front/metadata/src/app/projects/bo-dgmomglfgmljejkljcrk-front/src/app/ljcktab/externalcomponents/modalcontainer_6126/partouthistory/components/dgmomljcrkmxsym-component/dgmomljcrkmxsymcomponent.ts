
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

import { Modalcontainer6126partouthistoryDgmomljcrkmxsymComponentViewmodel } from '../../viewmodels/dgmomljcrkmxsymcomponentviewmodel';
import { Modalcontainer6126partouthistoryDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer6126partouthistoryLangService } from '../../lang/lang-pipe';

import { Modalcontainer6126partouthistoryDgmomljcrkmxsymComponentViewmodelForm } from '../../viewmodels/form/dgmomljcrkmxsymcomponentviewmodelform';
import { Modalcontainer6126partouthistoryDgmomljcrkmxsymComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomljcrkmxsymcomponentviewmodeluistate';
import { Modalcontainer6126partouthistorydgmomljcrkmxsymAddItem1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymadditem1handler';
import { Modalcontainer6126partouthistorydgmomljcrkmxsymRemoveItem1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymremoveitem1handler';
import { Modalcontainer6126partouthistorydgmomljcrkmxsymcomponentviewmodelLoad1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymcomponentviewmodelload1handler';

@Component({
    selector: 'app-dgmomljcrkmxsymcomponent',
    templateUrl: './dgmomljcrkmxsymcomponent.html',
    styleUrls: ['./dgmomljcrkmxsymcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PartOuthistory-3q3b-component_partouthistory_dgmomljcrkmxsym-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6126partouthistoryDGMOMLJCRKSYMRepository },
        Modalcontainer6126partouthistoryLangService,
        { provide: NAMESPACE, useValue: 'PartOuthistory-3q3b-component_partouthistory' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer6126partouthistoryDgmomljcrkmxsymComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer6126partouthistoryDgmomljcrkmxsymComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer6126partouthistoryDgmomljcrkmxsymComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6126partouthistorydgmomljcrkmxsymAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6126partouthistorydgmomljcrkmxsymRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6126partouthistorydgmomljcrkmxsymcomponentviewmodelLoad1Handler, multi: true },
        ]
})
export class Modalcontainer6126partouthistoryDgmomljcrkmxsymComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomljcrkmxsymDataGrid')
    dataGrid_dgmomljcrkmxsymDataGrid: DatagridComponent;
    dataGrid_dgmomljcrkmxsymColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer6126partouthistoryDgmomljcrkmxsymComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6126partouthistoryLangService,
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
                    id: 'momPartList_MomPartList_Drawing_7acb2b84_3mcn',
                    field: 'momPartList.momPartList_Drawing',
                    width: 200,
                    title: this.langService.transform("modalcontainer_6126_partouthistory_momPartList_MomPartList_Drawing_7acb2b84_3mcn", this.lang, "零件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_Drawing_7acb2b84_1cc5","title":"零件图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_CompName_26c6cef0_ktty',
                    field: 'momPartList.momPartList_CompName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6126_partouthistory_momPartList_MomPartList_CompName_26c6cef0_ktty", this.lang, "零件名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_CompName_26c6cef0_x05d","title":"零件名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_Mrl_e695d1e5_b0po',
                    field: 'momPartList.momPartList_Mrl',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6126_partouthistory_momPartList_MomPartList_Mrl_e695d1e5_b0po", this.lang, "材料"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_Mrl_e695d1e5_hqba","title":"材料","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momCurrentInventory_5856ce0f_gwqc',
                    field: 'momCurrentInventory',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6126_partouthistory_momCurrentInventory_5856ce0f_gwqc", this.lang, "当前库存"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momCurrentInventory_5856ce0f_apgi","title":"当前库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":0,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_94f6476e_bz0c',
                    field: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6126_partouthistory_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_94f6476e_bz0c", this.lang, "货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_94f6476e_evhq","title":"货位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_e3facedf_ru8p',
                    field: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6126_partouthistory_momReservoirArea_MomReservoirArea_MomReservoirAreaName_e3facedf_ru8p", this.lang, "库区名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momReservoirArea_MomReservoirArea_MomReservoirAreaName_e3facedf_e0y7","title":"库区名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momNumber_bba3f548_37m7',
                    field: 'momNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6126_partouthistory_momNumber_bba3f548_37m7", this.lang, "出库数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momNumber_bba3f548_y8fd","title":"出库数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":0,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momBoxNo_5b02fc5c_1sy5',
                    field: 'momBoxNo',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6126_partouthistory_momBoxNo_5b02fc5c_1sy5", this.lang, "箱号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBoxNo_5b02fc5c_ivc7","title":"箱号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momNotes_a9df10f5_a5js',
                    field: 'momNotes',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6126_partouthistory_momNotes_a9df10f5_a5js", this.lang, "备注"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTAREA,
                        options: {"id":"momNotes_a9df10f5_1rvx","title":"备注","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTAREA","editType":"default","enableWordCount":false,"countType":"surplus","onlyShowInDialog":false}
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
    dataGrid_dgmomljcrkmxsymlineNumberTitle = this.langService.transform("modalcontainer_6126_partouthistory_DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle", this.lang, "");
}