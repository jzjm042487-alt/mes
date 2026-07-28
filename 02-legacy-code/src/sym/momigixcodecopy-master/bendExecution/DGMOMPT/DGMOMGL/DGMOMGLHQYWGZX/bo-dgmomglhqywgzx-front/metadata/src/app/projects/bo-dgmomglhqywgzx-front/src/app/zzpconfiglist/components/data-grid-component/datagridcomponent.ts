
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
import { DGMOMGLSYMZZPPZRepository } from '../../models/dgmomglsymzzppzrepository';
import { LangService } from '../../lang/lang-pipe';

import { DataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { DataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { ChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { datagridcomponentviewmodelstart1Handler } from '../../viewmodels/handlers/datagridcomponentviewmodelstart1handler';
import { datagridcomponentviewmodelstop1Handler } from '../../viewmodels/handlers/datagridcomponentviewmodelstop1handler';
import { ZZPConfiglistFrmControllerService as ZZPConfiglistFrmControllerService1 } from '../../services/zzpconfiglist_frm_controller';

@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMZZPPZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: DataGridComponentViewmodelForm },
        { provide: UIState, useClass: DataGridComponentViewmodelUIState },
        ZZPConfiglistFrmControllerService1,
        { provide: ViewModel, useClass: DataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: ChangePage1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: datagridcomponentviewmodelstart1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: datagridcomponentviewmodelstop1Handler, multi: true },
        ]
})
export class DataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGridDataGrid')
    dataGridDataGrid: DatagridComponent;
    dataGridColumns =[];
    @ViewChild('dataGridmanageTemplate') dataGridmanageTemplate: TemplateRef<any>;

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
                    id: 'momEnable_3f4b499b_niw6',
                    field: 'momEnable',
                    width: 120,
                    title: this.langService.transform("momEnable_3f4b499b_niw6", this.lang, "启用状态"),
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
                                    "value": "0",
                                    "name": this.langService.transform("GridField/momEnable_3f4b499b_niw6/enumData/0", this.lang, "启用")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momEnable_3f4b499b_niw6/enumData/1", this.lang, "停用")
                                }]
                        }
                    }
                },
                {
                    id: 'momProcessType_3c773dd5_s7yb',
                    field: 'momProcessType',
                    width: 120,
                    title: this.langService.transform("momProcessType_3c773dd5_s7yb", this.lang, "工序类型"),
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
                                    "value": "0",
                                    "name": this.langService.transform("GridField/momProcessType_3c773dd5_s7yb/enumData/0", this.lang, "热处理")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momProcessType_3c773dd5_s7yb/enumData/1", this.lang, "油漆")
                                },
                                {
                                    "value": "2",
                                    "name": this.langService.transform("GridField/momProcessType_3c773dd5_s7yb/enumData/2", this.lang, "水压")
                                },
                                {
                                    "value": "3",
                                    "name": this.langService.transform("GridField/momProcessType_3c773dd5_s7yb/enumData/3", this.lang, "气割")
                                },
                                {
                                    "value": "4",
                                    "name": this.langService.transform("GridField/momProcessType_3c773dd5_s7yb/enumData/4", this.lang, "加工坡口")
                                },
                                {
                                    "value": "5",
                                    "name": this.langService.transform("GridField/momProcessType_3c773dd5_s7yb/enumData/5", this.lang, "发运")
                                },
                                {
                                    "value": "6",
                                    "name": this.langService.transform("GridField/momProcessType_3c773dd5_s7yb/enumData/6", this.lang, "包装")
                                }]
                        }
                    }
                },
                {
                    id: 'momComponentCategory_MomComponentCategory_MomComponentTypeName_71c5ba99_oe48',
                    field: 'momComponentCategory.momComponentCategory_MomComponentTypeName',
                    width: 120,
                    title: this.langService.transform("momComponentCategory_MomComponentCategory_MomComponentTypeName_71c5ba99_oe48", this.lang, "零件类型名称"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momZZPForm_ee02c1e8_tbck',
                    field: 'momZZPForm',
                    width: 120,
                    title: this.langService.transform("momZZPForm_ee02c1e8_tbck", this.lang, "在制品形式"),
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
                                    "value": "0",
                                    "name": this.langService.transform("GridField/momZZPForm_ee02c1e8_tbck/enumData/0", this.lang, "机焊后管圈")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momZZPForm_ee02c1e8_tbck/enumData/1", this.lang, "弯管后管圈")
                                },
                                {
                                    "value": "2",
                                    "name": this.langService.transform("GridField/momZZPForm_ee02c1e8_tbck/enumData/2", this.lang, "装配管屏")
                                },
                                {
                                    "value": "3",
                                    "name": this.langService.transform("GridField/momZZPForm_ee02c1e8_tbck/enumData/3", this.lang, "热处理管屏")
                                },
                                {
                                    "value": "4",
                                    "name": this.langService.transform("GridField/momZZPForm_ee02c1e8_tbck/enumData/4", this.lang, "水压管屏")
                                },
                                {
                                    "value": "5",
                                    "name": this.langService.transform("GridField/momZZPForm_ee02c1e8_tbck/enumData/5", this.lang, "油包管屏")
                                },
                                {
                                    "value": "6",
                                    "name": this.langService.transform("GridField/momZZPForm_ee02c1e8_tbck/enumData/6", this.lang, "备料管段")
                                },
                                {
                                    "value": "7",
                                    "name": this.langService.transform("GridField/momZZPForm_ee02c1e8_tbck/enumData/7", this.lang, "共用段管圈")
                                },
                                {
                                    "value": "8",
                                    "name": this.langService.transform("GridField/momZZPForm_ee02c1e8_tbck/enumData/8", this.lang, "共用弯管")
                                },
                                {
                                    "value": "9",
                                    "name": this.langService.transform("GridField/momZZPForm_ee02c1e8_tbck/enumData/9", this.lang, "包装后管屏")
                                }]
                        }
                    }
                },
                {
                    id: 'momQualityInspectionFormId_MomQualityInspectionFormId_name_e6f6d0b2_m4gm',
                    field: 'momQualityInspectionFormId.momQualityInspectionFormId_name',
                    width: 120,
                    title: this.langService.transform("momQualityInspectionFormId_MomQualityInspectionFormId_name_e6f6d0b2_m4gm", this.lang, "模板名称"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momPartCategory_MomPartCategory_MomPartType_485db6b8_vsk0',
                    field: 'momPartCategory.momPartCategory_MomPartType',
                    width: 120,
                    title: this.langService.transform("momPartCategory_MomPartCategory_MomPartType_485db6b8_vsk0", this.lang, "部件类型"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momFactoryId_MomFactoryId_MomFactoryName_ba0262ce_23yq',
                    field: 'momFactoryId.momFactoryId_MomFactoryName',
                    width: 120,
                    title: this.langService.transform("momFactoryId_MomFactoryId_MomFactoryName_ba0262ce_23yq", this.lang, "工厂名称"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momFactoryId_MomFactoryId_MomFactoryCode_76b33480_befm',
                    field: 'momFactoryId.momFactoryId_MomFactoryCode',
                    width: 120,
                    title: this.langService.transform("momFactoryId_MomFactoryId_MomFactoryCode_76b33480_befm", this.lang, "工厂编码"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momCreateEdit_CreatedBy_262ac26e_5s2r',
                    field: 'momCreateEdit.createdBy',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_CreatedBy_262ac26e_5s2r", this.lang, "创建人"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momCreateEdit_CreatedOn_262ac26e_kjmh',
                    field: 'momCreateEdit.createdOn',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_CreatedOn_262ac26e_kjmh", this.lang, "创建时间"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momCreateEdit_LastChangedBy_262ac26e_r1bd',
                    field: 'momCreateEdit.lastChangedBy',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_LastChangedBy_262ac26e_r1bd", this.lang, "最后修改人"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momCreateEdit_LastChangedOn_262ac26e_x224',
                    field: 'momCreateEdit.lastChangedOn',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_LastChangedOn_262ac26e_x224", this.lang, "最后修改时间"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momStandardProcessId_MomStandardProcessId_MomProcessName_b182c596_8pi4',
                    field: 'momStandardProcessId.momStandardProcessId_MomProcessName',
                    width: 120,
                    title: this.langService.transform("momStandardProcessId_MomStandardProcessId_MomProcessName_b182c596_8pi4", this.lang, "工序名称"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'dataGrid_caozuolie',
                    width: 200,
                    title: this.langService.transform("DataGrid/dataGrid/OperateColumn", this.lang, "操作"),
                    dataType: 'string',
                    template: this.dataGridmanageTemplate,
                    align: 'center',
                    halign: 'center',
                    isMultilingualField: false,
                    fixed: 'right',
                    visible: () => { return true;},
                    filter: false,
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