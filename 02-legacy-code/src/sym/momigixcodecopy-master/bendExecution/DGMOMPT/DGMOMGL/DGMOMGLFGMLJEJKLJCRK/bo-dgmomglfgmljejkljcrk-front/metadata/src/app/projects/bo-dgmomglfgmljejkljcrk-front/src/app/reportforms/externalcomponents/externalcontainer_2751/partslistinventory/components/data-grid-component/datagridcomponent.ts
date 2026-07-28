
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

import { Externalcontainer2751partslistinventoryDataGridComponentViewmodel } from '../../viewmodels/datagridcomponentviewmodel';
import { Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBRepository } from '../../models/dgmomglsymljcrkbbrepository';
import { Externalcontainer2751partslistinventoryLangService } from '../../lang/lang-pipe';

import { Externalcontainer2751partslistinventoryDataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { Externalcontainer2751partslistinventoryDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { Externalcontainer2751partslistinventoryChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';

@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PartsListInventory-ihda-component_partslistinventory_data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBRepository },
        Externalcontainer2751partslistinventoryLangService,
        { provide: NAMESPACE, useValue: 'PartsListInventory-ihda-component_partslistinventory' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Externalcontainer2751partslistinventoryDataGridComponentViewmodelForm },
        { provide: UIState, useClass: Externalcontainer2751partslistinventoryDataGridComponentViewmodelUIState },
        { provide: ViewModel, useClass: Externalcontainer2751partslistinventoryDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2751partslistinventoryChangePage1Handler, multi: true },
        ]
})
export class Externalcontainer2751partslistinventoryDataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGridDataGrid')
    dataGridDataGrid: DatagridComponent;
    dataGridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: Externalcontainer2751partslistinventoryDataGridComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Externalcontainer2751partslistinventoryLangService,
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
                    id: 'momPartList_MomPartList_Drawing_39636742_0y0l',
                    field: 'momPartList.momPartList_Drawing',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_Drawing_39636742_0y0l", this.lang, "零件图号"),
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
                    id: 'momPartList_MomPartList_CompName_781b09eb_40mk',
                    field: 'momPartList.momPartList_CompName',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_CompName_781b09eb_40mk", this.lang, "零件名称"),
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
                    id: 'momPartList_MomPartList_Mrl_6af72e3b_s9xz',
                    field: 'momPartList.momPartList_Mrl',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_Mrl_6af72e3b_s9xz", this.lang, "材料"),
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
                    id: 'momPartList_MomPartList_SingleWeight_bdd89b50_gxyv',
                    field: 'momPartList.momPartList_SingleWeight',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_SingleWeight_bdd89b50_gxyv", this.lang, "单重"),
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
                    id: 'momPartList_MomPartList_Diameter_43c9b123_8ha2',
                    field: 'momPartList.momPartList_Diameter',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_Diameter_43c9b123_8ha2", this.lang, "直径"),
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
                    id: 'momPartList_MomPartList_WallThick_9a14b467_wdep',
                    field: 'momPartList.momPartList_WallThick',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_WallThick_9a14b467_wdep", this.lang, "壁厚"),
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
                    id: 'momPartList_MomPartList_Len_331d9112_4w6j',
                    field: 'momPartList.momPartList_Len',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_Len_331d9112_4w6j", this.lang, "长度"),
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
                    id: 'momPartList_MomPartList_Width_b445c246_okmv',
                    field: 'momPartList.momPartList_Width',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_Width_b445c246_okmv", this.lang, "宽度"),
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
                    id: 'momPartList_MomPartList_Height_142340b4_hcdz',
                    field: 'momPartList.momPartList_Height',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_Height_142340b4_hcdz", this.lang, "高度"),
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
                    id: 'momPartList_MomPartList_BlankSize_4d56114a_dz10',
                    field: 'momPartList.momPartList_BlankSize',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_BlankSize_4d56114a_dz10", this.lang, "下料尺寸"),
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
                    id: 'momPartList_MomPartList_RouteLine_9a5187aa_v2nw',
                    field: 'momPartList.momPartList_RouteLine',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_RouteLine_9a5187aa_v2nw", this.lang, "工艺路线"),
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
                    id: 'momPartList_MomPartList_Thick_451c6bfa_cbcm',
                    field: 'momPartList.momPartList_Thick',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momPartList_MomPartList_Thick_451c6bfa_cbcm", this.lang, "厚度"),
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
                    id: 'momCurrentInventory_528649a4_g70n',
                    field: 'momCurrentInventory',
                    width: 120,
                    title: this.langService.transform("externalcontainer_2751_partslistinventory_momCurrentInventory_528649a4_g70n", this.lang, "当前库存"),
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
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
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
    SectiondatagridsectionMainTitle = this.langService.transform("externalcontainer_2751_partslistinventory_Section/data-grid-section/mainTitle", this.lang, "");
    SectiondatagridsectionSubTitle = this.langService.transform("externalcontainer_2751_partslistinventory_Section/data-grid-section/subTitle", this.lang, "");
    dataGridlineNumberTitle = this.langService.transform("externalcontainer_2751_partslistinventory_DataGrid/dataGrid/lineNumberTitle", this.lang, "");
}