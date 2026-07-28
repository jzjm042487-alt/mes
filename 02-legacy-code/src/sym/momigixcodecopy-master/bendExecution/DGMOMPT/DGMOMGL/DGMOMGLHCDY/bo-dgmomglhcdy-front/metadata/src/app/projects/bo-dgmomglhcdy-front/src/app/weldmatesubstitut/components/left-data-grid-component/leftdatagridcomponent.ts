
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
import { DGMOMGLHCDYRepository } from '../../models/dgmomglhcdyrepository';
import { LangService } from '../../lang/lang-pipe';

import { LeftDataGridComponentViewmodelForm } from '../../viewmodels/form/leftdatagridcomponentviewmodelform';
import { LeftDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/leftdatagridcomponentviewmodeluistate';
import { LoadNavList1Handler } from '../../viewmodels/handlers/loadnavlist1handler';
import { LoadSubList1Handler } from '../../viewmodels/handlers/loadsublist1handler';
import { ChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { leftdatagridcomponentviewmodelFilter1Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelfilter1handler';
import { leftdatagridcomponentviewmodelFilter2Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelfilter2handler';

@Component({
    selector: 'app-leftdatagridcomponent',
    templateUrl: './leftdatagridcomponent.html',
    styleUrls: ['./leftdatagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'left-data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHCDYRepository },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodelFilter2Handler, multi: true },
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
                    id: 'momUseCode_013e4fdd_4opv',
                    field: 'momUseCode',
                    width: 120,
                    title: this.langService.transform("momUseCode_013e4fdd_4opv", this.lang, "代用编码"),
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
                    id: 'momSubstituteType_0243ecf6_im7s',
                    field: 'momSubstituteType',
                    width: 120,
                    title: this.langService.transform("momSubstituteType_0243ecf6_im7s", this.lang, "代用类型"),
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
                                    "name": this.langService.transform("GridField/momSubstituteType_0243ecf6_im7s/enumData/0", this.lang, "指定代用")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momSubstituteType_0243ecf6_im7s/enumData/1", this.lang, "普通代用")
                                },
                                {
                                    "value": "2",
                                    "name": this.langService.transform("GridField/momSubstituteType_0243ecf6_im7s/enumData/2", this.lang, "组合代用")
                                }]
                        }
                    }
                },
                {
                    id: 'momTime_07d8b207_2izu',
                    field: 'momTime',
                    width: 120,
                    title: this.langService.transform("momTime_07d8b207_2izu", this.lang, "新增时间"),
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
                    id: 'momPartPlanld_MomPartPlanld_momJobNumber_18f11fd9_8azv',
                    field: 'momPartPlanld.momPartPlanld_momJobNumber',
                    width: 120,
                    title: this.langService.transform("momPartPlanld_MomPartPlanld_momJobNumber_18f11fd9_8azv", this.lang, "工号"),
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
                    id: 'momPartPlanld_MomPartPlanld_momPartsDrawingName_8a2fce8f_znca',
                    field: 'momPartPlanld.momPartPlanld_momPartsDrawingName',
                    width: 120,
                    title: this.langService.transform("momPartPlanld_MomPartPlanld_momPartsDrawingName_8a2fce8f_znca", this.lang, "部件名称"),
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
                    id: 'momPartPlanld_MomPartPlanld_momPartsDrawingNumber_6e7d14b2_frec',
                    field: 'momPartPlanld.momPartPlanld_momPartsDrawingNumber',
                    width: 120,
                    title: this.langService.transform("momPartPlanld_MomPartPlanld_momPartsDrawingNumber_6e7d14b2_frec", this.lang, "部件图号"),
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
                    id: 'momNotes_2d5dc748_62qu',
                    field: 'momNotes',
                    width: 120,
                    title: this.langService.transform("momNotes_2d5dc748_62qu", this.lang, "备注"),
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
    filterListlistfilterv86p=[
        {
            "id": "013e4fdd-6554-40e2-9efa-60904aaffad3",
            "labelCode": "MomUseCode",
            "code": "MomUseCode",
            "name": this.langService.transform("ListFilter/list-filter-v86p/013e4fdd-6554-40e2-9efa-60904aaffad3", this.lang, "代用编码"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-v86p/013e4fdd-6554-40e2-9efa-60904aaffad3/placeHolder", this.lang, ""),
            "control": {"id":"013e4fdd-6554-40e2-9efa-60904aaffad3","controltype":"text","isExtend":false,"required":false,"showLabel":true,"modalConfig":{"modalCmp":null,"mapFields":"","showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "e08c54c8-4058-4638-9ced-184b034c8c8d",
            "labelCode": "MomConcat",
            "code": "MomConcat",
            "name": this.langService.transform("ListFilter/list-filter-v86p/e08c54c8-4058-4638-9ced-184b034c8c8d", this.lang, "物料筛选"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-v86p/e08c54c8-4058-4638-9ced-184b034c8c8d/placeHolder", this.lang, ""),
            "control": {"id":"e08c54c8-4058-4638-9ced-184b034c8c8d","controltype":"text","isExtend":false,"required":false,"showLabel":true,"modalConfig":{"modalCmp":null,"mapFields":"","showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "0243ecf6-be7e-4617-b376-c5f160b45e18",
            "labelCode": "MomSubstituteType",
            "code": "MomSubstituteType",
            "name": this.langService.transform("ListFilter/list-filter-v86p/0243ecf6-be7e-4617-b376-c5f160b45e18", this.lang, "代用类型"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-v86p/0243ecf6-be7e-4617-b376-c5f160b45e18/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "valueType": "1",
                "showLabel": true,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("ListFilter/list-filter-v86p/0243ecf6-be7e-4617-b376-c5f160b45e18/control/enumValues/0", this.lang, "指定代用")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("ListFilter/list-filter-v86p/0243ecf6-be7e-4617-b376-c5f160b45e18/control/enumValues/1", this.lang, "普通代用")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("ListFilter/list-filter-v86p/0243ecf6-be7e-4617-b376-c5f160b45e18/control/enumValues/2", this.lang, "组合代用")
                    }],
                "isExtend": false,
                "required": false
            }
        },
        {
            "id": "6e7d14b2-c085-4fd1-92d9-8fd03db1b00b",
            "labelCode": "MomPartPlanld.MomPartPlanld_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("ListFilter/list-filter-v86p/6e7d14b2-c085-4fd1-92d9-8fd03db1b00b", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-v86p/6e7d14b2-c085-4fd1-92d9-8fd03db1b00b/placeHolder", this.lang, ""),
            "control": {"id":"6e7d14b2-c085-4fd1-92d9-8fd03db1b00b","controltype":"text","isExtend":false,"required":false,"showLabel":true,"modalConfig":{"modalCmp":null,"mapFields":"","showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "18f11fd9-2119-4c79-a191-75683880a980",
            "labelCode": "MomPartPlanld.MomPartPlanld_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("ListFilter/list-filter-v86p/18f11fd9-2119-4c79-a191-75683880a980", this.lang, "工号"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-v86p/18f11fd9-2119-4c79-a191-75683880a980/placeHolder", this.lang, ""),
            "control": {"id":"18f11fd9-2119-4c79-a191-75683880a980","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        }]
    list_filter_v86p_clearSelectedText = this.langService.transform("ListFilter/list-filter-v86p/clearSelectedText", this.lang, "清空筛选");
    left_data_gridlineNumberTitle = this.langService.transform("DataGrid/left-data-grid/lineNumberTitle", this.lang, "");
}