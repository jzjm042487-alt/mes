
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

import { LeftDataGridComponentViewmodel } from '../../viewmodels/leftdatagridcomponentviewmodel';
import { DGMOMGLYKRWRepository } from '../../models/dgmomglykrwrepository';
import { LangService } from '../../lang/lang-pipe';

import { LeftDataGridComponentViewmodelForm } from '../../viewmodels/form/leftdatagridcomponentviewmodelform';
import { LeftDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/leftdatagridcomponentviewmodeluistate';
import { LoadNavList1Handler } from '../../viewmodels/handlers/loadnavlist1handler';
import { LoadSubList1Handler } from '../../viewmodels/handlers/loadsublist1handler';
import { ChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { leftdatagridcomponentviewmodelFilter1Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelfilter1handler';

@Component({
    selector: 'app-leftdatagridcomponent',
    templateUrl: './leftdatagridcomponent.html',
    styleUrls: ['./leftdatagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'left-data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLYKRWRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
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
                    id: 'momTaskNumber_76a25e9e_9zxf',
                    field: 'momTaskNumber',
                    width: 120,
                    title: this.langService.transform("momTaskNumber_76a25e9e_9zxf", this.lang, "任务编号"),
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
                    id: 'momGenerationMethod_83eefe74_0vcb',
                    field: 'momGenerationMethod',
                    width: 120,
                    title: this.langService.transform("momGenerationMethod_83eefe74_0vcb", this.lang, "生成方式"),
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
                                    "name": this.langService.transform("GridField/momGenerationMethod_83eefe74_0vcb/enumData/0", this.lang, "手动生成")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momGenerationMethod_83eefe74_0vcb/enumData/1", this.lang, "自动生成")
                                }]
                        }
                    }
                },
                {
                    id: 'momEmployeeld_MomEmployeeld_Name_8dbdb7d3_vu1n',
                    field: 'momEmployeeld.momEmployeeld_Name',
                    width: 120,
                    title: this.langService.transform("momEmployeeld_MomEmployeeld_Name_8dbdb7d3_vu1n", this.lang, "操作人员"),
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
                    id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_d6dc4e65_75nl',
                    field: 'momWarehouseId.momWarehouseId_MomWarehouseName',
                    width: 120,
                    title: this.langService.transform("momWarehouseId_MomWarehouseId_MomWarehouseName_d6dc4e65_75nl", this.lang, "仓库名称"),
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
                    id: 'momClassesId_MomClassesId_MomClassesName_b5fbac44_7qvm',
                    field: 'momClassesId.momClassesId_MomClassesName',
                    width: 120,
                    title: this.langService.transform("momClassesId_MomClassesId_MomClassesName_b5fbac44_7qvm", this.lang, "班次名称"),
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
                    id: 'momTaskTime_7f58b938_v7or',
                    field: 'momTaskTime',
                    width: 120,
                    title: this.langService.transform("momTaskTime_7f58b938_v7or", this.lang, "任务时间"),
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
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd"}}
                },
                {
                    id: 'momExecutionStatus_20a35133_p7ej',
                    field: 'momExecutionStatus',
                    width: 120,
                    title: this.langService.transform("momExecutionStatus_20a35133_p7ej", this.lang, "执行状态"),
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
                                    "name": this.langService.transform("GridField/momExecutionStatus_20a35133_p7ej/enumData/0", this.lang, "未开始")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momExecutionStatus_20a35133_p7ej/enumData/1", this.lang, "执行中")
                                },
                                {
                                    "value": "2",
                                    "name": this.langService.transform("GridField/momExecutionStatus_20a35133_p7ej/enumData/2", this.lang, "已完成")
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
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectionleftdatagridsectionMainTitle = this.langService.transform("Section/left-data-grid-section/mainTitle", this.lang, "");
    SectionleftdatagridsectionSubTitle = this.langService.transform("Section/left-data-grid-section/subTitle", this.lang, "");
    filterListlistfilterwqig=[
        {
            "id": "76a25e9e-0523-4f07-933f-beba8b1c3429",
            "labelCode": "MomTaskNumber",
            "code": "MomTaskNumber",
            "name": this.langService.transform("ListFilter/list-filter-wqig/76a25e9e-0523-4f07-933f-beba8b1c3429", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-wqig/76a25e9e-0523-4f07-933f-beba8b1c3429/placeHolder", this.lang, ""),
            "control": {"id":"76a25e9e-0523-4f07-933f-beba8b1c3429","controltype":"text","isExtend":false,"required":false,"showLabel":true,"modalConfig":{"modalCmp":null,"mapFields":"","showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "83eefe74-da99-4ab3-837b-76f6f104e006",
            "labelCode": "MomGenerationMethod",
            "code": "MomGenerationMethod",
            "name": this.langService.transform("ListFilter/list-filter-wqig/83eefe74-da99-4ab3-837b-76f6f104e006", this.lang, "生成方式"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-wqig/83eefe74-da99-4ab3-837b-76f6f104e006/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "valueType": "1",
                "showLabel": true,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("ListFilter/list-filter-wqig/83eefe74-da99-4ab3-837b-76f6f104e006/control/enumValues/0", this.lang, "手动生成")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("ListFilter/list-filter-wqig/83eefe74-da99-4ab3-837b-76f6f104e006/control/enumValues/1", this.lang, "自动生成")
                    }],
                "isExtend": false,
                "required": false
            }
        },
        {
            "id": "20a35133-52da-4f69-b170-5448a26cab9e",
            "labelCode": "MomExecutionStatus",
            "code": "MomExecutionStatus",
            "name": this.langService.transform("ListFilter/list-filter-wqig/20a35133-52da-4f69-b170-5448a26cab9e", this.lang, "执行状态"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-wqig/20a35133-52da-4f69-b170-5448a26cab9e/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "valueType": "1",
                "showLabel": true,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("ListFilter/list-filter-wqig/20a35133-52da-4f69-b170-5448a26cab9e/control/enumValues/0", this.lang, "未开始")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("ListFilter/list-filter-wqig/20a35133-52da-4f69-b170-5448a26cab9e/control/enumValues/1", this.lang, "执行中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("ListFilter/list-filter-wqig/20a35133-52da-4f69-b170-5448a26cab9e/control/enumValues/2", this.lang, "已完成")
                    }],
                "isExtend": false,
                "required": false
            }
        },
        {
            "id": "b381092a-72d9-4d53-b7a5-1dadd7880c29",
            "labelCode": "MomEmployeeld.MomEmployeeld_Name",
            "code": "Name",
            "name": this.langService.transform("ListFilter/list-filter-wqig/b381092a-72d9-4d53-b7a5-1dadd7880c29", this.lang, "申请人"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-wqig/b381092a-72d9-4d53-b7a5-1dadd7880c29/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "uri": "DGMOMGLYKRW.momEmployeeld_MomEmployeeld_Name",
                "textField": "name",
                "valueField": "id",
                "idField": "id",
                "helpId": "915a0b20-975a-4df1-8cfd-888c3dda0009",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "showLabel": true,
                "multiSelect":false,
                "singleSelect": true,
                "enableCascade":false,
                "expandLevel":-1,
                "isExtend": false,
                "required": false
            }
        },
        {
            "id": "7f58b938-fed9-4cfd-91e6-02ad25fd2dcc",
            "labelCode": "MomTaskTime",
            "code": "MomTaskTime",
            "name": this.langService.transform("ListFilter/list-filter-wqig/7f58b938-fed9-4cfd-91e6-02ad25fd2dcc", this.lang, "任务时间"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-wqig/7f58b938-fed9-4cfd-91e6-02ad25fd2dcc/placeHolder", this.lang, ""),
            "beginPlaceHolder": this.langService.transform("ListFilter/list-filter-wqig/7f58b938-fed9-4cfd-91e6-02ad25fd2dcc/beginPlaceHolder", this.lang, ""),
            "endPlaceHolder": this.langService.transform("ListFilter/list-filter-wqig/7f58b938-fed9-4cfd-91e6-02ad25fd2dcc/endPlaceHolder", this.lang, ""),
            "control": {"id":"7f58b938-fed9-4cfd-91e6-02ad25fd2dcc","controltype":"date","isExtend":false,"required":false,"showLabel":true,"format":"yyyy-MM-dd"}
        }]

    @NgSubscription({
        name: 'saveclick',
        token: 'DGMOMGLYKRW-DGMOMGLYKRWCard-6214688745',
    })
    public saveclick(currentComponent: LeftDataGridComponent, eventArgs: any) {
        currentComponent.viewModel.LoadNavList1.call(this, eventArgs);
    }
    left_data_gridlineNumberTitle = this.langService.transform("DataGrid/left-data-grid/lineNumberTitle", this.lang, "");
}