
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

import { Modalcontainer0366tkwhDgmomglsymtkmxbComponentViewmodel } from '../../viewmodels/dgmomglsymtkmxbcomponentviewmodel';
import { Modalcontainer0366tkwhDGMOMGLSYMTKBRepository } from '../../models/dgmomglsymtkbrepository';
import { Modalcontainer0366tkwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer0366tkwhDgmomglsymtkmxbComponentViewmodelForm } from '../../viewmodels/form/dgmomglsymtkmxbcomponentviewmodelform';
import { Modalcontainer0366tkwhDgmomglsymtkmxbComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglsymtkmxbcomponentviewmodeluistate';
import { Modalcontainer0366tkwhdgmomglsymtkmxbAddItem1Handler } from '../../viewmodels/handlers/dgmomglsymtkmxbadditem1handler';
import { Modalcontainer0366tkwhdgmomglsymtkmxbRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglsymtkmxbremoveitem1handler';
import { Modalcontainer0366tkwhrootBatchDelete1Handler } from '../../viewmodels/handlers/rootbatchdelete1handler';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-dgmomglsymtkmxbcomponent',
    templateUrl: './dgmomglsymtkmxbcomponent.html',
    styleUrls: ['./dgmomglsymtkmxbcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'TKWH-oq2v-component_tkwh_dgmomglsymtkmxb-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0366tkwhDGMOMGLSYMTKBRepository },
        Modalcontainer0366tkwhLangService,
        { provide: NAMESPACE, useValue: 'TKWH-oq2v-component_tkwh' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer0366tkwhDgmomglsymtkmxbComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer0366tkwhDgmomglsymtkmxbComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer0366tkwhDgmomglsymtkmxbComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0366tkwhdgmomglsymtkmxbAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0366tkwhdgmomglsymtkmxbRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0366tkwhrootBatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer0366tkwhDgmomglsymtkmxbComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglsymtkmxbDataGrid')
    dataGrid_dgmomglsymtkmxbDataGrid: DatagridComponent;
    dataGrid_dgmomglsymtkmxbColumns =[];
    @ViewChild('dataGrid_dgmomglsymtkmxbcorrectAnswerTemplate') dataGrid_dgmomglsymtkmxbcorrectAnswerTemplate: TemplateRef<any>;

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer0366tkwhDgmomglsymtkmxbComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0366tkwhLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglsymtkmxbDataGrid);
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
        this.dataGrid_dgmomglsymtkmxbColumns =[
            [
                {
                    id: 'momOption_c3771d3c_3ysi',
                    field: 'momOption',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0366_tkwh_momOption_c3771d3c_3ysi", this.lang, "选项"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momOption_c3771d3c_kp20","title":"选项","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":1000}
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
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
                    id: 'correctAnswer_75dbdc19_kt32',
                    field: 'correctAnswer',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0366_tkwh_correctAnswer_75dbdc19_kt32", this.lang, "正确答案"),
                    dataType: 'string',
                    template: this.dataGrid_dgmomglsymtkmxbcorrectAnswerTemplate,
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"correctAnswer_75dbdc19_wj2x","title":"正确答案","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"data":[{"value": "0","name": this.langService.transform("modalcontainer_0366_tkwh_GridField/correctAnswer_75dbdc19_kt32/enumData/0", this.lang, "否"),"disabled": false},{"value": "1","name": this.langService.transform("modalcontainer_0366_tkwh_GridField/correctAnswer_75dbdc19_kt32/enumData/1", this.lang, "是"),"disabled": false}],"autoWidth":true,"showDisabledItem":true}
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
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
                    id: 'analysis_f584f57a_ngxx',
                    field: 'analysis',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0366_tkwh_analysis_f584f57a_ngxx", this.lang, "解析"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"analysis_f584f57a_judu","title":"解析","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":500}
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
        this.viewModel.dataGrid_dgmomglsymtkmxbColumns= this.dataGrid_dgmomglsymtkmxbColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglsymtkmxbColumns";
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
    dataGrid_dgmomglsymtkmxblineNumberTitle = this.langService.transform("modalcontainer_0366_tkwh_DataGrid/dataGrid_dgmomglsymtkmxb/lineNumberTitle", this.lang, "");
}