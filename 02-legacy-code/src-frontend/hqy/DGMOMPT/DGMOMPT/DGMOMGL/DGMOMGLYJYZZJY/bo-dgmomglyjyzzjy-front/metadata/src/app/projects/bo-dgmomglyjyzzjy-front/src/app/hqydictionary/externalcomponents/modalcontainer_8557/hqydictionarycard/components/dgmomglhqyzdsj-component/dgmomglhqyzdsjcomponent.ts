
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

import { Modalcontainer8557hqydictionarycardDgmomglhqyzdsjComponentViewmodel } from '../../viewmodels/dgmomglhqyzdsjcomponentviewmodel';
import { Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLRepository } from '../../models/dgmomglhqyzdglrepository';
import { Modalcontainer8557hqydictionarycardLangService } from '../../lang/lang-pipe';

import { Modalcontainer8557hqydictionarycardDgmomglhqyzdsjComponentViewmodelForm } from '../../viewmodels/form/dgmomglhqyzdsjcomponentviewmodelform';
import { Modalcontainer8557hqydictionarycardDgmomglhqyzdsjComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglhqyzdsjcomponentviewmodeluistate';
import { Modalcontainer8557hqydictionarycarddgmomglhqyzdsjAddItem1Handler } from '../../viewmodels/handlers/dgmomglhqyzdsjadditem1handler';
import { Modalcontainer8557hqydictionarycarddgmomglhqyzdsjRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglhqyzdsjremoveitem1handler';
import { Modalcontainer8557hqydictionarycardrootBatchDelete1Handler } from '../../viewmodels/handlers/rootbatchdelete1handler';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-dgmomglhqyzdsjcomponent',
    templateUrl: './dgmomglhqyzdsjcomponent.html',
    styleUrls: ['./dgmomglhqyzdsjcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'HQYDictionaryCard-7hlb-component_hqydictionarycard_dgmomglhqyzdsj-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLRepository },
        Modalcontainer8557hqydictionarycardLangService,
        { provide: NAMESPACE, useValue: 'HQYDictionaryCard-7hlb-component_hqydictionarycard' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer8557hqydictionarycardDgmomglhqyzdsjComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer8557hqydictionarycardDgmomglhqyzdsjComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer8557hqydictionarycardDgmomglhqyzdsjComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8557hqydictionarycarddgmomglhqyzdsjAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8557hqydictionarycarddgmomglhqyzdsjRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8557hqydictionarycardrootBatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer8557hqydictionarycardDgmomglhqyzdsjComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglhqyzdsjDataGrid')
    dataGrid_dgmomglhqyzdsjDataGrid: DatagridComponent;
    dataGrid_dgmomglhqyzdsjColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer8557hqydictionarycardDgmomglhqyzdsjComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8557hqydictionarycardLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglhqyzdsjDataGrid);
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
        this.dataGrid_dgmomglhqyzdsjColumns =[
            [
                {
                    id: 'dictionaryCode_7cc6d833_h99k',
                    field: 'dictionaryCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8557_hqydictionarycard_dictionaryCode_7cc6d833_h99k", this.lang, "字典编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"dictionaryCode_7cc6d833_u7ca","title":"字典编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
                    },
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
                    id: 'dictionaryTip_df09d429_zxiq',
                    field: 'dictionaryTip',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8557_hqydictionarycard_dictionaryTip_df09d429_zxiq", this.lang, "字典标签"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"dictionaryTip_df09d429_h3fj","title":"字典标签","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
                    },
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
                    id: 'dictionaryKey_83a55aae_8f3w',
                    field: 'dictionaryKey',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8557_hqydictionarycard_dictionaryKey_83a55aae_8f3w", this.lang, "字典键值"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"dictionaryKey_83a55aae_wjde","title":"字典键值","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
                    },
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
                    id: 'dictionarySort_64f10594_yvcj',
                    field: 'dictionarySort',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8557_hqydictionarycard_dictionarySort_64f10594_yvcj", this.lang, "字典排序"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"dictionarySort_64f10594_ib9p","title":"字典排序","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
                    },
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
        this.viewModel.dataGrid_dgmomglhqyzdsjColumns= this.dataGrid_dgmomglhqyzdsjColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglhqyzdsjColumns";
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
    dataGrid_dgmomglhqyzdsjlineNumberTitle = this.langService.transform("modalcontainer_8557_hqydictionarycard_DataGrid/dataGrid_dgmomglhqyzdsj/lineNumberTitle", this.lang, "");
}