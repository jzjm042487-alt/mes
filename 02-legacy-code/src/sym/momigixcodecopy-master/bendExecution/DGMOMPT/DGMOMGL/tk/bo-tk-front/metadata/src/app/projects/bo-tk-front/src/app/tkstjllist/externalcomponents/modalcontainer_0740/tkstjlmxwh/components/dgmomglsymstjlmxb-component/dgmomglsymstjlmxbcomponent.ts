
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

import { Modalcontainer0740tkstjlmxwhDgmomglsymstjlmxbComponentViewmodel } from '../../viewmodels/dgmomglsymstjlmxbcomponentviewmodel';
import { Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBRepository } from '../../models/dgmomglsymstjlbrepository';
import { Modalcontainer0740tkstjlmxwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer0740tkstjlmxwhDgmomglsymstjlmxbComponentViewmodelForm } from '../../viewmodels/form/dgmomglsymstjlmxbcomponentviewmodelform';
import { Modalcontainer0740tkstjlmxwhDgmomglsymstjlmxbComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglsymstjlmxbcomponentviewmodeluistate';
import { Modalcontainer0740tkstjlmxwhdgmomglsymstjlmxbAddItem1Handler } from '../../viewmodels/handlers/dgmomglsymstjlmxbadditem1handler';
import { Modalcontainer0740tkstjlmxwhdgmomglsymstjlmxbRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglsymstjlmxbremoveitem1handler';
import { Modalcontainer0740tkstjlmxwhrootBatchDelete1Handler } from '../../viewmodels/handlers/rootbatchdelete1handler';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-dgmomglsymstjlmxbcomponent',
    templateUrl: './dgmomglsymstjlmxbcomponent.html',
    styleUrls: ['./dgmomglsymstjlmxbcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'TKSTJLMXWH-05w9-component_tkstjlmxwh_dgmomglsymstjlmxb-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBRepository },
        Modalcontainer0740tkstjlmxwhLangService,
        { provide: NAMESPACE, useValue: 'TKSTJLMXWH-05w9-component_tkstjlmxwh' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer0740tkstjlmxwhDgmomglsymstjlmxbComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer0740tkstjlmxwhDgmomglsymstjlmxbComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer0740tkstjlmxwhDgmomglsymstjlmxbComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0740tkstjlmxwhdgmomglsymstjlmxbAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0740tkstjlmxwhdgmomglsymstjlmxbRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0740tkstjlmxwhrootBatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer0740tkstjlmxwhDgmomglsymstjlmxbComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglsymstjlmxbDataGrid')
    dataGrid_dgmomglsymstjlmxbDataGrid: DatagridComponent;
    dataGrid_dgmomglsymstjlmxbColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer0740tkstjlmxwhDgmomglsymstjlmxbComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0740tkstjlmxwhLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglsymstjlmxbDataGrid);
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
        this.dataGrid_dgmomglsymstjlmxbColumns =[
            [
                {
                    id: 'tkChildId_9bfda0fb_ybat',
                    field: 'tkChildId.tkChildId',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0740_tkstjlmxwh_tkChildId_9bfda0fb_ybat", this.lang, "题库子表Id"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"tkChildId_9bfda0fb_jrt9","title":"题库子表Id","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'tkMainId_54cea667_xzm8',
                    field: 'tkMainId.tkMainId',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0740_tkstjlmxwh_tkMainId_54cea667_xzm8", this.lang, "题库主表Id"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"tkMainId_54cea667_ufmw","title":"题库主表Id","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'bcChooseAnswer_0bcc7345_ocl5',
                    field: 'bcChooseAnswer',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0740_tkstjlmxwh_bcChooseAnswer_0bcc7345_ocl5", this.lang, "本次答案"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"bcChooseAnswer_0bcc7345_jkld","title":"本次答案","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":500}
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
                    id: 'stNumber_bec6fda7_yezi',
                    field: 'stNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0740_tkstjlmxwh_stNumber_bec6fda7_yezi", this.lang, "刷题次数"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"stNumber_bec6fda7_xyju","title":"刷题次数","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":0,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
                },
                {
                    id: 'isCorrect_5963aed0_wkzc',
                    field: 'isCorrect',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0740_tkstjlmxwh_isCorrect_5963aed0_wkzc", this.lang, "是否正确"),
                    dataType: 'enum',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"isCorrect_5963aed0_rq23","title":"是否正确","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"data":[{"value": "0","name": this.langService.transform("modalcontainer_0740_tkstjlmxwh_GridField/isCorrect_5963aed0_wkzc/enumData/0", this.lang, " "),"disabled": false},{"value": "1","name": this.langService.transform("modalcontainer_0740_tkstjlmxwh_GridField/isCorrect_5963aed0_wkzc/enumData/1", this.lang, "正确"),"disabled": false},{"value": "2","name": this.langService.transform("modalcontainer_0740_tkstjlmxwh_GridField/isCorrect_5963aed0_wkzc/enumData/2", this.lang, "错误"),"disabled": false}],"autoWidth":true,"showDisabledItem":true}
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
                                    "name": this.langService.transform("modalcontainer_0740_tkstjlmxwh_GridField/isCorrect_5963aed0_wkzc/enumData/0", this.lang, " ")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("modalcontainer_0740_tkstjlmxwh_GridField/isCorrect_5963aed0_wkzc/enumData/1", this.lang, "正确")
                                },
                                {
                                    "value": "2",
                                    "name": this.langService.transform("modalcontainer_0740_tkstjlmxwh_GridField/isCorrect_5963aed0_wkzc/enumData/2", this.lang, "错误")
                                }]
                        }
                    }
                }
            ]
        ]; 
        this.viewModel.dataGrid_dgmomglsymstjlmxbColumns= this.dataGrid_dgmomglsymstjlmxbColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglsymstjlmxbColumns";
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
    dataGrid_dgmomglsymstjlmxblineNumberTitle = this.langService.transform("modalcontainer_0740_tkstjlmxwh_DataGrid/dataGrid_dgmomglsymstjlmxb/lineNumberTitle", this.lang, "");
}