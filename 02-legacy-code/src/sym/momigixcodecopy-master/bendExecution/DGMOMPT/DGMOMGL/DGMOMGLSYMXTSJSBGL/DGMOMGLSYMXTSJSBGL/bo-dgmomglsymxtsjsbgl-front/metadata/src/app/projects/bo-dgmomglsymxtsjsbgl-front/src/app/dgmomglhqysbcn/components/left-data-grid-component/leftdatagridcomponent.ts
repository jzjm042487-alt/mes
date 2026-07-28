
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
import { DGMOMGLSYMXTSJSBTZRepository } from '../../models/dgmomglsymxtsjsbtzrepository';
import { LangService } from '../../lang/lang-pipe';

import { LeftDataGridComponentViewmodelForm } from '../../viewmodels/form/leftdatagridcomponentviewmodelform';
import { LeftDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/leftdatagridcomponentviewmodeluistate';
import { LoadNavList1Handler } from '../../viewmodels/handlers/loadnavlist1handler';
import { LoadSubList1Handler } from '../../viewmodels/handlers/loadsublist1handler';
import { ChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { leftdatagridcomponentviewmodelFilter1Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelfilter1handler';
import { leftdatagridcomponentviewmodelLoad1Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelload1handler';
import { leftdatagridcomponentviewmodelLoad2Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelload2handler';
import { leftdatagridcomponentviewmodelopenDialog1Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelopendialog1handler';
import { leftdatagridcomponentviewmodelmethod11Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelmethod11handler';
import { leftdatagridcomponentviewmodeldelete1Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodeldelete1handler';
import { DGMOMGLHQySBCNFrmControllerService as DGMOMGLHQySBCNFrmControllerService1 } from '../../services/dgmomglhqysbcn_frm_controller';

@Component({
    selector: 'app-leftdatagridcomponent',
    templateUrl: './leftdatagridcomponent.html',
    styleUrls: ['./leftdatagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'left-data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMXTSJSBTZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: LeftDataGridComponentViewmodelForm },
        { provide: UIState, useClass: LeftDataGridComponentViewmodelUIState },
        DGMOMGLHQySBCNFrmControllerService1,
        { provide: ViewModel, useClass: LeftDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadNavList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadSubList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: ChangePage1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodelLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodelLoad2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodelmethod11Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: leftdatagridcomponentviewmodeldelete1Handler, multi: true },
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
                    id: 'momWorkshop_MomWorkshop_MomFactoryName_b9c2ba6f_jrj0',
                    field: 'momWorkshop.momWorkshop_MomFactoryName',
                    width: 120,
                    title: this.langService.transform("momWorkshop_MomWorkshop_MomFactoryName_b9c2ba6f_jrj0", this.lang, "所属车间"),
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
                    id: 'momproductionine_Momproductionine_MomLineName_dc80140e_xz72',
                    field: 'momproductionine.momproductionine_MomLineName',
                    width: 120,
                    title: this.langService.transform("momproductionine_Momproductionine_MomLineName_dc80140e_xz72", this.lang, "所属产线"),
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
                    id: 'momEquipmentNumber_3c151454_2lfl',
                    field: 'momEquipmentNumber',
                    width: 120,
                    title: this.langService.transform("momEquipmentNumber_3c151454_2lfl", this.lang, "设备编号"),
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
                    id: 'momEquipmentName_4161c993_sxr9',
                    field: 'momEquipmentName',
                    width: 120,
                    title: this.langService.transform("momEquipmentName_4161c993_sxr9", this.lang, "设备名称"),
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
                    id: 'momSpecificationModel_58357a19_q5zw',
                    field: 'momSpecificationModel',
                    width: 120,
                    title: this.langService.transform("momSpecificationModel_58357a19_q5zw", this.lang, "规格型号"),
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
                    id: 'momTypeNumber_0611786e_x8ap',
                    field: 'momTypeNumber',
                    width: 120,
                    title: this.langService.transform("momTypeNumber_0611786e_x8ap", this.lang, "类型编号"),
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
                    id: 'momTypeName_3759d9ae_tswt',
                    field: 'momTypeName',
                    width: 120,
                    title: this.langService.transform("momTypeName_3759d9ae_tswt", this.lang, "类型名称"),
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
                    id: 'momEquipmentPrimarySecondary_7a9238c9_mf6m',
                    field: 'momEquipmentPrimarySecondary',
                    width: 120,
                    title: this.langService.transform("momEquipmentPrimarySecondary_7a9238c9_mf6m", this.lang, "设备主次"),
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
                    id: 'momFunctionLocation_973b16de_0cvj',
                    field: 'momFunctionLocation',
                    width: 120,
                    title: this.langService.transform("momFunctionLocation_973b16de_0cvj", this.lang, "功能位置"),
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
                    id: 'momInstallationLocation_cba91122_zrbn',
                    field: 'momInstallationLocation',
                    width: 120,
                    title: this.langService.transform("momInstallationLocation_cba91122_zrbn", this.lang, "安装地点"),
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
                    id: 'momDepartmentCharge_65fb3671_1k1e',
                    field: 'momDepartmentCharge',
                    width: 120,
                    title: this.langService.transform("momDepartmentCharge_65fb3671_1k1e", this.lang, "分管部门"),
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
                    id: 'momSupplier_e6725ebf_izs4',
                    field: 'momSupplier',
                    width: 120,
                    title: this.langService.transform("momSupplier_e6725ebf_izs4", this.lang, "供货商"),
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
        this.viewModel.leftdatagridcomponentviewmodelLoad2(); 
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionleftdatagridsectionMainTitle = this.langService.transform("Section/left-data-grid-section/mainTitle", this.lang, "");
    SectionleftdatagridsectionSubTitle = this.langService.transform("Section/left-data-grid-section/subTitle", this.lang, "");
    filterListlistfiltergks2=[
        {
            "id": "3c151454-8f36-4d58-8975-672ff0b3bee6",
            "labelCode": "MomEquipmentNumber",
            "code": "MomEquipmentNumber",
            "name": this.langService.transform("ListFilter/list-filter-gks2/3c151454-8f36-4d58-8975-672ff0b3bee6", this.lang, "设备编号"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-gks2/3c151454-8f36-4d58-8975-672ff0b3bee6/placeHolder", this.lang, ""),
            "control": {"id":"3c151454-8f36-4d58-8975-672ff0b3bee6","controltype":"text","isExtend":false,"required":false,"showLabel":true,"modalConfig":{"modalCmp":null,"mapFields":"","showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "7a9238c9-05f2-42a1-adea-99877b541534",
            "labelCode": "MomEquipmentPrimarySecondary",
            "code": "MomEquipmentPrimarySecondary",
            "name": this.langService.transform("ListFilter/list-filter-gks2/7a9238c9-05f2-42a1-adea-99877b541534", this.lang, "设备主次"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-gks2/7a9238c9-05f2-42a1-adea-99877b541534/placeHolder", this.lang, ""),
            "control": {"id":"7a9238c9-05f2-42a1-adea-99877b541534","controltype":"text","isExtend":false,"required":false,"showLabel":true}
        },
        {
            "id": "b9c2ba6f-3f40-45cc-8972-64ff1a4b5416",
            "labelCode": "MomWorkshop.MomWorkshop_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("ListFilter/list-filter-gks2/b9c2ba6f-3f40-45cc-8972-64ff1a4b5416", this.lang, "所属车间"),
            "placeHolder": this.langService.transform("ListFilter/list-filter-gks2/b9c2ba6f-3f40-45cc-8972-64ff1a4b5416/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "uri": "DGMOMGLSYMXTSJSBTZ.momWorkshop_MomWorkshop_MomFactoryName",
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
        }]
    left_data_gridlineNumberTitle = this.langService.transform("DataGrid/left-data-grid/lineNumberTitle", this.lang, "");
}