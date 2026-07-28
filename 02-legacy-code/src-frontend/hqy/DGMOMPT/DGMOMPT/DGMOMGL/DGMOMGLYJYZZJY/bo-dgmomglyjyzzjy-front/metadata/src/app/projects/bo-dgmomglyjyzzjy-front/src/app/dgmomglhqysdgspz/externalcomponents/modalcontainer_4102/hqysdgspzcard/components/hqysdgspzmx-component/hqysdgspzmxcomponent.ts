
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

import { Modalcontainer4102hqysdgspzcardHqysdgspzmxComponentViewmodel } from '../../viewmodels/hqysdgspzmxcomponentviewmodel';
import { Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZRepository } from '../../models/dgmomglhqysdgspzrepository';
import { Modalcontainer4102hqysdgspzcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer4102hqysdgspzcardHqysdgspzmxComponentViewmodelForm } from '../../viewmodels/form/hqysdgspzmxcomponentviewmodelform';
import { Modalcontainer4102hqysdgspzcardHqysdgspzmxComponentViewmodelUIState } from '../../viewmodels/uistate/hqysdgspzmxcomponentviewmodeluistate';
import { Modalcontainer4102hqysdgspzcardhqysdgspzmxAddItem1Handler } from '../../viewmodels/handlers/hqysdgspzmxadditem1handler';
import { Modalcontainer4102hqysdgspzcardhqysdgspzmxRemoveItem1Handler } from '../../viewmodels/handlers/hqysdgspzmxremoveitem1handler';
import { Modalcontainer4102hqysdgspzcardrootBatchDelete1Handler } from '../../viewmodels/handlers/rootbatchdelete1handler';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-hqysdgspzmxcomponent',
    templateUrl: './hqysdgspzmxcomponent.html',
    styleUrls: ['./hqysdgspzmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'HQYSDGSPZCard-116t-component_hqysdgspzcard_hqysdgspzmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZRepository },
        Modalcontainer4102hqysdgspzcardLangService,
        { provide: NAMESPACE, useValue: 'HQYSDGSPZCard-116t-component_hqysdgspzcard' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer4102hqysdgspzcardHqysdgspzmxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer4102hqysdgspzcardHqysdgspzmxComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer4102hqysdgspzcardHqysdgspzmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4102hqysdgspzcardhqysdgspzmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4102hqysdgspzcardhqysdgspzmxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4102hqysdgspzcardrootBatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer4102hqysdgspzcardHqysdgspzmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_hqysdgspzmxDataGrid')
    dataGrid_hqysdgspzmxDataGrid: DatagridComponent;
    dataGrid_hqysdgspzmxColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer4102hqysdgspzcardHqysdgspzmxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer4102hqysdgspzcardLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_hqysdgspzmxDataGrid);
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
        this.dataGrid_hqysdgspzmxColumns =[
            [
                {
                    id: 'process_Process_MomProcessName_117412b1_vzbq',
                    field: 'process.process_MomProcessName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessName_117412b1_vzbq", this.lang, "工序名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'HQYSDGSPZMX.process_Process_MomProcessName',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momProcessName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'process.process,process.process_ID','momProcessName':'process.process_MomProcessName','momProcessCode':'process.process_MomProcessCode','momProcessContent':'process.process_MomProcessContent'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_4102_hqysdgspzcard_GridField/process_Process_MomProcessName_117412b1_vzbq/editor/LookupEdit/process_Process_MomProcessName_117412b1_s7g6/dialogTitle", this.lang, "工序名称"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "enableClear": true,
                            "isRecordSize": false
        }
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
                    id: 'process_Process_MomProcessCode_61dac117_go8m',
                    field: 'process.process_MomProcessCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessCode_61dac117_go8m", this.lang, "工序编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"process_Process_MomProcessCode_61dac117_lvfq","title":"工序编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'process_Process_MomProcessContent_9447948f_zekv',
                    field: 'process.process_MomProcessContent',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessContent_9447948f_zekv", this.lang, "工序内容"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTAREA,
                        options: {"id":"process_Process_MomProcessContent_9447948f_jngh","title":"工序内容","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTAREA","editType":"default","enableWordCount":false,"countType":"surplus","onlyShowInDialog":false}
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
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'coefficient1_d7b975fc_aarz',
                    field: 'coefficient1',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4102_hqysdgspzcard_coefficient1_d7b975fc_aarz", this.lang, "系数1"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"coefficient1_d7b975fc_7wrd","title":"系数1","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'coefficient2_a7b26477_0c3t',
                    field: 'coefficient2',
                    width: 120,
                    title: this.langService.transform("modalcontainer_4102_hqysdgspzcard_coefficient2_a7b26477_0c3t", this.lang, "系数2"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"coefficient2_a7b26477_hf4h","title":"系数2","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
        this.viewModel.dataGrid_hqysdgspzmxColumns= this.dataGrid_hqysdgspzmxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_hqysdgspzmxColumns";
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
    dataGrid_hqysdgspzmxlineNumberTitle = this.langService.transform("modalcontainer_4102_hqysdgspzcard_DataGrid/dataGrid_hqysdgspzmx/lineNumberTitle", this.lang, "");
}