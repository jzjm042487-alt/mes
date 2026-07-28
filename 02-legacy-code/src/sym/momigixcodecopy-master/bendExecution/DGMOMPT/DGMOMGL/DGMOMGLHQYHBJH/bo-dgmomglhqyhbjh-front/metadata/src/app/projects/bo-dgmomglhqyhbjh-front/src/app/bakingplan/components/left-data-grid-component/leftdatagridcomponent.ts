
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
import { DGMOMGLHQYHBJHRepository } from '../../models/dgmomglhqyhbjhrepository';
import { LangService } from '../../lang/lang-pipe';

import { LeftDataGridComponentViewmodelForm } from '../../viewmodels/form/leftdatagridcomponentviewmodelform';
import { LeftDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/leftdatagridcomponentviewmodeluistate';
import { LoadNavList1Handler } from '../../viewmodels/handlers/loadnavlist1handler';
import { LoadSubList1Handler } from '../../viewmodels/handlers/loadsublist1handler';
import { ChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { leftdatagridcomponentviewmodelFilter1Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelfilter1handler';
import { leftdatagridcomponentviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelremoverows1handler';
import { leftdatagridcomponentviewmodeltoolBarItemClick41Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodeltoolbaritemclick41handler';
import { BakingPlanFrmControllerService as BakingPlanFrmControllerService1 } from '../../services/bakingplan_frm_controller';

@Component({
    selector: 'app-leftdatagridcomponent',
    templateUrl: './leftdatagridcomponent.html',
    styleUrls: ['./leftdatagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'left-data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYHBJHRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: LeftDataGridComponentViewmodelForm },
        { provide: UIState, useClass: LeftDataGridComponentViewmodelUIState },
        BakingPlanFrmControllerService1,
        { provide: ViewModel, useClass: LeftDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadNavList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadSubList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: ChangePage1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodeltoolBarItemClick41Handler, multi: true },
        ]
})
export class LeftDataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('left_data_gridDataGrid')
    left_data_gridDataGrid: DatagridComponent;
    left_data_gridColumns =[];
    @ViewChild('left_data_gridmanageTemplate') left_data_gridmanageTemplate: TemplateRef<any>;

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
                    id: 'momCode_52ea2250_y9kc',
                    field: 'momCode',
                    width: 120,
                    title: this.langService.transform("momCode_52ea2250_y9kc", this.lang, "单据编号"),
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
                    id: 'momTime_45626960_ehnh',
                    field: 'momTime',
                    width: 120,
                    title: this.langService.transform("momTime_45626960_ehnh", this.lang, "单据时间"),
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
                    id: 'momWareHouse_MomWareHouse_MomWarehouseName_950f2cb9_n1c5',
                    field: 'momWareHouse.momWareHouse_MomWarehouseName',
                    width: 120,
                    title: this.langService.transform("momWareHouse_MomWareHouse_MomWarehouseName_950f2cb9_n1c5", this.lang, "仓库名称"),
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
                    id: 'momEmployeeID_MomEmployeeID_Name_c60ba68e_7xsv',
                    field: 'momEmployeeID.momEmployeeID_Name',
                    width: 120,
                    title: this.langService.transform("momEmployeeID_MomEmployeeID_Name_c60ba68e_7xsv", this.lang, "提报人"),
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
                    id: 'momTeamGroup_MomTeamGroup_MomTeamName_4a801bdb_ee94',
                    field: 'momTeamGroup.momTeamGroup_MomTeamName',
                    width: 120,
                    title: this.langService.transform("momTeamGroup_MomTeamGroup_MomTeamName_4a801bdb_ee94", this.lang, "提报班组"),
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
                    id: 'momClassesId_MomClassesId_MomClassesName_21eafb31_8zmm',
                    field: 'momClassesId.momClassesId_MomClassesName',
                    width: 120,
                    title: this.langService.transform("momClassesId_MomClassesId_MomClassesName_21eafb31_8zmm", this.lang, "班次名称"),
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
                    id: 'momCreateEdit_CreatedOn_04c68964_7hji',
                    field: 'momCreateEdit.createdOn',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_CreatedOn_04c68964_7hji", this.lang, "制单时间"),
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
                    id: 'momNotes_16a4c189_lww7',
                    field: 'momNotes',
                    width: 120,
                    title: this.langService.transform("momNotes_16a4c189_lww7", this.lang, "单据备注"),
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
                    id: 'left-data-grid_caozuolie',
                    width: 120,
                    title: this.langService.transform("DataGrid/left-data-grid/OperateColumn", this.lang, "操作"),
                    dataType: 'string',
                    template: this.left_data_gridmanageTemplate,
                    align: 'center',
                    halign: 'center',
                    isMultilingualField: false,
                    fixed: 'right',
                    visible: () => { return true;},
                    filter: false,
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
    filterListlistfilterxszx=[
        {
            "id": "52ea2250-d4d2-4d77-a2ea-d00384b329f1",
            "labelCode": "MomCode",
            "code": "MomCode",
            "name": this.langService.transform("ListFilter/list-filter-xszx/52ea2250-d4d2-4d77-a2ea-d00384b329f1", this.lang, "单据编号"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-xszx/52ea2250-d4d2-4d77-a2ea-d00384b329f1/placeHolder", this.lang, ""),
            "control": {"id":"52ea2250-d4d2-4d77-a2ea-d00384b329f1","controltype":"text","isExtend":false,"required":false,"showLabel":true,"modalConfig":{"modalCmp":null,"mapFields":"","showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "dab117bd-49ed-43d4-8667-8d459dec4de8",
            "labelCode": "MomEmployeeID.MomEmployeeID_ID",
            "code": "ID",
            "name": this.langService.transform("ListFilter/list-filter-xszx/dab117bd-49ed-43d4-8667-8d459dec4de8", this.lang, "提报人"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-xszx/dab117bd-49ed-43d4-8667-8d459dec4de8/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "uri": "DGMOMGLHQYHBJH.momEmployeeID_MomEmployeeID_ID",
                "textField": "name",
                "valueField": "id",
                "idField": "id",
                "helpId": "915a0b20-975a-4df1-8cfd-888c3dda0009",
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
            "id": "608f2230-85e3-4424-a848-22ddfe89520d",
            "labelCode": "MomWareHouse.MomWareHouse_ID",
            "code": "ID",
            "name": this.langService.transform("ListFilter/list-filter-xszx/608f2230-85e3-4424-a848-22ddfe89520d", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-xszx/608f2230-85e3-4424-a848-22ddfe89520d/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "uri": "DGMOMGLHQYHBJH.momWareHouse_MomWareHouse_ID",
                "textField": "momWarehouseName",
                "valueField": "id",
                "idField": "id",
                "helpId": "4a786305-4f06-4aa5-a02a-ec5306445d33",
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
            "id": "04c68964-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("ListFilter/list-filter-xszx/04c68964-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-xszx/04c68964-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"04c68964-1961-459e-8e08-c613ea144d1c","controltype":"date","isExtend":false,"required":false,"showLabel":true,"format":"yyyy-MM-dd"}
        }]
    list_filter_xszx_clearSelectedText = this.langService.transform("ListFilter/list-filter-xszx/clearSelectedText", this.lang, "清空筛选");

    @NgSubscription({
        name: 'SaveClick',
        token: 'bakingPlan-bakingPlanWH-74066130',
    })
    public SaveClick(currentComponent: LeftDataGridComponent, eventArgs: any) {
        currentComponent.viewModel.leftdatagridcomponentviewmodelFilter1.call(this, eventArgs);
    }
    left_data_gridlineNumberTitle = this.langService.transform("DataGrid/left-data-grid/lineNumberTitle", this.lang, "");
}