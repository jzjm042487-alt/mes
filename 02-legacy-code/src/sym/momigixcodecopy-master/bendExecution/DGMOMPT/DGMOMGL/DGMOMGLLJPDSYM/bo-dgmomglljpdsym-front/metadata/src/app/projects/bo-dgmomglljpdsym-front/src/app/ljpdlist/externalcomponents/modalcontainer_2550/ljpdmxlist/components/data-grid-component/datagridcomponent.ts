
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

import { Modalcontainer2550ljpdmxlistDataGridComponentViewmodel } from '../../viewmodels/datagridcomponentviewmodel';
import { Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXRepository } from '../../models/dgmomglljpdsymmxrepository';
import { Modalcontainer2550ljpdmxlistLangService } from '../../lang/lang-pipe';

import { Modalcontainer2550ljpdmxlistDataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { Modalcontainer2550ljpdmxlistDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { Modalcontainer2550ljpdmxlistChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';

@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'LJPDMXList-s4s3-component_ljpdmxlist_data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXRepository },
        Modalcontainer2550ljpdmxlistLangService,
        { provide: NAMESPACE, useValue: 'LJPDMXList-s4s3-component_ljpdmxlist' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer2550ljpdmxlistDataGridComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer2550ljpdmxlistDataGridComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer2550ljpdmxlistDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlistChangePage1Handler, multi: true },
]
})
export class Modalcontainer2550ljpdmxlistDataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGridDataGrid')
    dataGridDataGrid: DatagridComponent;
    dataGridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: Modalcontainer2550ljpdmxlistDataGridComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2550ljpdmxlistLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGridDataGrid);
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
        this.dataGridColumns =[
            [
                {
                    id: 'momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_t8jj',
                    field: 'momBBId.momBBId_MomWarehouseId_MomWarehouseName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_t8jj", this.lang, "仓库名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_os55","title":"仓库名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":100}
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
                    id: 'momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_iobe',
                    field: 'momBBId.momBBId_MomReservoirArea_MomReservoirAreaName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_iobe", this.lang, "库区名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_xz3n","title":"库区名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_tdyr',
                    field: 'momBBId.momBBId_MomGoodsAllocation_MomGoodsAllocation',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_tdyr", this.lang, "货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_wl6m","title":"货位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momBBId_MomBBId_MomJobNumber_69cddfd6_yfgg',
                    field: 'momBBId.momBBId_MomJobNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomJobNumber_69cddfd6_yfgg", this.lang, "工号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBBId_MomBBId_MomJobNumber_69cddfd6_8xt2","title":"工号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":100}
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
                    id: 'momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_8v4x',
                    field: 'momBBId.momBBId_MomPartDrawingNo',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_8v4x", this.lang, "部件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_ub0s","title":"部件图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":100}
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
                    id: 'momPartId_MomPartId_Drawing_7d0fce07_kcdj',
                    field: 'momPartId.momPartId_Drawing',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_Drawing_7d0fce07_kcdj", this.lang, "图号(零件图)"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartId_MomPartId_Drawing_7d0fce07_t2qv","title":"图号(零件图)","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartId_MomPartId_CompCode_ad7a64d5_a9ry',
                    field: 'momPartId.momPartId_CompCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_CompCode_ad7a64d5_a9ry", this.lang, "零件编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartId_MomPartId_CompCode_ad7a64d5_7nqw","title":"零件编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartId_MomPartId_CompName_67253280_pbsc',
                    field: 'momPartId.momPartId_CompName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_CompName_67253280_pbsc", this.lang, "零件名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartId_MomPartId_CompName_67253280_3l2w","title":"零件名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartId_MomPartId_Mrl_f10ece2a_z5b2',
                    field: 'momPartId.momPartId_Mrl',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_Mrl_f10ece2a_z5b2", this.lang, "材料"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartId_MomPartId_Mrl_f10ece2a_wuqc","title":"材料","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPartId_MomPartId_SingleWeight_cf6f08c1_pwxh',
                    field: 'momPartId.momPartId_SingleWeight',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_SingleWeight_cf6f08c1_pwxh", this.lang, "单重"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momPartId_MomPartId_SingleWeight_cf6f08c1_id6f","title":"单重","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momBBId_MomBBId_CurrentInventory_be890352_jknr',
                    field: 'momBBId.momBBId_CurrentInventory',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_CurrentInventory_be890352_jknr", this.lang, "当前库存"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momBBId_MomBBId_CurrentInventory_be890352_1vz8","title":"当前库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momNumber_03909eda_kb6i',
                    field: 'momNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momNumber_03909eda_kb6i", this.lang, "盘点数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momNumber_03909eda_qc68","title":"盘点数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momYKNumber_ce617d08_y5ta',
                    field: 'momYKNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momYKNumber_ce617d08_y5ta", this.lang, "盈亏数"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momYKNumber_ce617d08_7jhw","title":"盈亏数","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momEmployee_MomEmployee_Name_5961c0d0_orcj',
                    field: 'momEmployee.momEmployee_Name',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momEmployee_MomEmployee_Name_5961c0d0_orcj", this.lang, "操作人"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momEmployee_MomEmployee_Name_5961c0d0_u1gz","title":"操作人","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momBBId_MomBBId_MomBoxNo_4de2f26b_6kk2',
                    field: 'momBBId.momBBId_MomBoxNo',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomBoxNo_4de2f26b_6kk2", this.lang, "箱号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBBId_MomBBId_MomBoxNo_4de2f26b_mss0","title":"箱号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
        this.viewModel.dataGridColumns= this.dataGridColumns;
        this.viewModel.dataGridColumnsName= "dataGridColumns";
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
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectiondatagridsectionMainTitle = this.langService.transform("modalcontainer_2550_ljpdmxlist_Section/data-grid-section/mainTitle", this.lang, "");
    SectiondatagridsectionSubTitle = this.langService.transform("modalcontainer_2550_ljpdmxlist_Section/data-grid-section/subTitle", this.lang, "");
    dataGridlineNumberTitle = this.langService.transform("modalcontainer_2550_ljpdmxlist_DataGrid/dataGrid/lineNumberTitle", this.lang, "");
}