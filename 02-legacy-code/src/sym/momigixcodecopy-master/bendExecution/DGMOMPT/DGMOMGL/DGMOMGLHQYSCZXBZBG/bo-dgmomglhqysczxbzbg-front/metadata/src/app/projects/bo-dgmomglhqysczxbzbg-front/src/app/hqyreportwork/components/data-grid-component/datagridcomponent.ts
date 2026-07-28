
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

import { DataGridComponentViewmodel } from '../../viewmodels/datagridcomponentviewmodel';
import { DispatchOrderDetailRepository } from '../../models/dispatchorderdetailrepository';
import { LangService } from '../../lang/lang-pipe';

import { DataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { DataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { ChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';

@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DispatchOrderDetailRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: DataGridComponentViewmodelForm },
        { provide: UIState, useClass: DataGridComponentViewmodelUIState },
        { provide: ViewModel, useClass: DataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: ChangePage1Handler, multi: true },
        ]
})
export class DataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGridDataGrid')
    dataGridDataGrid: DatagridComponent;
    dataGridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: DataGridComponentViewmodel;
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
                    id: 'reportStatus_97f6a857_r1hb',
                    field: 'reportStatus',
                    width: 120,
                    title: this.langService.transform("reportStatus_97f6a857_r1hb", this.lang, "生产状态"),
                    dataType: 'enum',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    formatter: 
                    {
                        "type": "enum",
                        "options":
                        {
                            "valueField": "value",
                            "textField": "name",
                            "data": [
                                {
                                    "value": "WBG",
                                    "name": this.langService.transform("GridField/reportStatus_97f6a857_r1hb/enumData/WBG", this.lang, "未报工")
                                },
                                {
                                    "value": "YBG",
                                    "name": this.langService.transform("GridField/reportStatus_97f6a857_r1hb/enumData/YBG", this.lang, "已报工")
                                },
                                {
                                    "value": "YWG",
                                    "name": this.langService.transform("GridField/reportStatus_97f6a857_r1hb/enumData/YWG", this.lang, "已完工")
                                },
                                {
                                    "value": "YZT",
                                    "name": this.langService.transform("GridField/reportStatus_97f6a857_r1hb/enumData/YZT", this.lang, "已暂停")
                                }]
                        }
                    }
                },
                {
                    id: 'dispatchOrderId_dispatchOrderId_projectName_ac8cf42c_fab3',
                    field: 'dispatchOrderId.dispatchOrderId_projectName',
                    width: 120,
                    title: this.langService.transform("dispatchOrderId_dispatchOrderId_projectName_ac8cf42c_fab3", this.lang, "项目名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'dispatchOrderId_dispatchOrderId_jobNumber_b210b48a_3g3d',
                    field: 'dispatchOrderId.dispatchOrderId_jobNumber',
                    width: 120,
                    title: this.langService.transform("dispatchOrderId_dispatchOrderId_jobNumber_b210b48a_3g3d", this.lang, "工号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'dispatchOrderId_dispatchOrderId_partsDrawingNumber_e53da0be_8m9w',
                    field: 'dispatchOrderId.dispatchOrderId_partsDrawingNumber',
                    width: 120,
                    title: this.langService.transform("dispatchOrderId_dispatchOrderId_partsDrawingNumber_e53da0be_8m9w", this.lang, "部件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'dispatchOrderId_dispatchOrderId_componentDrawingNumber_14440eb6_fl3h',
                    field: 'dispatchOrderId.dispatchOrderId_componentDrawingNumber',
                    width: 120,
                    title: this.langService.transform("dispatchOrderId_dispatchOrderId_componentDrawingNumber_14440eb6_fl3h", this.lang, "零件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'dispatchOrderId_dispatchOrderId_batchNo_3e4f7b56_wi2d',
                    field: 'dispatchOrderId.dispatchOrderId_batchNo',
                    width: 120,
                    title: this.langService.transform("dispatchOrderId_dispatchOrderId_batchNo_3e4f7b56_wi2d", this.lang, "批次号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'materialSpecification_materialSpecification_MomSpecification_574f1226_8c3u',
                    field: 'materialSpecification.materialSpecification_MomSpecification',
                    width: 120,
                    title: this.langService.transform("materialSpecification_materialSpecification_MomSpecification_574f1226_8c3u", this.lang, "材质规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'dispatchOrderId_dispatchOrderId_processSerialNumber_ad5042b2_eqhd',
                    field: 'dispatchOrderId.dispatchOrderId_processSerialNumber',
                    width: 120,
                    title: this.langService.transform("dispatchOrderId_dispatchOrderId_processSerialNumber_ad5042b2_eqhd", this.lang, "工序序号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'dispatchOrderId_dispatchOrderId_processName_25ae6020_fsoa',
                    field: 'dispatchOrderId.dispatchOrderId_processName',
                    width: 120,
                    title: this.langService.transform("dispatchOrderId_dispatchOrderId_processName_25ae6020_fsoa", this.lang, "工序名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'dispatchOrderId_dispatchOrderId_processContent_d51e185c_ki88',
                    field: 'dispatchOrderId.dispatchOrderId_processContent',
                    width: 120,
                    title: this.langService.transform("dispatchOrderId_dispatchOrderId_processContent_d51e185c_ki88", this.lang, "工序内容"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'dispatchNumber_7295982e_mck6',
                    field: 'dispatchNumber',
                    width: 120,
                    title: this.langService.transform("dispatchNumber_7295982e_mck6", this.lang, "计划数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
                },
                {
                    id: 'wasteQty_4415e37b_8l9o',
                    field: 'wasteQty',
                    width: 120,
                    title: this.langService.transform("wasteQty_4415e37b_8l9o", this.lang, "报废数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
                },
                {
                    id: 'repairQuantity_ed66083e_xgii',
                    field: 'repairQuantity',
                    width: 120,
                    title: this.langService.transform("repairQuantity_ed66083e_xgii", this.lang, "返修数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
                },
                {
                    id: 'planDate_4fd0d549_u6vq',
                    field: 'planDate',
                    width: 120,
                    title: this.langService.transform("planDate_4fd0d549_u6vq", this.lang, "计划开始时间"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'planEndDate_f62853e9_mjed',
                    field: 'planEndDate',
                    width: 120,
                    title: this.langService.transform("planEndDate_f62853e9_mjed", this.lang, "计划完成时间"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'teamId_teamId_MomTeamName_6ca7ee15_npm3',
                    field: 'teamId.teamId_MomTeamName',
                    width: 120,
                    title: this.langService.transform("teamId_teamId_MomTeamName_6ca7ee15_npm3", this.lang, "班组名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'reportQty_5b3a62dd_995h',
                    field: 'reportQty',
                    width: 120,
                    title: this.langService.transform("reportQty_5b3a62dd_995h", this.lang, "报工数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipContent: (value, rowData, column) => {
    return value ;
},
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                }
            ]
        ]; 
        this.viewModel.dataGridColumns= this.dataGridColumns;
        this.viewModel.dataGridColumnsName= "dataGridColumns";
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
    SectiondatagridsectionMainTitle = this.langService.transform("Section/data-grid-section/mainTitle", this.lang, "");
    SectiondatagridsectionSubTitle = this.langService.transform("Section/data-grid-section/subTitle", this.lang, "");
    dataGridlineNumberTitle = this.langService.transform("DataGrid/dataGrid/lineNumberTitle", this.lang, "");
}