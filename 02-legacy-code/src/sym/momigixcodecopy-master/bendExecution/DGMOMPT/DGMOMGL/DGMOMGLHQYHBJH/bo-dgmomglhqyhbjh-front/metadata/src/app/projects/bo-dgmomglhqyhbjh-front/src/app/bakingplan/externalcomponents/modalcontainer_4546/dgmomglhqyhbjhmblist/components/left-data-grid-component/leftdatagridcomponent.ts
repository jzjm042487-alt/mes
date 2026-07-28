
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

import { Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodel } from '../../viewmodels/leftdatagridcomponentviewmodel';
import { Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBRepository } from '../../models/dgmomglhqyhbjhmbrepository';
import { Modalcontainer4546dgmomglhqyhbjhmblistLangService } from '../../lang/lang-pipe';

import { Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodelForm } from '../../viewmodels/form/leftdatagridcomponentviewmodelform';
import { Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/leftdatagridcomponentviewmodeluistate';
import { Modalcontainer4546dgmomglhqyhbjhmblistLoadNavList1Handler } from '../../viewmodels/handlers/loadnavlist1handler';
import { Modalcontainer4546dgmomglhqyhbjhmblistLoadSubList1Handler } from '../../viewmodels/handlers/loadsublist1handler';
import { Modalcontainer4546dgmomglhqyhbjhmblistChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { Modalcontainer4546dgmomglhqyhbjhmblistleftdatagridcomponentviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/leftdatagridcomponentviewmodelremoverows1handler';

@Component({
    selector: 'app-leftdatagridcomponent',
    templateUrl: './leftdatagridcomponent.html',
    styleUrls: ['./leftdatagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYHBJHMBList-haqt-component_dgmomglhqyhbjhmblist_left-data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBRepository },
        Modalcontainer4546dgmomglhqyhbjhmblistLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYHBJHMBList-haqt-component_dgmomglhqyhbjhmblist' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4546dgmomglhqyhbjhmblistLoadNavList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4546dgmomglhqyhbjhmblistLoadSubList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4546dgmomglhqyhbjhmblistChangePage1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4546dgmomglhqyhbjhmblistleftdatagridcomponentviewmodelRemoveRows1Handler, multi: true },
        ]
})
export class Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('left_data_gridDataGrid')
    left_data_gridDataGrid: DatagridComponent;
    left_data_gridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodel;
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
                    id: 'momWareHouseId_MomWareHouseId_MomWarehouseName_12c91cc2_ida8',
                    field: 'momWareHouseId.momWareHouseId_MomWarehouseName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_momWareHouseId_MomWareHouseId_MomWarehouseName_12c91cc2_ida8", this.lang, "仓库名称"),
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
                    id: 'momTemplateName_0ff6fd5c_9rv5',
                    field: 'momTemplateName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_momTemplateName_0ff6fd5c_9rv5", this.lang, "模板名称"),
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
    SectionleftdatagridsectionMainTitle = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_Section/left-data-grid-section/mainTitle", this.lang, "");
    SectionleftdatagridsectionSubTitle = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_Section/left-data-grid-section/subTitle", this.lang, "");

    @NgSubscription({
        name: 'saveclick',
        token: 'DGMOMGLHQYHBJHMBList-DGMOMGLHQYHBJHMB-647916468',
    })
    public saveclick(currentComponent: Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponent, eventArgs: any) {
        currentComponent.viewModel.LoadNavList1.call(this, eventArgs);
    }
    left_data_gridlineNumberTitle = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_DataGrid/left-data-grid/lineNumberTitle", this.lang, "");
}