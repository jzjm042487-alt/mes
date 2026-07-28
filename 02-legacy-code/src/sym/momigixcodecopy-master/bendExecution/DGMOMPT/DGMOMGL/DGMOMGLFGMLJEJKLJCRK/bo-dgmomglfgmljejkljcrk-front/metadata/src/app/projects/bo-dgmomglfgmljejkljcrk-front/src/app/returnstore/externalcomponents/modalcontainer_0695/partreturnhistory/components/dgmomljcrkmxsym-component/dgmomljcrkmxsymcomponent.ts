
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

import { Modalcontainer0695partreturnhistoryDgmomljcrkmxsymComponentViewmodel } from '../../viewmodels/dgmomljcrkmxsymcomponentviewmodel';
import { Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer0695partreturnhistoryLangService } from '../../lang/lang-pipe';

import { Modalcontainer0695partreturnhistoryDgmomljcrkmxsymComponentViewmodelForm } from '../../viewmodels/form/dgmomljcrkmxsymcomponentviewmodelform';
import { Modalcontainer0695partreturnhistoryDgmomljcrkmxsymComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomljcrkmxsymcomponentviewmodeluistate';
import { Modalcontainer0695partreturnhistorydgmomljcrkmxsymAddItem1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymadditem1handler';
import { Modalcontainer0695partreturnhistorydgmomljcrkmxsymRemoveItem1Handler } from '../../viewmodels/handlers/dgmomljcrkmxsymremoveitem1handler';
import { Modalcontainer0695partreturnhistoryrootviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/rootviewmodelbatchdelete1handler';

@Component({
    selector: 'app-dgmomljcrkmxsymcomponent',
    templateUrl: './dgmomljcrkmxsymcomponent.html',
    styleUrls: ['./dgmomljcrkmxsymcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PartReturnhistory-2f7h-component_partreturnhistory_dgmomljcrkmxsym-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMRepository },
        Modalcontainer0695partreturnhistoryLangService,
        { provide: NAMESPACE, useValue: 'PartReturnhistory-2f7h-component_partreturnhistory' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer0695partreturnhistoryDgmomljcrkmxsymComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer0695partreturnhistoryDgmomljcrkmxsymComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer0695partreturnhistoryDgmomljcrkmxsymComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistorydgmomljcrkmxsymAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistorydgmomljcrkmxsymRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryrootviewmodelbatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer0695partreturnhistoryDgmomljcrkmxsymComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomljcrkmxsymDataGrid')
    dataGrid_dgmomljcrkmxsymDataGrid: DatagridComponent;
    dataGrid_dgmomljcrkmxsymColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer0695partreturnhistoryDgmomljcrkmxsymComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0695partreturnhistoryLangService,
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
                    id: 'momPartList_MomPartList_CompName_149f83bf_6hev',
                    field: 'momPartList.momPartList_CompName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momPartList_MomPartList_CompName_149f83bf_6hev", this.lang, "零件名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_CompName_149f83bf_9jzy","title":"零件名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_Drawing_a24f8c1a_t1an',
                    field: 'momPartList.momPartList_Drawing',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momPartList_MomPartList_Drawing_a24f8c1a_t1an", this.lang, "零件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_Drawing_a24f8c1a_ert5","title":"零件图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_Mrl_eac10e66_r4vi',
                    field: 'momPartList.momPartList_Mrl',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momPartList_MomPartList_Mrl_eac10e66_r4vi", this.lang, "材料"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_Mrl_eac10e66_0hbr","title":"材料","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_PlmGuige_91498265_bfi9',
                    field: 'momPartList.momPartList_PlmGuige',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momPartList_MomPartList_PlmGuige_91498265_bfi9", this.lang, "PLM零件规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_PlmGuige_91498265_og3a","title":"PLM零件规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartList_MomPartList_RouteLine_c8a3ff43_hv5g',
                    field: 'momPartList.momPartList_RouteLine',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momPartList_MomPartList_RouteLine_c8a3ff43_hv5g", this.lang, "工艺路线"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartList_MomPartList_RouteLine_c8a3ff43_8b1o","title":"工艺路线","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momCurrentInventory_fec97d49_mi33',
                    field: 'momCurrentInventory',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momCurrentInventory_fec97d49_mi33", this.lang, "当前库存"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momCurrentInventory_fec97d49_b2pb","title":"当前库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_9df4707b_zy8k',
                    field: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_9df4707b_zy8k", this.lang, "货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_9df4707b_gpz6","title":"货位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_548988ba_3ath',
                    field: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momReservoirArea_MomReservoirArea_MomReservoirAreaName_548988ba_3ath", this.lang, "库区名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momReservoirArea_MomReservoirArea_MomReservoirAreaName_548988ba_bqob","title":"库区名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momNumber_7a168c79_z45s',
                    field: 'momNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momNumber_7a168c79_z45s", this.lang, "退库数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momNumber_7a168c79_rap9","title":"退库数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momBoxNo_62d7d8ea_bc2i',
                    field: 'momBoxNo',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momBoxNo_62d7d8ea_bc2i", this.lang, "箱号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBoxNo_62d7d8ea_249z","title":"箱号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momNotes_becb08f6_n6lj',
                    field: 'momNotes',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_momNotes_becb08f6_n6lj", this.lang, "备注"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTAREA,
                        options: {"id":"momNotes_becb08f6_5nno","title":"备注","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTAREA","editType":"default","enableWordCount":false,"countType":"surplus","onlyShowInDialog":false}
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
    dataGrid_dgmomljcrkmxsymlineNumberTitle = this.langService.transform("modalcontainer_0695_partreturnhistory_DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle", this.lang, "");
}