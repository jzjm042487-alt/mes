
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
import { DGMOMGLSYFCHQYRepository } from '../../models/dgmomglsyfchqyrepository';
import { LangService } from '../../lang/lang-pipe';

import { DataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { DataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { loadList1Handler } from '../../viewmodels/handlers/loadlist1handler';
import { remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { loadCard1Handler } from '../../viewmodels/handlers/loadcard1handler';
import { add1Handler } from '../../viewmodels/handlers/add1handler';
import { changePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { datagridcomponentviewmodelFilter1Handler } from '../../viewmodels/handlers/datagridcomponentviewmodelfilter1handler';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYFCHQYRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: DataGridComponentViewmodelForm },
        { provide: UIState, useClass: DataGridComponentViewmodelUIState },
        { provide: ViewModel, useClass: DataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: loadList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: loadCard1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: changePage1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: datagridcomponentviewmodelFilter1Handler, multi: true },
        ]
})
export class DataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGridDataGrid')
    dataGridDataGrid: DatagridComponent;
    dataGridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper  f-utils-fill-flex-column ';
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
                    id: 'unifiedNumber_571fec44_svq7',
                    field: 'unifiedNumber',
                    width: 120,
                    title: this.langService.transform("unifiedNumber_571fec44_svq7", this.lang, "统一编号"),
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
                    id: 'deviceName_b0fa99a3_koek',
                    field: 'deviceName',
                    width: 120,
                    title: this.langService.transform("deviceName_b0fa99a3_koek", this.lang, "设备名称"),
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
                    id: 'model_4f776af3_tejx',
                    field: 'model',
                    width: 120,
                    title: this.langService.transform("model_4f776af3_tejx", this.lang, "型号"),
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
                    id: 'measurementRange_cede082f_0281',
                    field: 'measurementRange',
                    width: 120,
                    title: this.langService.transform("measurementRange_cede082f_0281", this.lang, "测量范围"),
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
                    id: 'accuracy_477f538e_p3d6',
                    field: 'accuracy',
                    width: 120,
                    title: this.langService.transform("accuracy_477f538e_p3d6", this.lang, "准确度/分度值"),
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
                    id: 'postingDate_5722ad22_vtf9',
                    field: 'postingDate',
                    width: 120,
                    title: this.langService.transform("postingDate_5722ad22_vtf9", this.lang, "入账时间"),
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
                    id: 'lastCalibrationTime_b8de182f_9gb5',
                    field: 'lastCalibrationTime',
                    width: 120,
                    title: this.langService.transform("lastCalibrationTime_b8de182f_9gb5", this.lang, "最近检校时间"),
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
                    id: 'validUntilTime_a05380ab_vakr',
                    field: 'validUntilTime',
                    width: 120,
                    title: this.langService.transform("validUntilTime_a05380ab_vakr", this.lang, "有效期"),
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
                    id: 'slowInspectionNum_403f4fcf_8jy3',
                    field: 'slowInspectionNum',
                    width: 120,
                    title: this.langService.transform("slowInspectionNum_403f4fcf_8jy3", this.lang, "缓检申请编号"),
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
                    id: 'slowInspectionTime_c860b078_vujd',
                    field: 'slowInspectionTime',
                    width: 120,
                    title: this.langService.transform("slowInspectionTime_c860b078_vujd", this.lang, "缓检申请时间"),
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
                    id: 'enableStatus_affc57f3_d3ny',
                    field: 'enableStatus',
                    width: 120,
                    title: this.langService.transform("enableStatus_affc57f3_d3ny", this.lang, "在用状态"),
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
                                    "name": this.langService.transform("GridField/enableStatus_affc57f3_d3ny/enumData/0", this.lang, "停用")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/enableStatus_affc57f3_d3ny/enumData/1", this.lang, "在用")
                                }]
                        }
                    }
                },
                {
                    id: 'momCreateEdit_CreatedBy_1c7f2730_ht3t',
                    field: 'momCreateEdit.createdBy',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_CreatedBy_1c7f2730_ht3t", this.lang, "创建人"),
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
                    id: 'momCreateEdit_CreatedOn_1c7f2730_6y1f',
                    field: 'momCreateEdit.createdOn',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_CreatedOn_1c7f2730_6y1f", this.lang, "创建时间"),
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
                    id: 'momCreateEdit_LastChangedBy_1c7f2730_xksx',
                    field: 'momCreateEdit.lastChangedBy',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_LastChangedBy_1c7f2730_xksx", this.lang, "最后修改人"),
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
                    id: 'momCreateEdit_LastChangedOn_1c7f2730_o2lg',
                    field: 'momCreateEdit.lastChangedOn',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_LastChangedOn_1c7f2730_o2lg", this.lang, "最后修改时间"),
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
        this.viewModel.loadList1(); 
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectiondatagridsectionMainTitle = this.langService.transform("Section/data-grid-section/mainTitle", this.lang, "");
    SectiondatagridsectionSubTitle = this.langService.transform("Section/data-grid-section/subTitle", this.lang, "");
    filterListlistfilternbp3=[
        {
            "id": "571fec44-448d-4669-b93b-7715b3800df3",
            "labelCode": "UnifiedNumber",
            "code": "UnifiedNumber",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/571fec44-448d-4669-b93b-7715b3800df3", this.lang, "统一编号"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/571fec44-448d-4669-b93b-7715b3800df3/placeHolder", this.lang, ""),
            "control": {"id":"571fec44-448d-4669-b93b-7715b3800df3","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        },
        {
            "id": "affc57f3-6713-4348-8a9b-bbaf6cae91c7",
            "labelCode": "EnableStatus",
            "code": "EnableStatus",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/affc57f3-6713-4348-8a9b-bbaf6cae91c7", this.lang, "在用状态"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/affc57f3-6713-4348-8a9b-bbaf6cae91c7/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "valueType": "1",
                "showLabel": true,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("ListFilter/list-filter-nbp3/affc57f3-6713-4348-8a9b-bbaf6cae91c7/control/enumValues/0", this.lang, "停用")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("ListFilter/list-filter-nbp3/affc57f3-6713-4348-8a9b-bbaf6cae91c7/control/enumValues/1", this.lang, "在用")
                    }],
                "isExtend": false,
                "required": false
            }
        },
        {
            "id": "b0fa99a3-e2c7-4c3e-98d5-b43f6ff5a1df",
            "labelCode": "DeviceName",
            "code": "DeviceName",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/b0fa99a3-e2c7-4c3e-98d5-b43f6ff5a1df", this.lang, "设备名称"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/b0fa99a3-e2c7-4c3e-98d5-b43f6ff5a1df/placeHolder", this.lang, ""),
            "control": {"id":"b0fa99a3-e2c7-4c3e-98d5-b43f6ff5a1df","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        },
        {
            "id": "4f776af3-7250-40af-893d-3a70eb1c98cf",
            "labelCode": "Model",
            "code": "Model",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/4f776af3-7250-40af-893d-3a70eb1c98cf", this.lang, "型号"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/4f776af3-7250-40af-893d-3a70eb1c98cf/placeHolder", this.lang, ""),
            "control": {"id":"4f776af3-7250-40af-893d-3a70eb1c98cf","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        },
        {
            "id": "cede082f-efa2-438a-b477-ff614c8179c7",
            "labelCode": "MeasurementRange",
            "code": "MeasurementRange",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/cede082f-efa2-438a-b477-ff614c8179c7", this.lang, "测量范围"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/cede082f-efa2-438a-b477-ff614c8179c7/placeHolder", this.lang, ""),
            "control": {"id":"cede082f-efa2-438a-b477-ff614c8179c7","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        },
        {
            "id": "477f538e-7c46-4a4d-932c-ced000459678",
            "labelCode": "Accuracy",
            "code": "Accuracy",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/477f538e-7c46-4a4d-932c-ced000459678", this.lang, "准确度/分度值"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/477f538e-7c46-4a4d-932c-ced000459678/placeHolder", this.lang, ""),
            "control": {"id":"477f538e-7c46-4a4d-932c-ced000459678","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        },
        {
            "id": "5722ad22-3171-49b7-ade2-d1927b522e0a",
            "labelCode": "PostingDate",
            "code": "PostingDate",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/5722ad22-3171-49b7-ade2-d1927b522e0a", this.lang, "入账时间"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/5722ad22-3171-49b7-ade2-d1927b522e0a/placeHolder", this.lang, ""),
            "beginPlaceHolder": this.langService.transform("ListFilter/list-filter-nbp3/5722ad22-3171-49b7-ade2-d1927b522e0a/beginPlaceHolder", this.lang, ""),
            "endPlaceHolder": this.langService.transform("ListFilter/list-filter-nbp3/5722ad22-3171-49b7-ade2-d1927b522e0a/endPlaceHolder", this.lang, ""),
            "control": {"id":"5722ad22-3171-49b7-ade2-d1927b522e0a","controltype":"date","isExtend":false,"required":false,"showLabel":true,"format":"yyyy-MM-dd"}
        },
        {
            "id": "b8de182f-0f4e-4c5e-b78d-8ace73905de6",
            "labelCode": "LastCalibrationTime",
            "code": "LastCalibrationTime",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/b8de182f-0f4e-4c5e-b78d-8ace73905de6", this.lang, "最近检校时间"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/b8de182f-0f4e-4c5e-b78d-8ace73905de6/placeHolder", this.lang, ""),
            "beginPlaceHolder": this.langService.transform("ListFilter/list-filter-nbp3/b8de182f-0f4e-4c5e-b78d-8ace73905de6/beginPlaceHolder", this.lang, ""),
            "endPlaceHolder": this.langService.transform("ListFilter/list-filter-nbp3/b8de182f-0f4e-4c5e-b78d-8ace73905de6/endPlaceHolder", this.lang, ""),
            "control": {"id":"b8de182f-0f4e-4c5e-b78d-8ace73905de6","controltype":"date","isExtend":false,"required":false,"showLabel":true,"format":"yyyy-MM-dd"}
        },
        {
            "id": "a05380ab-2948-4d0d-92f7-ff959114cc92",
            "labelCode": "ValidUntilTime",
            "code": "ValidUntilTime",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/a05380ab-2948-4d0d-92f7-ff959114cc92", this.lang, "有效期"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/a05380ab-2948-4d0d-92f7-ff959114cc92/placeHolder", this.lang, ""),
            "beginPlaceHolder": this.langService.transform("ListFilter/list-filter-nbp3/a05380ab-2948-4d0d-92f7-ff959114cc92/beginPlaceHolder", this.lang, ""),
            "endPlaceHolder": this.langService.transform("ListFilter/list-filter-nbp3/a05380ab-2948-4d0d-92f7-ff959114cc92/endPlaceHolder", this.lang, ""),
            "control": {"id":"a05380ab-2948-4d0d-92f7-ff959114cc92","controltype":"date","isExtend":false,"required":false,"showLabel":true,"format":"yyyy-MM-dd"}
        },
        {
            "id": "403f4fcf-9241-421a-b873-6b7e81e10705",
            "labelCode": "SlowInspectionNum",
            "code": "SlowInspectionNum",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/403f4fcf-9241-421a-b873-6b7e81e10705", this.lang, "缓检申请编号"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/403f4fcf-9241-421a-b873-6b7e81e10705/placeHolder", this.lang, ""),
            "control": {"id":"403f4fcf-9241-421a-b873-6b7e81e10705","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        },
        {
            "id": "c860b078-79ab-4d8e-b5d6-b4a7921d2163",
            "labelCode": "SlowInspectionTime",
            "code": "SlowInspectionTime",
            "name": this.langService.transform("ListFilter/list-filter-nbp3/c860b078-79ab-4d8e-b5d6-b4a7921d2163", this.lang, "缓检申请时间"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-nbp3/c860b078-79ab-4d8e-b5d6-b4a7921d2163/placeHolder", this.lang, ""),
            "beginPlaceHolder": this.langService.transform("ListFilter/list-filter-nbp3/c860b078-79ab-4d8e-b5d6-b4a7921d2163/beginPlaceHolder", this.lang, ""),
            "endPlaceHolder": this.langService.transform("ListFilter/list-filter-nbp3/c860b078-79ab-4d8e-b5d6-b4a7921d2163/endPlaceHolder", this.lang, ""),
            "control": {"id":"c860b078-79ab-4d8e-b5d6-b4a7921d2163","controltype":"date","isExtend":false,"required":false,"showLabel":true,"format":"yyyy-MM-dd"}
        }]
    list_filter_nbp3_clearSelectedText = this.langService.transform("ListFilter/list-filter-nbp3/clearSelectedText", this.lang, "清空筛选");
    dataGridlineNumberTitle = this.langService.transform("DataGrid/dataGrid/lineNumberTitle", this.lang, "");
}