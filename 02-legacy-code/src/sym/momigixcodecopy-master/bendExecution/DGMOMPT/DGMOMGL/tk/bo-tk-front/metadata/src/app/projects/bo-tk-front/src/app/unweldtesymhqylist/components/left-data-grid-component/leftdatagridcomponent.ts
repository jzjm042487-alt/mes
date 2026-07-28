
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
import { UnconvenlWeldTemsRepository } from '../../models/unconvenlweldtemsrepository';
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
        { provide: Repository, useExisting: UnconvenlWeldTemsRepository },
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
                    id: 'momFormInfo_91a96864_t8dg',
                    field: 'momFormInfo',
                    width: 120,
                    title: this.langService.transform("momFormInfo_91a96864_t8dg", this.lang, "表单名称"),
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
                    id: 'momPartType_MomPartType_MomPartType_43037e75_n87p',
                    field: 'momPartType.momPartType_MomPartType',
                    width: 120,
                    title: this.langService.transform("momPartType_MomPartType_MomPartType_43037e75_n87p", this.lang, "部件类型"),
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
                    id: 'momWorkShop_MomWorkShop_MomFactoryName_ffa8e7f2_xdi2',
                    field: 'momWorkShop.momWorkShop_MomFactoryName',
                    width: 120,
                    title: this.langService.transform("momWorkShop_MomWorkShop_MomFactoryName_ffa8e7f2_xdi2", this.lang, "车间名称"),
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
                    id: 'momMakeStandard_MomMakeStandard_MomLevelName_e2f772b3_dec9',
                    field: 'momMakeStandard.momMakeStandard_MomLevelName',
                    width: 120,
                    title: this.langService.transform("momMakeStandard_MomMakeStandard_MomLevelName_e2f772b3_dec9", this.lang, "标准名称"),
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
                    id: 'momCreateEdit_CreatedBy_37b6aca6_1q2b',
                    field: 'momCreateEdit.createdBy',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_CreatedBy_37b6aca6_1q2b", this.lang, "创建人"),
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
                    id: 'momCreateEdit_CreatedOn_37b6aca6_zt7o',
                    field: 'momCreateEdit.createdOn',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_CreatedOn_37b6aca6_zt7o", this.lang, "创建时间"),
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
                    id: 'momCreateEdit_LastChangedBy_37b6aca6_7kni',
                    field: 'momCreateEdit.lastChangedBy',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_LastChangedBy_37b6aca6_7kni", this.lang, "最后修改人"),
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
                    id: 'momCreateEdit_LastChangedOn_37b6aca6_neai',
                    field: 'momCreateEdit.lastChangedOn',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_LastChangedOn_37b6aca6_neai", this.lang, "最后修改时间"),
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
    filterListlistfilterokc6=[
        {
            "id": "91a96864-a11c-4135-b648-c886b6d6264c",
            "labelCode": "MomFormInfo",
            "code": "MomFormInfo",
            "name": this.langService.transform("ListFilter/list-filter-okc6/91a96864-a11c-4135-b648-c886b6d6264c", this.lang, "表单名称"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-okc6/91a96864-a11c-4135-b648-c886b6d6264c/placeHolder", this.lang, ""),
            "control": {"id":"91a96864-a11c-4135-b648-c886b6d6264c","controltype":"text","isExtend":false,"required":false,"showLabel":true,"modalConfig":{"modalCmp":null,"mapFields":"","showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "43037e75-cc63-41db-8953-403168558c72",
            "labelCode": "MomPartType.MomPartType_MomPartType",
            "code": "MomPartType",
            "name": this.langService.transform("ListFilter/list-filter-okc6/43037e75-cc63-41db-8953-403168558c72", this.lang, "部件类型"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-okc6/43037e75-cc63-41db-8953-403168558c72/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "uri": "UnconvenlWeldTems.momPartType_MomPartType_MomPartType",
                "textField": "momPartType",
                "valueField": "momPartType",
                "idField": "id",
                "helpId": "31e81865-a5c0-4967-bf06-aa7c2e1a2ec3",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "showLabel": true,
                "editable": false,
                "multiSelect":false,
                "singleSelect": true,
                "enableCascade":false,
                "expandLevel":-1,
                "isExtend": false,
                "required": false
            }
        },
        {
            "id": "ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f",
            "labelCode": "MomWorkShop.MomWorkShop_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("ListFilter/list-filter-okc6/ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f", this.lang, "车间名称"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-okc6/ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "uri": "UnconvenlWeldTems.momWorkShop_MomWorkShop_MomFactoryName",
                "textField": "momFactoryName",
                "valueField": "momFactoryName",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "showLabel": true,
                "editable": false,
                "multiSelect":false,
                "singleSelect": true,
                "enableCascade":false,
                "expandLevel":-1,
                "isExtend": false,
                "required": false
            }
        },
        {
            "id": "e2f772b3-5102-48ba-8ed0-35cc65fc05a3",
            "labelCode": "MomMakeStandard.MomMakeStandard_MomLevelName",
            "code": "MomLevelName",
            "name": this.langService.transform("ListFilter/list-filter-okc6/e2f772b3-5102-48ba-8ed0-35cc65fc05a3", this.lang, "制造标准"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-okc6/e2f772b3-5102-48ba-8ed0-35cc65fc05a3/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "uri": "UnconvenlWeldTems.momMakeStandard_MomMakeStandard_MomLevelName",
                "textField": "momLevelName",
                "valueField": "momLevelName",
                "idField": "id",
                "helpId": "9691d9c9-8e2e-44fa-b321-ff5f2cb25cc5",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "showLabel": true,
                "editable": false,
                "multiSelect":false,
                "singleSelect": true,
                "enableCascade":false,
                "expandLevel":-1,
                "isExtend": false,
                "required": false
            }
        }]
    list_filter_okc6_clearSelectedText = this.langService.transform("ListFilter/list-filter-okc6/clearSelectedText", this.lang, "清空筛选");

    @NgSubscription({
        name: 'saveclick',
        token: 'UnWeldTesymhqyList-UnWeldTesymhqyCard-93428004',
    })
    public saveclick(currentComponent: LeftDataGridComponent, eventArgs: any) {
        currentComponent.viewModel.LoadNavList1.call(this, eventArgs);
    }
    left_data_gridlineNumberTitle = this.langService.transform("DataGrid/left-data-grid/lineNumberTitle", this.lang, "");
}