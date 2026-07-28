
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

import { Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodel } from '../../viewmodels/rightdatagridcomponentviewmodel';
import { Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBRepository } from '../../models/dgmomglhqyhbjhmbrepository';
import { Modalcontainer4546dgmomglhqyhbjhmblistLangService } from '../../lang/lang-pipe';

import { Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodelForm } from '../../viewmodels/form/rightdatagridcomponentviewmodelform';
import { Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/rightdatagridcomponentviewmodeluistate';
import { Modalcontainer4546dgmomglhqyhbjhmblistRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Modalcontainer4546dgmomglhqyhbjhmblistRouteToAdd1Handler } from '../../viewmodels/handlers/routetoadd1handler';
import { Modalcontainer4546dgmomglhqyhbjhmblistRouteToEdit1Handler } from '../../viewmodels/handlers/routetoedit1handler';
import { Modalcontainer4546dgmomglhqyhbjhmblistRouteToView1Handler } from '../../viewmodels/handlers/routetoview1handler';

@Component({
    selector: 'app-rightdatagridcomponent',
    templateUrl: './rightdatagridcomponent.html',
    styleUrls: ['./rightdatagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYHBJHMBList-haqt-component_dgmomglhqyhbjhmblist_right-data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBRepository },
        Modalcontainer4546dgmomglhqyhbjhmblistLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYHBJHMBList-haqt-component_dgmomglhqyhbjhmblist' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4546dgmomglhqyhbjhmblistRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4546dgmomglhqyhbjhmblistRouteToAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4546dgmomglhqyhbjhmblistRouteToEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4546dgmomglhqyhbjhmblistRouteToView1Handler, multi: true },
        ]
})
export class Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('right_data_gridDataGrid')
    right_data_gridDataGrid: DatagridComponent;
    right_data_gridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer4546dgmomglhqyhbjhmblistLangService,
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
                    id: 'momMaterialId_MomMaterialId_MomMaterialCode_2defeb8e_5qep',
                    field: 'momMaterialId.momMaterialId_MomMaterialCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_momMaterialId_MomMaterialId_MomMaterialCode_2defeb8e_5qep", this.lang, "物料编码"),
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
                    id: 'momMaterialId_MomMaterialId_MomMaterialName_b5257bdf_alu6',
                    field: 'momMaterialId.momMaterialId_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_momMaterialId_MomMaterialId_MomMaterialName_b5257bdf_alu6", this.lang, "物料名称"),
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
                    id: 'momMaterialId_MomMaterialId_MomMark_6e350dee_769n',
                    field: 'momMaterialId.momMaterialId_MomMark',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_momMaterialId_MomMaterialId_MomMark_6e350dee_769n", this.lang, "牌号"),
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
                    id: 'momMaterialId_MomMaterialId_MomSpecifications_fa3a6d3b_nyvu',
                    field: 'momMaterialId.momMaterialId_MomSpecifications',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_momMaterialId_MomMaterialId_MomSpecifications_fa3a6d3b_nyvu", this.lang, "规格"),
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
                    id: 'momSafetyStock_579cf91b_x7w5',
                    field: 'momSafetyStock',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_momSafetyStock_579cf91b_x7w5", this.lang, "安全库存"),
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
    SectionrightdatagridsectionMainTitle = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_Section/right-data-grid-section/mainTitle", this.lang, "");
    SectionrightdatagridsectionSubTitle = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_Section/right-data-grid-section/subTitle", this.lang, "");
    right_data_gridlineNumberTitle = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_DataGrid/right-data-grid/lineNumberTitle", this.lang, "");
}