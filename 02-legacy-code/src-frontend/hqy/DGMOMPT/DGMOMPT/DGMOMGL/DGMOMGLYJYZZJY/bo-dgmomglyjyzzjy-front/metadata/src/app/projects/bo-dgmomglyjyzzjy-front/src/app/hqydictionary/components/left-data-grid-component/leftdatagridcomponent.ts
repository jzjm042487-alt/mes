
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

import { LeftDataGridComponentViewmodel } from '../../viewmodels/leftdatagridcomponentviewmodel';
import { DGMOMGLHQYZDGLRepository } from '../../models/dgmomglhqyzdglrepository';
import { LangService } from '../../lang/lang-pipe';

import { LeftDataGridComponentViewmodelForm } from '../../viewmodels/form/leftdatagridcomponentviewmodelform';
import { LeftDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/leftdatagridcomponentviewmodeluistate';
import { LoadNavList1Handler } from '../../viewmodels/handlers/loadnavlist1handler';
import { LoadSubList1Handler } from '../../viewmodels/handlers/loadsublist1handler';
import { ChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { leftdatagridcomponentviewmodelFilter1Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelfilter1handler';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-leftdatagridcomponent',
    templateUrl: './leftdatagridcomponent.html',
    styleUrls: ['./leftdatagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'left-data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYZDGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: LeftDataGridComponentViewmodelForm },
        { provide: UIState, useClass: LeftDataGridComponentViewmodelUIState },
        { provide: ViewModel, useClass: LeftDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadNavList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadSubList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: ChangePage1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodelFilter1Handler, multi: true },
        ]
})
export class LeftDataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('left_data_gridDataGrid')
    left_data_gridDataGrid: DatagridComponent;
    left_data_gridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: LeftDataGridComponentViewmodel;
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.left_data_gridDataGrid);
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
        this.left_data_gridColumns =[
            [
                {
                    id: 'dictionaryNumber_33cf995e_2rt4',
                    field: 'dictionaryNumber',
                    width: 120,
                    title: this.langService.transform("dictionaryNumber_33cf995e_2rt4", this.lang, "字典编号"),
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
                    id: 'dictionaryName_6183521f_1n40',
                    field: 'dictionaryName',
                    width: 120,
                    title: this.langService.transform("dictionaryName_6183521f_1n40", this.lang, "字典名称"),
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
                    id: 'dictionaryType_69b6198d_723s',
                    field: 'dictionaryType',
                    width: 120,
                    title: this.langService.transform("dictionaryType_69b6198d_723s", this.lang, "字典类型"),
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
                    id: 'dictionaryRemark_54f61362_twc5',
                    field: 'dictionaryRemark',
                    width: 120,
                    title: this.langService.transform("dictionaryRemark_54f61362_twc5", this.lang, "备注"),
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
                    id: 'momCreateEdit_CreatedBy_4f4c4b93_vk0s',
                    field: 'momCreateEdit.createdBy',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_CreatedBy_4f4c4b93_vk0s", this.lang, "创建人"),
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
                    id: 'momCreateEdit_CreatedOn_4f4c4b93_h6be',
                    field: 'momCreateEdit.createdOn',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_CreatedOn_4f4c4b93_h6be", this.lang, "创建时间"),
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
                    id: 'momCreateEdit_LastChangedBy_4f4c4b93_m9re',
                    field: 'momCreateEdit.lastChangedBy',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_LastChangedBy_4f4c4b93_m9re", this.lang, "最后修改人"),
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
                    id: 'momCreateEdit_LastChangedOn_4f4c4b93_1gc3',
                    field: 'momCreateEdit.lastChangedOn',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_LastChangedOn_4f4c4b93_1gc3", this.lang, "最后修改时间"),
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
                    id: 'dictionaryStatus_273c5639_f1hv',
                    field: 'dictionaryStatus',
                    width: 120,
                    title: this.langService.transform("dictionaryStatus_273c5639_f1hv", this.lang, "字典状态"),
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
                                    "name": this.langService.transform("GridField/dictionaryStatus_273c5639_f1hv/enumData/0", this.lang, "启用")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/dictionaryStatus_273c5639_f1hv/enumData/1", this.lang, "停用")
                                }]
                        }
                    }
                }
            ]
        ]; 
        this.viewModel.left_data_gridColumns= this.left_data_gridColumns;
        this.viewModel.dataGridColumnsName= "left_data_gridColumns";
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
        this.viewModel.LoadNavList1(); 
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionleftdatagridsectionMainTitle = this.langService.transform("Section/left-data-grid-section/mainTitle", this.lang, "");
    SectionleftdatagridsectionSubTitle = this.langService.transform("Section/left-data-grid-section/subTitle", this.lang, "");
    filterListlistfilter57h2=[
        {
            "id": "33cf995e-dae0-4e0d-93b5-7177cd8778e9",
            "labelCode": "DictionaryNumber",
            "code": "DictionaryNumber",
            "name": this.langService.transform("ListFilter/list-filter-57h2/33cf995e-dae0-4e0d-93b5-7177cd8778e9", this.lang, "字典编号"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-57h2/33cf995e-dae0-4e0d-93b5-7177cd8778e9/placeHolder", this.lang, ""),
            "control": {"id":"33cf995e-dae0-4e0d-93b5-7177cd8778e9","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        },
        {
            "id": "6183521f-e7e8-4765-abf8-8934722e0dba",
            "labelCode": "DictionaryName",
            "code": "DictionaryName",
            "name": this.langService.transform("ListFilter/list-filter-57h2/6183521f-e7e8-4765-abf8-8934722e0dba", this.lang, "字典名称"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-57h2/6183521f-e7e8-4765-abf8-8934722e0dba/placeHolder", this.lang, ""),
            "control": {"id":"6183521f-e7e8-4765-abf8-8934722e0dba","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        },
        {
            "id": "69b6198d-6f66-4eaa-82a6-71346b27be45",
            "labelCode": "DictionaryType",
            "code": "DictionaryType",
            "name": this.langService.transform("ListFilter/list-filter-57h2/69b6198d-6f66-4eaa-82a6-71346b27be45", this.lang, "字典类型"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-57h2/69b6198d-6f66-4eaa-82a6-71346b27be45/placeHolder", this.lang, ""),
            "control": {"id":"69b6198d-6f66-4eaa-82a6-71346b27be45","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        },
        {
            "id": "273c5639-c79e-49c5-80f5-6f5f43154940",
            "labelCode": "DictionaryStatus",
            "code": "DictionaryStatus",
            "name": this.langService.transform("ListFilter/list-filter-57h2/273c5639-c79e-49c5-80f5-6f5f43154940", this.lang, "字典状态"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-57h2/273c5639-c79e-49c5-80f5-6f5f43154940/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "valueType": "1",
                "showLabel": true,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("ListFilter/list-filter-57h2/273c5639-c79e-49c5-80f5-6f5f43154940/control/enumValues/0", this.lang, "启用")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("ListFilter/list-filter-57h2/273c5639-c79e-49c5-80f5-6f5f43154940/control/enumValues/1", this.lang, "停用")
                    }],
                "isExtend": false,
                "required": false
            }
        }]
    list_filter_57h2_clearSelectedText = this.langService.transform("ListFilter/list-filter-57h2/clearSelectedText", this.lang, "清空筛选");

    @NgSubscription({
        name: 'save',
        token: 'HQYDictionary-HQYDictionaryCard-4002395596',
    })
    public save(currentComponent: LeftDataGridComponent, eventArgs: any) {
        currentComponent.viewModel.LoadNavList1.call(this, eventArgs);
    }
    left_data_gridlineNumberTitle = this.langService.transform("DataGrid/left-data-grid/lineNumberTitle", this.lang, "");
}