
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

import { RightDataGridComponentViewmodel } from '../../viewmodels/rightdatagridcomponentviewmodel';
import { DGMOMGLHQYHBJHRepository } from '../../models/dgmomglhqyhbjhrepository';
import { LangService } from '../../lang/lang-pipe';

import { RightDataGridComponentViewmodelForm } from '../../viewmodels/form/rightdatagridcomponentviewmodelform';
import { RightDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/rightdatagridcomponentviewmodeluistate';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { RouteToAdd1Handler } from '../../viewmodels/handlers/routetoadd1handler';
import { RouteToEdit1Handler } from '../../viewmodels/handlers/routetoedit1handler';
import { RouteToView1Handler } from '../../viewmodels/handlers/routetoview1handler';
import { rightdatagridcomponentviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rightdatagridcomponentviewmodelremoverows1handler';

@Component({
    selector: 'app-rightdatagridcomponent',
    templateUrl: './rightdatagridcomponent.html',
    styleUrls: ['./rightdatagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'right-data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYHBJHRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: RightDataGridComponentViewmodelForm },
        { provide: UIState, useClass: RightDataGridComponentViewmodelUIState },
        { provide: ViewModel, useClass: RightDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: RouteToAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: RouteToEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: RouteToView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rightdatagridcomponentviewmodelRemoveRows1Handler, multi: true },
        ]
})
export class RightDataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('right_data_gridDataGrid')
    right_data_gridDataGrid: DatagridComponent;
    right_data_gridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: RightDataGridComponentViewmodel;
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.right_data_gridDataGrid);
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
        this.right_data_gridColumns =[
            [
                {
                    id: 'momProductionOrderId_MomProductionOrderId_momJobNumber_cef10866_g8si',
                    field: 'momProductionOrderId.momProductionOrderId_momJobNumber',
                    width: 120,
                    title: this.langService.transform("momProductionOrderId_MomProductionOrderId_momJobNumber_cef10866_g8si", this.lang, "工号"),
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
                    id: 'momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_22065a43_50ua',
                    field: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
                    width: 120,
                    title: this.langService.transform("momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_22065a43_50ua", this.lang, "部件图号"),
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
                    id: 'momMaterialID_MomMaterialID_MomMark_2e03a651_g9jr',
                    field: 'momMaterialID.momMaterialID_MomMark',
                    width: 120,
                    title: this.langService.transform("momMaterialID_MomMaterialID_MomMark_2e03a651_g9jr", this.lang, "牌号"),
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
                    id: 'momMaterialID_MomMaterialID_MomSpecifications_f9e8c692_30sk',
                    field: 'momMaterialID.momMaterialID_MomSpecifications',
                    width: 120,
                    title: this.langService.transform("momMaterialID_MomMaterialID_MomSpecifications_f9e8c692_30sk", this.lang, "规格"),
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
                    id: 'momMaterialID_MomMaterialID_MomMaterialName_61e01e1b_vtkm',
                    field: 'momMaterialID.momMaterialID_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("momMaterialID_MomMaterialID_MomMaterialName_61e01e1b_vtkm", this.lang, "物料名称"),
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
                    id: 'momMaterialID_MomMaterialID_MomMaterialCode_bc790af8_c7wp',
                    field: 'momMaterialID.momMaterialID_MomMaterialCode',
                    width: 120,
                    title: this.langService.transform("momMaterialID_MomMaterialID_MomMaterialCode_bc790af8_c7wp", this.lang, "物料编码"),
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
                    id: 'momMaterialID_MomMaterialID_MomUnit_3b750eea_9t2h',
                    field: 'momMaterialID.momMaterialID_MomUnit',
                    width: 120,
                    title: this.langService.transform("momMaterialID_MomMaterialID_MomUnit_3b750eea_9t2h", this.lang, "单位"),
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
                    id: 'momNumber_ea82bf2e_8ip2',
                    field: 'momNumber',
                    width: 120,
                    title: this.langService.transform("momNumber_ea82bf2e_8ip2", this.lang, "数量"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","prefix":"","suffix":"","decimal":"."}}
                },
                {
                    id: 'momNetRequirement_0f6668c3_kp6y',
                    field: 'momNetRequirement',
                    width: 120,
                    title: this.langService.transform("momNetRequirement_0f6668c3_kp6y", this.lang, "净需求量"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momNotes_abcfe1de_pkyf',
                    field: 'momNotes',
                    width: 120,
                    title: this.langService.transform("momNotes_abcfe1de_pkyf", this.lang, "备注"),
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
        this.viewModel.right_data_gridColumns= this.right_data_gridColumns;
        this.viewModel.dataGridColumnsName= "right_data_gridColumns";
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
    SectionrightdatagridsectionMainTitle = this.langService.transform("Section/right-data-grid-section/mainTitle", this.lang, "");
    SectionrightdatagridsectionSubTitle = this.langService.transform("Section/right-data-grid-section/subTitle", this.lang, "");
    right_data_gridlineNumberTitle = this.langService.transform("DataGrid/right-data-grid/lineNumberTitle", this.lang, "");
}